package com.example.vmaxnet;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import java.util.concurrent.Executor;

public final class BiometricAuthHelper {

    private BiometricAuthHelper() {
    }

    public static boolean canAuthenticate(@NonNull AppCompatActivity activity) {
        int result = BiometricManager.from(activity).canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG
                        | BiometricManager.Authenticators.BIOMETRIC_WEAK
                        | BiometricManager.Authenticators.DEVICE_CREDENTIAL
        );
        return result == BiometricManager.BIOMETRIC_SUCCESS;
    }

    public static void authenticate(
            @NonNull AppCompatActivity activity,
            @NonNull Runnable onSuccess,
            @NonNull Runnable onError
    ) {
        authenticate(
                activity,
                "Desbloquear VMAXNET",
                "Confirme sua identidade para entrar",
                onSuccess,
                onError
        );
    }

    public static void authenticate(
            @NonNull AppCompatActivity activity,
            @NonNull String title,
            @NonNull String subtitle,
            @NonNull Runnable onSuccess,
            @NonNull Runnable onError
    ) {
        Executor executor = ContextCompat.getMainExecutor(activity);
        BiometricPrompt prompt = new BiometricPrompt(
                activity,
                executor,
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        onSuccess.run();
                    }

                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        onError.run();
                    }

                    @Override
                    public void onAuthenticationFailed() {
                        // User can try again.
                    }
                }
        );

        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle(title)
                .setSubtitle(subtitle)
                .setAllowedAuthenticators(
                        BiometricManager.Authenticators.BIOMETRIC_STRONG
                                | BiometricManager.Authenticators.BIOMETRIC_WEAK
                                | BiometricManager.Authenticators.DEVICE_CREDENTIAL
                )
                .build();

        prompt.authenticate(promptInfo);
    }
}
