package com.example.vmaxnet;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ContractChooserActivity extends AppCompatActivity {
    public static final String EXTRA_OPTIONS_JSON = "extra_options_json";
    public static final String EXTRA_PRESELECTED_CONTRATO = "extra_preselected_contrato";
    public static final String EXTRA_SELECTED_CONTRATO = "extra_selected_contrato";
    public static final int RESULT_LOGOUT = RESULT_FIRST_USER + 101;

    private static class ContractOption {
        String contratoId;
        String endereco;
    }

    private final List<ContractOption> options = new ArrayList<>();
    private final List<LinearLayout> optionCards = new ArrayList<>();
    private int selectedIndex = -1;

    private LinearLayout listContracts;
    private Button btnContinuar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        enableFullscreen();
        setContentView(R.layout.activity_contract_chooser);

        listContracts = findViewById(R.id.listContractOptions);
        btnContinuar = findViewById(R.id.btnContractContinue);
        Button btnSair = findViewById(R.id.btnContractExit);

        parseOptions(
                getIntent() == null ? "" : getIntent().getStringExtra(EXTRA_OPTIONS_JSON),
                getIntent() == null ? "" : getIntent().getStringExtra(EXTRA_PRESELECTED_CONTRATO)
        );
        renderOptions();

        btnSair.setOnClickListener(v -> {
            setResult(RESULT_LOGOUT);
            finish();
            overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
        });

        btnContinuar.setOnClickListener(v -> {
            if (selectedIndex < 0 || selectedIndex >= options.size()) {
                Toast.makeText(this, "Selecione um contrato para continuar.", Toast.LENGTH_SHORT).show();
                return;
            }

            ContractOption selected = options.get(selectedIndex);
            Intent data = new Intent();
            data.putExtra(EXTRA_SELECTED_CONTRATO, selected.contratoId);
            setResult(RESULT_OK, data);
            finish();
            overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
        });
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            enableFullscreen();
        }
    }

    @Override
    public void onBackPressed() {
        setResult(RESULT_CANCELED);
        super.onBackPressed();
        overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
    }

    private void parseOptions(String raw, String preselectedContrato) {
        options.clear();
        selectedIndex = -1;

        try {
            JSONArray arr = new JSONArray(raw == null ? "[]" : raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;
                String contratoId = obj.optString("contratoId", "").trim();
                if (contratoId.isEmpty()) continue;

                ContractOption option = new ContractOption();
                option.contratoId = contratoId;
                option.endereco = obj.optString("endereco", "").trim();
                if (option.endereco.isEmpty()) option.endereco = "Endereco de instalacao nao informado";
                options.add(option);
            }
        } catch (Exception ignored) {
        }

        if (options.isEmpty()) return;

        int preselectedIndex = 0;
        if (preselectedContrato != null && !preselectedContrato.trim().isEmpty()) {
            for (int i = 0; i < options.size(); i++) {
                if (preselectedContrato.trim().equals(options.get(i).contratoId)) {
                    preselectedIndex = i;
                    break;
                }
            }
        }
        selectedIndex = preselectedIndex;
    }

    private void renderOptions() {
        listContracts.removeAllViews();
        optionCards.clear();

        if (options.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("Nenhum contrato disponivel para selecao.");
            empty.setTextColor(getColor(android.R.color.white));
            listContracts.addView(empty);
            btnContinuar.setEnabled(false);
            return;
        }

        for (int i = 0; i < options.size(); i++) {
            ContractOption option = options.get(i);
            LinearLayout card = buildOptionCard(option, i);
            optionCards.add(card);
            listContracts.addView(card);
        }

        refreshSelectionUi();
    }

    private LinearLayout buildOptionCard(ContractOption option, int index) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(14), dp(14), dp(14));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(10);
        card.setLayoutParams(params);
        card.setClickable(true);
        card.setFocusable(true);
        card.setOnClickListener(v -> {
            selectedIndex = index;
            refreshSelectionUi();
        });

        LinearLayout topRow = new LinearLayout(this);
        topRow.setOrientation(LinearLayout.HORIZONTAL);
        topRow.setGravity(Gravity.CENTER_VERTICAL);
        topRow.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView title = new TextView(this);
        title.setText("Contrato " + option.contratoId);
        title.setTextColor(getColor(android.R.color.white));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        title.setTypeface(title.getTypeface(), android.graphics.Typeface.BOLD);
        title.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
        ));
        topRow.addView(title);

        TextView selectedChip = new TextView(this);
        selectedChip.setTag("selectedChip");
        selectedChip.setText("Selecionado");
        selectedChip.setTextColor(getColor(android.R.color.white));
        selectedChip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        selectedChip.setPadding(dp(8), dp(3), dp(8), dp(3));
        selectedChip.setBackgroundResource(R.drawable.bg_status_open);
        topRow.addView(selectedChip);
        card.addView(topRow);

        TextView address = new TextView(this);
        address.setText(option.endereco);
        address.setTextColor(getColor(R.color.vmx_text_secondary));
        address.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        address.setLineSpacing(0f, 1.1f);
        address.setPadding(0, dp(8), 0, 0);
        address.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_house, 0, 0, 0);
        address.setCompoundDrawablePadding(dp(6));
        card.addView(address);

        return card;
    }

    private void refreshSelectionUi() {
        for (int i = 0; i < optionCards.size(); i++) {
            LinearLayout card = optionCards.get(i);
            boolean selected = i == selectedIndex;
            card.setBackgroundResource(selected ? R.drawable.bg_contract_option_selected : R.drawable.bg_contract_option);
            TextView selectedChip = (TextView) findViewByTag(card, "selectedChip");
            if (selectedChip != null) {
                selectedChip.setVisibility(selected ? TextView.VISIBLE : TextView.GONE);
            }
        }
        btnContinuar.setEnabled(selectedIndex >= 0);
    }

    private android.view.View findViewByTag(LinearLayout parent, String tag) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            android.view.View child = parent.getChildAt(i);
            if (tag.equals(child.getTag())) return child;
            if (child instanceof LinearLayout) {
                android.view.View nested = findViewByTag((LinearLayout) child, tag);
                if (nested != null) return nested;
            }
        }
        return null;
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

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics()
        );
    }
}
