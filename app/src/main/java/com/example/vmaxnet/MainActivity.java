package com.example.vmaxnet;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.InputType;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class MainActivity extends AppCompatActivity {

    private final FakeRepository repository = FakeRepository.getInstance();

    private View homeTab;
    private View financeTab;
    private View internetTab;
    private View supportTab;
    private View profileTab;

    private TextView tvHomeServiceStatus;
    private TextView tvHomeInvoiceStatus;
    private TextView tvHomeInvoiceAmount;
    private TextView tvHomeInvoiceDue;
    private TextView tvHomeSpeed;
    private TextView tvHomeLatency;
    private TextView tvHomeQuality;
    private TextView tvHomeEventPrimary;
    private TextView tvHomeEventSecondary;
    private Button btnHomeCopyPix;
    private Button btnHomePay;

    private TextView tvFinanceOpenTotal;
    private LinearLayout listFinanceInvoices;

    private TextView tvInternetSpeedPlan;
    private TextView tvInternetEquipmentStatus;
    private TextView tvInternetDiagnosticSummary;
    private Button btnInternetChangeWifi;
    private Button btnInternetRestart;
    private Button btnInternetDiagnostic;
    private Button btnInternetOpenTicket;

    private Button btnSupportWhatsapp;
    private Button btnSupportChat;
    private Button btnSupportNewTicket;
    private Button btnSupportScheduleVisit;
    private LinearLayout listSupportTickets;

    private SwitchMaterial switchTheme;
    private SwitchMaterial switchNotifications;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(
                repository.isDarkModeEnabled() ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindTabs();
        bindViews();
        bindActions();
        renderAll();

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            renderTab(item.getItemId());
            return true;
        });

        renderTab(R.id.menu_inicio);
    }

    private void bindTabs() {
        homeTab = findViewById(R.id.tabHome);
        financeTab = findViewById(R.id.tabFinanceiro);
        internetTab = findViewById(R.id.tabInternet);
        supportTab = findViewById(R.id.tabSuporte);
        profileTab = findViewById(R.id.tabPerfil);
    }

    private void bindViews() {
        tvHomeServiceStatus = findViewById(R.id.tvHomeServiceStatus);
        tvHomeInvoiceStatus = findViewById(R.id.tvHomeInvoiceStatus);
        tvHomeInvoiceAmount = findViewById(R.id.tvHomeInvoiceAmount);
        tvHomeInvoiceDue = findViewById(R.id.tvHomeInvoiceDue);
        tvHomeSpeed = findViewById(R.id.tvHomeSpeed);
        tvHomeLatency = findViewById(R.id.tvHomeLatency);
        tvHomeQuality = findViewById(R.id.tvHomeQuality);
        tvHomeEventPrimary = findViewById(R.id.tvHomeEventPrimary);
        tvHomeEventSecondary = findViewById(R.id.tvHomeEventSecondary);
        btnHomeCopyPix = findViewById(R.id.btnHomeCopyPix);
        btnHomePay = findViewById(R.id.btnHomePay);

        tvFinanceOpenTotal = findViewById(R.id.tvFinanceOpenTotal);
        listFinanceInvoices = findViewById(R.id.listFinanceInvoices);

        tvInternetSpeedPlan = findViewById(R.id.tvInternetSpeedPlan);
        tvInternetEquipmentStatus = findViewById(R.id.tvInternetEquipmentStatus);
        tvInternetDiagnosticSummary = findViewById(R.id.tvInternetDiagnosticSummary);
        btnInternetChangeWifi = findViewById(R.id.btnInternetChangeWifi);
        btnInternetRestart = findViewById(R.id.btnInternetRestart);
        btnInternetDiagnostic = findViewById(R.id.btnInternetDiagnostic);
        btnInternetOpenTicket = findViewById(R.id.btnInternetOpenTicket);

        btnSupportWhatsapp = findViewById(R.id.btnSupportWhatsapp);
        btnSupportChat = findViewById(R.id.btnSupportChat);
        btnSupportNewTicket = findViewById(R.id.btnSupportNewTicket);
        btnSupportScheduleVisit = findViewById(R.id.btnSupportScheduleVisit);
        listSupportTickets = findViewById(R.id.listSupportTickets);

        switchTheme = findViewById(R.id.switchTheme);
        switchNotifications = findViewById(R.id.switchNotifications);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void bindActions() {
        btnHomeCopyPix.setOnClickListener(v -> copyPixCode());
        btnHomePay.setOnClickListener(v -> payCurrentInvoice(v));

        setupQuickAction(R.id.actionSecondVia, "Segunda via enviada para seu e-mail.");
        setupQuickAction(R.id.actionCopyPix, "Codigo Pix copiado.", this::copyPixCode);
        setupQuickAction(R.id.actionWifi, "Fluxo para alterar senha Wi-Fi iniciado.");
        setupQuickAction(R.id.actionReiniciar, "Reiniciando equipamento...", this::restartEquipment);
        setupQuickAction(R.id.actionDispositivos, "5 dispositivos conectados no momento.");
        setupQuickAction(R.id.actionChamado, "Abra um chamado na aba Suporte.");
        setupQuickAction(R.id.actionVisita, "Agendamento tecnico disponivel na aba Suporte.");
        setupQuickAction(R.id.actionUpgrade, "Upgrade disponivel: VMAX 800 Mbps.");
        setupQuickAction(R.id.actionInfoPagamento, "Comprovante recebido. Analise em ate 2 horas.");

        btnInternetChangeWifi.setOnClickListener(v -> showToast("Senha Wi-Fi alterada com sucesso."));
        btnInternetRestart.setOnClickListener(v -> restartEquipment(v));
        btnInternetDiagnostic.setOnClickListener(v -> {
            repository.runDiagnostics();
            renderNetwork();
            Snackbar.make(v, "Diagnostico concluido.", Snackbar.LENGTH_SHORT).show();
        });
        btnInternetOpenTicket.setOnClickListener(v -> {
            repository.addSupportTicket("Tecnico", "Chamado aberto via diagnostico inteligente");
            renderSupport();
            Snackbar.make(v, "Chamado tecnico criado com diagnostico anexo.", Snackbar.LENGTH_SHORT).show();
        });

        btnSupportWhatsapp.setOnClickListener(v -> showToast("Atalho do WhatsApp acionado."));
        btnSupportChat.setOnClickListener(v -> showToast("Chat interno iniciado."));
        btnSupportScheduleVisit.setOnClickListener(v -> showToast("Horario sugerido: 15/02/2026 as 14:00."));
        btnSupportNewTicket.setOnClickListener(v -> openNewTicketDialog());

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (repository.isDarkModeEnabled() == isChecked) {
                return;
            }
            repository.setDarkModeEnabled(isChecked);
            AppCompatDelegate.setDefaultNightMode(isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        });

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            repository.setNotificationsEnabled(isChecked);
            showToast(isChecked ? "Notificacoes ativadas." : "Notificacoes desativadas.");
        });

        btnLogout.setOnClickListener(v -> Snackbar.make(v, "Logout efetuado com seguranca.", Snackbar.LENGTH_SHORT).show());
    }

    private void setupQuickAction(int viewId, String message) {
        findViewById(viewId).setOnClickListener(v -> showToast(message));
    }

    private void setupQuickAction(int viewId, String message, Runnable action) {
        findViewById(viewId).setOnClickListener(v -> {
            action.run();
            showToast(message);
        });
    }

    private void renderAll() {
        renderHome();
        renderFinance();
        renderNetwork();
        renderSupport();
        renderProfile();
    }

    private void renderHome() {
        boolean connected = repository.isEquipmentOnline();
        tvHomeServiceStatus.setText(connected ? "Conectado" : "Sem sinal");
        tvHomeServiceStatus.setTextColor(getColor(connected ? R.color.vmx_success : R.color.vmx_danger));

        tvHomeInvoiceStatus.setText(repository.getCurrentInvoiceStatus());
        tvHomeInvoiceStatus.setTextColor(getColor("Paga".equals(repository.getCurrentInvoiceStatus()) ? R.color.vmx_success : R.color.vmx_warning));
        tvHomeInvoiceAmount.setText(repository.formatCurrency(repository.getCurrentInvoiceAmount()));
        tvHomeInvoiceDue.setText("Vencimento: " + repository.getCurrentInvoiceDueDate());
        btnHomePay.setText("Paga".equals(repository.getCurrentInvoiceStatus()) ? "Recibo" : "Pagar agora");

        tvHomeSpeed.setText(repository.getSpeedMbps() + "\nMbps");
        tvHomeLatency.setText(repository.getLatencyMs() + "ms\nLatencia");
        tvHomeQuality.setText(repository.getQuality() + "\nQualidade");

        if (repository.hasRegionalIncident()) {
            tvHomeEventPrimary.setText("Incidente regional\nOscilacao detectada na sua regiao");
            tvHomeEventSecondary.setText("Estamos atuando para normalizar o servico.");
        } else {
            tvHomeEventPrimary.setText("Manutencao programada\nAtualizacao de equipamentos na regiao Sul");
            tvHomeEventSecondary.setText("Rede estavel\nTodos os servicos operando normalmente na sua regiao");
        }
    }

    private void renderFinance() {
        tvFinanceOpenTotal.setText(repository.formatCurrency(repository.getOpenAmountTotal()));
        listFinanceInvoices.removeAllViews();

        for (FakeRepository.Invoice invoice : repository.getInvoices()) {
            TextView item = new TextView(this);
            item.setText(invoice.month + "    " + invoice.status + "    " + repository.formatCurrency(invoice.amount)
                    + "\nVenc: " + invoice.dueDate);
            item.setTextColor(getColor(android.R.color.white));
            item.setPadding(dp(14), dp(14), dp(14), dp(14));
            item.setBackgroundResource(R.drawable.bg_surface_card);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.topMargin = dp(8);
            item.setLayoutParams(params);

            listFinanceInvoices.addView(item);
        }
    }

    private void renderNetwork() {
        tvInternetSpeedPlan.setText(repository.getSpeedMbps() + " Mbps");
        tvInternetEquipmentStatus.setText("Equipamento: " + (repository.isEquipmentOnline() ? "Online" : "Offline"));
        tvInternetEquipmentStatus.setTextColor(getColor(repository.isEquipmentOnline() ? R.color.vmx_success : R.color.vmx_danger));

        String incidentText = repository.hasRegionalIncident() ? "detectado" : "nao detectado";
        tvInternetDiagnosticSummary.setText(
                "Incidente na regiao: " + incidentText
                        + "\nLatencia media: " + repository.getLatencyMs() + "ms"
                        + "\nQualidade: " + repository.getQuality()
        );

        renderHome();
    }

    private void renderSupport() {
        listSupportTickets.removeAllViews();

        for (FakeRepository.SupportTicket ticket : repository.getTickets()) {
            TextView item = new TextView(this);
            item.setText(ticket.subject + "\nProtocolo: " + ticket.protocol + " | " + ticket.category
                    + "\nStatus: " + ticket.status + " | " + ticket.date);
            item.setTextColor(getColor(android.R.color.white));
            item.setPadding(dp(14), dp(14), dp(14), dp(14));
            item.setBackgroundResource(R.drawable.bg_surface_card);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.topMargin = dp(8);
            item.setLayoutParams(params);

            listSupportTickets.addView(item);
        }
    }

    private void renderProfile() {
        if (switchTheme.isChecked() != repository.isDarkModeEnabled()) {
            switchTheme.setChecked(repository.isDarkModeEnabled());
        }
        if (switchNotifications.isChecked() != repository.isNotificationsEnabled()) {
            switchNotifications.setChecked(repository.isNotificationsEnabled());
        }
    }

    private void copyPixCode() {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("pix", repository.getPixCode());
        clipboard.setPrimaryClip(clip);
        showToast("Codigo Pix copiado.");
    }

    private void payCurrentInvoice(View view) {
        if (repository.payCurrentInvoice()) {
            renderHome();
            renderFinance();
            Snackbar.make(view, "Pagamento confirmado e recibo emitido.", Snackbar.LENGTH_SHORT).show();
        } else {
            Snackbar.make(view, "Fatura ja esta paga. Abrindo recibo.", Snackbar.LENGTH_SHORT).show();
        }
    }

    private void restartEquipment() {
        restartEquipment(findViewById(android.R.id.content));
    }

    private void restartEquipment(View anchorView) {
        repository.setEquipmentOnline(false);
        renderNetwork();
        Snackbar.make(anchorView, "Reiniciando roteador/ONU...", Snackbar.LENGTH_SHORT).show();

        anchorView.postDelayed(() -> {
            repository.setEquipmentOnline(true);
            repository.runDiagnostics();
            renderNetwork();
            Snackbar.make(anchorView, "Equipamento online novamente.", Snackbar.LENGTH_SHORT).show();
        }, 4000);
    }

    private void openNewTicketDialog() {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(20), dp(8), dp(20), dp(0));

        EditText categoryInput = new EditText(this);
        categoryInput.setHint("Categoria (Tecnico, Financeiro, Comercial)");
        categoryInput.setInputType(InputType.TYPE_CLASS_TEXT);

        EditText subjectInput = new EditText(this);
        subjectInput.setHint("Descreva o problema");
        subjectInput.setInputType(InputType.TYPE_CLASS_TEXT);

        container.addView(categoryInput);
        container.addView(subjectInput);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Novo chamado")
                .setView(container)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Abrir", (dialog, which) -> {
                    String category = categoryInput.getText().toString().trim();
                    String subject = subjectInput.getText().toString().trim();

                    if (category.isEmpty() || subject.isEmpty()) {
                        showToast("Preencha categoria e descricao.");
                        return;
                    }

                    repository.addSupportTicket(category, subject);
                    renderSupport();
                    showToast("Chamado aberto com sucesso.");
                })
                .show();
    }

    private void renderTab(int itemId) {
        homeTab.setVisibility(itemId == R.id.menu_inicio ? View.VISIBLE : View.GONE);
        financeTab.setVisibility(itemId == R.id.menu_financeiro ? View.VISIBLE : View.GONE);
        internetTab.setVisibility(itemId == R.id.menu_internet ? View.VISIBLE : View.GONE);
        supportTab.setVisibility(itemId == R.id.menu_suporte ? View.VISIBLE : View.GONE);
        profileTab.setVisibility(itemId == R.id.menu_perfil ? View.VISIBLE : View.GONE);
    }

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics()
        );
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
