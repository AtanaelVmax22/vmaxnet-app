package com.example.vmaxnet;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        enableFullscreen();

        if (!AppPrefs.isOnboardingDone(this)) {
            startActivity(new Intent(this, OnboardingActivity.class));
            overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
            finish();
            return;
        }

        if (AppPrefs.isRememberLoginEnabled(this) && !AppPrefs.getAuthToken(this).isEmpty()) {
            SessionMemory.setBiometricUnlocked(false);
            startActivity(new Intent(this, MainActivity.class));
            overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        EditText etCpf = findViewById(R.id.etLoginCpf);
        EditText etPassword = findViewById(R.id.etLoginPassword);
        CheckBox cbRememberLogin = findViewById(R.id.cbRememberLogin);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnSupportLogin = findViewById(R.id.btnLoginOtp);
        Button btnForgotPassword = findViewById(R.id.btnForgotPassword);

        etCpf.setText(AppPrefs.getCpfCnpj(this));
        cbRememberLogin.setChecked(AppPrefs.isRememberLoginEnabled(this));

        btnLogin.setOnClickListener(v -> {
            String cpf = etCpf.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String digits = cpf.replaceAll("\\D+", "");
            boolean looksLikeDocument = digits.length() >= 11;
            boolean looksLikeUsername = cpf.length() >= 3;
            boolean rememberLogin = cbRememberLogin.isChecked();

            if (!looksLikeDocument && !looksLikeUsername) {
                Toast.makeText(this, "Informe um CPF/CNPJ ou usuario valido.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 4) {
                Toast.makeText(this, "A senha precisa ter pelo menos 4 caracteres.", Toast.LENGTH_SHORT).show();
                return;
            }

            btnLogin.setEnabled(false);
            btnLogin.setText("Entrando...");

            new Thread(() -> {
                try {
                    ApiClient.ApiResponse response = ApiClient.login(cpf, password);
                    runOnUiThread(() -> {
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Entrar");

                        if (!response.isSuccessful() || response.json.optString("token").isEmpty()) {
                            Toast.makeText(
                                    this,
                                    extractApiMessage(response, "Falha no login. Confira CPF/CNPJ e senha."),
                                    Toast.LENGTH_LONG
                            ).show();
                            return;
                        }

                        String token = response.json.optString("token");
                        boolean requiresAppPasswordSetup = response.json.optBoolean("app_password_setup_required", false);
                        boolean requiresAppPasswordChange = response.json.optBoolean("app_password_change_required", false);

                        if (requiresAppPasswordSetup) {
                            showMandatoryAppPasswordSetupDialog(token, cpf, rememberLogin);
                            return;
                        }

                        if (requiresAppPasswordChange) {
                            showMandatoryAppPasswordChangeDialog(token, password, cpf, rememberLogin);
                            return;
                        }

                        finalizeLoginSession(token, cpf, rememberLogin);
                        maybeOfferBiometricAfterLogin(rememberLogin);
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> {
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Entrar");
                        Toast.makeText(this, "Erro de conexao com o servidor.", Toast.LENGTH_LONG).show();
                    });
                }
            }).start();
        });

        btnSupportLogin.setOnClickListener(v -> openSupportRequestDialog(etCpf));

        btnForgotPassword.setOnClickListener(v -> openPasswordRecoveryDialog(etCpf));
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            enableFullscreen();
        }
    }

    private void enableFullscreen() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (controller != null) {
            controller.hide(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.navigationBars());
            controller.setSystemBarsBehavior(
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            );
        }
    }

    private void openSupportRequestDialog(EditText etCpf) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_login_support_request, null, false);

        EditText etName = dialogView.findViewById(R.id.etSupportName);
        EditText etPhone = dialogView.findViewById(R.id.etSupportPhone);
        EditText etWhatsapp = dialogView.findViewById(R.id.etSupportWhatsapp);
        EditText etAddress = dialogView.findViewById(R.id.etSupportAddress);

        final String cpfHint = etCpf == null || etCpf.getText() == null ? "" : etCpf.getText().toString().trim();

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Falar com atendimento")
                .setView(dialogView)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Enviar", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSend = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSend.setOnClickListener(v -> submitSupportRequest(
                    dialog,
                    btnSend,
                    etName,
                    etPhone,
                    etWhatsapp,
                    etAddress,
                    cpfHint
            ));
        });

        dialog.show();
    }

    private void openPasswordRecoveryDialog(EditText etCpf) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_login_password_recovery, null, false);

        EditText etRecoveryCpf = dialogView.findViewById(R.id.etPasswordRecoveryCpf);
        Button btnLookup = dialogView.findViewById(R.id.btnPasswordRecoveryLookup);
        TextView tvStatus = dialogView.findViewById(R.id.tvPasswordRecoveryStatus);
        RadioGroup rgChannel = dialogView.findViewById(R.id.rgPasswordRecoveryChannel);
        RadioButton rbEmail = dialogView.findViewById(R.id.rbPasswordRecoveryEmail);
        RadioButton rbWhatsapp = dialogView.findViewById(R.id.rbPasswordRecoveryWhatsapp);

        String cpfHint = etCpf == null || etCpf.getText() == null ? "" : etCpf.getText().toString().trim();
        if (!cpfHint.isEmpty()) etRecoveryCpf.setText(cpfHint);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Recuperar acesso ao app")
                .setView(dialogView)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Enviar senha provisoria", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSend = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSend.setEnabled(false);

            rgChannel.setOnCheckedChangeListener((group, checkedId) -> {
                boolean hasSelection = checkedId == R.id.rbPasswordRecoveryEmail || checkedId == R.id.rbPasswordRecoveryWhatsapp;
                btnSend.setEnabled(hasSelection);
            });

            btnLookup.setOnClickListener(v -> {
                String cpf = safeText(etRecoveryCpf);
                String digits = digitsOnly(cpf);

                if (digits.length() < 11) {
                    etRecoveryCpf.setError("Informe um CPF/CNPJ valido.");
                    etRecoveryCpf.requestFocus();
                    return;
                }

                rgChannel.clearCheck();
                rgChannel.setVisibility(View.GONE);
                rbEmail.setEnabled(false);
                rbWhatsapp.setEnabled(false);
                btnSend.setEnabled(false);

                btnLookup.setEnabled(false);
                btnLookup.setText("Consultando...");
                tvStatus.setText("Consultando cadastro...");

                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse response = ApiClient.passwordRecoveryLookup(cpf);
                        runOnUiThread(() -> {
                            btnLookup.setEnabled(true);
                            btnLookup.setText("Consultar cadastro");

                            if (!response.isSuccessful() || !response.json.optBoolean("ok", false)) {
                                String failMessage = sanitizePasswordRecoveryText(
                                        extractApiMessage(response, "Nao foi possivel consultar o cadastro neste momento.")
                                );
                                tvStatus.setText(failMessage);
                                Toast.makeText(
                                        this,
                                        failMessage,
                                        Toast.LENGTH_LONG
                                ).show();
                                return;
                            }

                            String emailRaw = response.json.optString("email", "").trim();
                            String whatsappRaw = response.json.optString("whatsapp", "").trim();
                            String emailMasked = response.json.optString("email_masked", "").trim();
                            String whatsappMasked = response.json.optString("whatsapp_masked", "").trim();
                            boolean recoverable = response.json.optBoolean("app_password_recoverable", true);

                            boolean hasEmail = !emailRaw.isEmpty();
                            boolean hasWhatsapp = !whatsappRaw.isEmpty();

                            rbEmail.setEnabled(recoverable && hasEmail);
                            rbWhatsapp.setEnabled(recoverable && hasWhatsapp);

                            rbEmail.setText(hasEmail
                                    ? "Receber por e-mail (" + emailMasked + ")"
                                    : "Receber por e-mail (nao cadastrado)");

                            rbWhatsapp.setText(hasWhatsapp
                                    ? "Receber por WhatsApp (" + whatsappMasked + ")"
                                    : "Receber por WhatsApp (nao cadastrado)");

                            if (recoverable && hasEmail) {
                                rbEmail.setChecked(true);
                            } else if (recoverable && hasWhatsapp) {
                                rbWhatsapp.setChecked(true);
                            }

                            rgChannel.setVisibility(View.VISIBLE);

                            String statusMessage = primaryPasswordRecoveryStatusLine(
                                    response.json.optString("message", "").trim()
                            );
                            tvStatus.setText(statusMessage);
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnLookup.setEnabled(true);
                            btnLookup.setText("Consultar cadastro");
                            tvStatus.setText("Erro de conexao ao consultar cadastro.");
                            Toast.makeText(
                                    this,
                                    "Erro de conexao ao consultar cadastro.",
                                    Toast.LENGTH_LONG
                            ).show();
                        });
                    }
                }).start();
            });

            btnSend.setOnClickListener(v -> {
                String cpf = safeText(etRecoveryCpf);
                String digits = digitsOnly(cpf);
                if (digits.length() < 11) {
                    etRecoveryCpf.setError("Informe um CPF/CNPJ valido.");
                    etRecoveryCpf.requestFocus();
                    return;
                }

                String channel = "";
                if (rbEmail.isChecked()) {
                    channel = "email";
                } else if (rbWhatsapp.isChecked()) {
                    channel = "whatsapp";
                }

                if (channel.isEmpty()) {
                    Toast.makeText(this, "Escolha e-mail ou WhatsApp para continuar.", Toast.LENGTH_SHORT).show();
                    return;
                }

                btnSend.setEnabled(false);
                btnSend.setText("Enviando...");
                btnLookup.setEnabled(false);
                tvStatus.setText("Enviando senha provisoria...");

                String selectedChannel = channel;
                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse response = ApiClient.passwordRecoverySend(cpf, selectedChannel);
                        runOnUiThread(() -> {
                            btnSend.setEnabled(true);
                            btnSend.setText("Enviar senha provisoria");
                            btnLookup.setEnabled(true);

                            if (!response.isSuccessful() || !response.json.optBoolean("ok", false)) {
                                String failMessage = sanitizePasswordRecoveryText(
                                        extractApiMessage(response, "Nao foi possivel enviar a senha provisoria agora.")
                                );
                                tvStatus.setText(failMessage);
                                Toast.makeText(
                                        this,
                                        failMessage,
                                        Toast.LENGTH_LONG
                                ).show();
                                return;
                            }

                            String destinationMasked = response.json.optString("destination_masked", "").trim();
                            tvStatus.setText("Senha provisoria enviada.");
                            dialog.dismiss();
                            showPasswordRecoverySuccessDialog(selectedChannel, destinationMasked);
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnSend.setEnabled(true);
                            btnSend.setText("Enviar senha provisoria");
                            btnLookup.setEnabled(true);
                            tvStatus.setText("Erro de conexao ao enviar a senha provisoria.");
                            Toast.makeText(
                                    this,
                                    "Erro de conexao ao enviar a senha provisoria.",
                                    Toast.LENGTH_LONG
                            ).show();
                        });
                    }
                }).start();
            });
        });

        dialog.show();
    }

    private void showMandatoryAppPasswordSetupDialog(String token, String cpf, boolean rememberLogin) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        container.setPadding(pad, pad, pad, 0);

        EditText etNewPassword = new EditText(this);
        etNewPassword.setHint("Nova senha do app");
        etNewPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        EditText etConfirmPassword = new EditText(this);
        etConfirmPassword.setHint("Confirmar nova senha");
        etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        container.addView(etNewPassword);
        container.addView(etConfirmPassword);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Crie sua senha do app")
                .setMessage("No primeiro acesso, defina uma senha exclusiva para entrar no app nas proximas vezes.")
                .setView(container)
                .setCancelable(false)
                .setNegativeButton("Sair", (d, which) -> {
                    AppPrefs.clearSession(this);
                    SessionMemory.clear();
                    Toast.makeText(this, "Cadastro de senha cancelado. Entre novamente para continuar.", Toast.LENGTH_LONG).show();
                })
                .setPositiveButton("Salvar senha", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSave = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSave.setOnClickListener(v -> {
                String newPassword = safeText(etNewPassword);
                String confirmPassword = safeText(etConfirmPassword);

                if (newPassword.length() < 6) {
                    etNewPassword.setError("Use pelo menos 6 caracteres.");
                    etNewPassword.requestFocus();
                    return;
                }
                if (!newPassword.equals(confirmPassword)) {
                    etConfirmPassword.setError("A confirmacao nao confere.");
                    etConfirmPassword.requestFocus();
                    return;
                }

                btnSave.setEnabled(false);
                btnSave.setText("Salvando...");

                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse setupResp = ApiClient.setupAppPassword(token, newPassword, confirmPassword);
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar senha");

                            if (!setupResp.isSuccessful()) {
                                Toast.makeText(
                                        this,
                                        extractApiMessage(setupResp, "Nao foi possivel definir a senha do app."),
                                        Toast.LENGTH_LONG
                                ).show();
                                return;
                            }

                            Toast.makeText(this, "Senha do app definida com sucesso.", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            finalizeLoginSession(token, cpf, rememberLogin);
                            maybeOfferBiometricAfterLogin(rememberLogin);
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar senha");
                            Toast.makeText(this, "Erro de conexao ao definir a senha do app.", Toast.LENGTH_LONG).show();
                        });
                    }
                }).start();
            });
        });

        dialog.show();
    }

    private void showMandatoryAppPasswordChangeDialog(String token, String senhaAtual, String cpf, boolean rememberLogin) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        container.setPadding(pad, pad, pad, 0);

        EditText etNewPassword = new EditText(this);
        etNewPassword.setHint("Nova senha do app");
        etNewPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        EditText etConfirmPassword = new EditText(this);
        etConfirmPassword.setHint("Confirmar nova senha");
        etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        container.addView(etNewPassword);
        container.addView(etConfirmPassword);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Altere sua senha provisoria")
                .setMessage("Voce entrou com senha provisoria. Defina agora uma nova senha para continuar.")
                .setView(container)
                .setCancelable(false)
                .setNegativeButton("Sair", (d, which) -> {
                    AppPrefs.clearSession(this);
                    SessionMemory.clear();
                    Toast.makeText(this, "Troca de senha cancelada. Entre novamente para continuar.", Toast.LENGTH_LONG).show();
                })
                .setPositiveButton("Salvar senha", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSave = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSave.setOnClickListener(v -> {
                String newPassword = safeText(etNewPassword);
                String confirmPassword = safeText(etConfirmPassword);

                if (newPassword.length() < 6) {
                    etNewPassword.setError("Use pelo menos 6 caracteres.");
                    etNewPassword.requestFocus();
                    return;
                }
                if (!newPassword.equals(confirmPassword)) {
                    etConfirmPassword.setError("A confirmacao nao confere.");
                    etConfirmPassword.requestFocus();
                    return;
                }
                if (newPassword.equals(senhaAtual)) {
                    etNewPassword.setError("A nova senha deve ser diferente da senha provisoria.");
                    etNewPassword.requestFocus();
                    return;
                }

                btnSave.setEnabled(false);
                btnSave.setText("Salvando...");

                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse changeResp = ApiClient.changeAppPassword(token, senhaAtual, newPassword, confirmPassword);
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar senha");

                            if (!changeResp.isSuccessful()) {
                                Toast.makeText(
                                        this,
                                        extractApiMessage(changeResp, "Nao foi possivel alterar a senha do app."),
                                        Toast.LENGTH_LONG
                                ).show();
                                return;
                            }

                            Toast.makeText(this, "Senha alterada com sucesso.", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            finalizeLoginSession(token, cpf, rememberLogin);
                            maybeOfferBiometricAfterLogin(rememberLogin);
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar senha");
                            Toast.makeText(this, "Erro de conexao ao alterar a senha do app.", Toast.LENGTH_LONG).show();
                        });
                    }
                }).start();
            });
        });

        dialog.show();
    }

    private void finalizeLoginSession(String token, String cpf, boolean rememberLogin) {
        AppPrefs.setRememberLoginEnabled(this, rememberLogin);
        AppPrefs.setCpfCnpj(this, cpf);
        AppPrefs.setBackgroundAuthToken(this, token);

        if (rememberLogin) {
            AppPrefs.setAuthToken(this, token);
            SessionMemory.clear();
            SessionMemory.setBiometricUnlocked(true);
            return;
        }

        AppPrefs.setAuthToken(this, "");
        AppPrefs.setBiometricEnabled(this, false);
        SessionMemory.setAuthToken(token);
        SessionMemory.setCpfCnpj(cpf);
        SessionMemory.setBiometricUnlocked(true);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private String extractApiMessage(ApiClient.ApiResponse response, String fallback) {
        if (response == null || response.json == null) return fallback;
        String message = response.json.optString("message", "").trim();
        if (!message.isEmpty()) return message;
        String error = response.json.optString("error", "").trim();
        if (!error.isEmpty()) return error.replace('_', ' ');
        return fallback;
    }

    private String sanitizePasswordRecoveryText(String raw) {
        if (raw == null) return "";
        return raw
                .replaceAll("(?i)\\bsgp\\b", "sistema de origem")
                .replace("consulta_cliente", "consulta do cadastro")
                .trim();
    }

    private String primaryPasswordRecoveryStatusLine(String rawMessage) {
        String sanitized = sanitizePasswordRecoveryText(rawMessage);
        sanitized = sanitized.replaceAll("(?i)\\s*origem da consulta:.*", "").trim();
        if (sanitized.isEmpty()) {
            return "Escolha onde deseja receber sua senha provisoria.";
        }

        String[] lines = sanitized.split("\\R+");
        String firstLine = lines.length > 0 ? lines[0].trim() : "";
        if (firstLine.isEmpty()) {
            return "Escolha onde deseja receber sua senha provisoria.";
        }
        return firstLine;
    }

    private void submitSupportRequest(
            AlertDialog dialog,
            Button btnSend,
            EditText etName,
            EditText etPhone,
            EditText etWhatsapp,
            EditText etAddress,
            String cpfHint
    ) {
        String name = safeText(etName);
        String phone = safeText(etPhone);
        String whatsapp = safeText(etWhatsapp);
        String address = safeText(etAddress);

        if (name.length() < 3) {
            etName.setError("Informe seu nome completo.");
            etName.requestFocus();
            return;
        }
        if (digitsOnly(phone).length() < 10) {
            etPhone.setError("Informe um telefone valido.");
            etPhone.requestFocus();
            return;
        }
        if (digitsOnly(whatsapp).length() < 10) {
            etWhatsapp.setError("Informe um WhatsApp valido.");
            etWhatsapp.requestFocus();
            return;
        }
        if (address.length() < 8) {
            etAddress.setError("Informe o endereco de instalacao.");
            etAddress.requestFocus();
            return;
        }

        btnSend.setEnabled(false);
        btnSend.setText("Enviando...");

        new Thread(() -> {
            try {
                ApiClient.ApiResponse response = ApiClient.supportAccessRequest(
                        name,
                        phone,
                        whatsapp,
                        address,
                        cpfHint
                );

                runOnUiThread(() -> {
                    btnSend.setEnabled(true);
                    btnSend.setText("Enviar");

                    if (response.isSuccessful() && response.json.optBoolean("ok", false)) {
                        String protocolo = response.json.optString("protocolo", "").trim();
                        dialog.dismiss();
                        showSupportRequestSuccessDialog(protocolo);
                        return;
                    }

                    Toast.makeText(
                            this,
                            "Nao foi possivel enviar agora. Tente novamente em instantes.",
                            Toast.LENGTH_LONG
                    ).show();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnSend.setEnabled(true);
                    btnSend.setText("Enviar");
                    Toast.makeText(
                            this,
                            "Erro de conexao ao solicitar suporte.",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        }).start();
    }

    private String safeText(EditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private String digitsOnly(String value) {
        if (value == null) return "";
        return value.replaceAll("\\D+", "");
    }

    private void maybeOfferBiometricAfterLogin(boolean rememberLogin) {
        boolean alreadyEnabled = AppPrefs.isBiometricEnabled(this);
        boolean canAuthenticate = BiometricAuthHelper.canAuthenticate(this);

        if (!rememberLogin || alreadyEnabled || !canAuthenticate) {
            goToMain();
            return;
        }

        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.dialog_enable_biometric, null, false);
        MaterialButton btnEnableBiometric = dialogView.findViewById(R.id.btnBiometricEnable);
        MaterialButton btnNotNow = dialogView.findViewById(R.id.btnBiometricNotNow);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(dialogView)
                .setCancelable(true)
                .create();

        dialog.setOnCancelListener(d -> goToMain());
        dialog.setOnShowListener(d -> {
            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            dialogView.setAlpha(0f);
            dialogView.setScaleX(0.94f);
            dialogView.setScaleY(0.94f);
            dialogView.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(200)
                    .start();
        });

        btnNotNow.setOnClickListener(v -> {
            AppPrefs.setBiometricEnabled(this, false);
            dialog.dismiss();
            goToMain();
        });

        btnEnableBiometric.setOnClickListener(v -> {
            btnEnableBiometric.setEnabled(false);
            btnNotNow.setEnabled(false);
            btnEnableBiometric.setText("Validando biometria...");

            BiometricAuthHelper.authenticate(
                    this,
                    () -> runOnUiThread(() -> {
                        AppPrefs.setBiometricEnabled(this, true);
                        Toast.makeText(this, "Biometria ativada com sucesso.", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        goToMain();
                    }),
                    () -> runOnUiThread(() -> {
                        AppPrefs.setBiometricEnabled(this, false);
                        Toast.makeText(this, "Nao foi possivel ativar a biometria agora.", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        goToMain();
                    })
            );
        });

        dialog.show();
    }

    private void goToMain() {
        startActivity(new Intent(this, MainActivity.class));
        overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
        finish();
    }

    private void showSupportRequestSuccessDialog(String protocolo) {
        StringBuilder message = new StringBuilder();
        message.append("Solicitacao enviada com sucesso.\n\n");
        message.append("Nossa central vai entrar em contato em breve pelo WhatsApp informado.");
        if (!TextUtils.isEmpty(protocolo)) {
            message.append("\n\nProtocolo: ").append(protocolo);
        }

        new MaterialAlertDialogBuilder(this)
                .setTitle("Suporte solicitado")
                .setIcon(R.drawable.ic_fa_circle_check)
                .setMessage(message.toString())
                .setPositiveButton("OK", null)
                .show();
    }

    private void showPasswordRecoverySuccessDialog(String channel, String destinationMasked) {
        String channelLabel = "e-mail";
        if ("whatsapp".equalsIgnoreCase(channel)) channelLabel = "WhatsApp";

        StringBuilder message = new StringBuilder();
        message.append("Enviamos a senha provisoria para o ").append(channelLabel).append(" cadastrado.");
        if (!TextUtils.isEmpty(destinationMasked)) {
            message.append("\n\nDestino: ").append(destinationMasked);
        }
        message.append("\n\nDepois do login, altere sua senha do app.");

        new MaterialAlertDialogBuilder(this)
                .setTitle("Senha provisoria enviada")
                .setIcon(R.drawable.ic_fa_circle_check)
                .setMessage(message.toString())
                .setPositiveButton("OK", null)
                .show();
    }
}
