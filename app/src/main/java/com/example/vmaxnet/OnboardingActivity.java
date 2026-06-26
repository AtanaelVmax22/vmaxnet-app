package com.example.vmaxnet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class OnboardingActivity extends AppCompatActivity {

    private static final int[] BACKGROUNDS = {
            R.drawable.onboarding_bg_1,
            R.drawable.onboarding_bg_2,
            R.drawable.onboarding_bg_3
    };

    private static final String[] TITLES = {
            "Controle sua internet com facilidade",
            "Tudo sobre sua conexao em um so lugar",
            "Atendimento rapido quando voce precisar"
    };

    private static final String[] DESCRIPTIONS = {
            "Pague suas faturas com Pix e acompanhe vencimentos em poucos toques.",
            "Gerencie seu Wi-Fi, veja dispositivos conectados e rode diagnosticos da rede.",
            "Abra chamado, fale no chat ou no WhatsApp e acompanhe tudo pelo app."
    };

    private int step = 0;

    private ImageView ivBackground;
    private TextView tvTitle;
    private TextView tvDescription;
    private TextView tvIndicator;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        enableFullscreen();
        setContentView(R.layout.activity_onboarding);

        ivBackground = findViewById(R.id.ivOnboardingBackground);
        tvTitle = findViewById(R.id.tvOnboardingTitle);
        tvDescription = findViewById(R.id.tvOnboardingDescription);
        tvIndicator = findViewById(R.id.tvOnboardingIndicator);
        btnNext = findViewById(R.id.btnOnboardingNext);
        Button btnSkip = findViewById(R.id.btnOnboardingSkip);

        btnSkip.setOnClickListener(v -> finishOnboarding());
        btnNext.setOnClickListener(v -> {
            if (step == TITLES.length - 1) {
                finishOnboarding();
                return;
            }
            step++;
            renderStep();
        });

        renderStep();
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

    private void renderStep() {
        ivBackground.setAlpha(0f);
        ivBackground.setImageResource(BACKGROUNDS[step]);
        ivBackground.animate().alpha(1f).setDuration(220).start();
        tvTitle.setText(TITLES[step]);
        tvDescription.setText(DESCRIPTIONS[step]);
        tvIndicator.setText((step + 1) + " / " + TITLES.length);
        btnNext.setText(step == TITLES.length - 1 ? "Comecar" : "Continuar");
    }

    private void finishOnboarding() {
        AppPrefs.setOnboardingDone(this, true);
        startActivity(new Intent(this, LoginActivity.class));
        overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
        finish();
    }
}
