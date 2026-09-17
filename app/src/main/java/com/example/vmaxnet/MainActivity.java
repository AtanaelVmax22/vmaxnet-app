package com.example.vmaxnet;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.InputType;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.TextViewCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.switchmaterial.SwitchMaterial;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileReader;
import java.io.InputStream;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

public class MainActivity extends AppCompatActivity {
    private static final String SUPPORT_WHATSAPP_E164 = "558181713068";
    private static final String NOTIFICATION_CHANNEL_WIFI_UPDATES = "wifi_change_updates";
    private static final int TEST_NOTIFICATION_ID = 990100;
    private static final String STATE_DATA_LOADED = "state_data_loaded";
    private static final String STATE_SELECTED_TAB = "state_selected_tab";
    private static final String STATE_FINANCE_FILTER = "state_finance_filter";
    private static final String STATE_SELECTED_CONTRATO = "state_selected_contrato";
    private static final String STATE_CONTRATO_CHOSEN_SESSION = "state_contrato_chosen_session";
    private static final String STATE_CURRENT_PIX = "state_current_pix";
    private static final String STATE_CURRENT_BOLETO = "state_current_boleto";
    private static final String STATE_SUPPORT_SECTION = "state_support_section";
    private static final String STATE_SUPPORT_FAQ_QUERY = "state_support_faq_query";
    private static final String STATE_SUPPORT_CHAT_JSON = "state_support_chat_json";
    private static final String STATE_SUPPORT_CHAT_LAST_ID = "state_support_chat_last_id";
    private static final String STATE_SUPPORT_CHAT_SESSION_ACTIVE = "state_support_chat_session_active";
    private static final String STATE_SUPPORT_CHAT_PROTOCOL = "state_support_chat_protocol";
    private static final String TAG = "MainActivity";
    private static final String STATE_PROMESSA_PAGAMENTO_MES = "state_promessa_pagamento_mes";
    private static final String STATE_HOME_NOTICES_JSON = "state_home_notices_json";
    private static final String STATE_HOME_CONTRACT_STATUS = "state_home_contract_status";
    private static final String STATE_HOME_CONTRACT_STATUS_DISPLAY = "state_home_contract_status_display";
    private static final String STATE_HOME_CONTRACT_STATUS_CODE = "state_home_contract_status_code";
    private static final String STATE_HOME_CONTRACT_STATUS_REASON = "state_home_contract_status_reason";
    private static final String STATE_HOME_USAGE_AVAILABLE = "state_home_usage_available";
    private static final String STATE_HOME_USAGE_TOTAL_GB = "state_home_usage_total_gb";
    private static final String STATE_HOME_USAGE_DOWNLOAD_GB = "state_home_usage_download_gb";
    private static final String STATE_HOME_USAGE_UPLOAD_GB = "state_home_usage_upload_gb";
    private static final String STATE_HOME_USAGE_QUOTA_GB = "state_home_usage_quota_gb";
    private static final String STATE_HOME_USAGE_PERCENT = "state_home_usage_percent";
    private static final String STATE_HOME_USAGE_PERIOD = "state_home_usage_period";
    private static final String STATE_HOME_USAGE_UPDATED_AT = "state_home_usage_updated_at";
    private static final String STATE_PLAN_NAME = "state_plan_name";
    private static final String STATE_INTERNET_ADDRESS = "state_internet_address";
    private static final String STATE_INTERNET_DIAGNOSTIC_SUMMARY = "state_internet_diagnostic_summary";
    private static final String STATE_INTERNET_DIAGNOSTIC_CODE = "state_internet_diagnostic_code";
    private static final String STATE_INTERNET_DEVICES_ESTIMATE = "state_internet_devices_estimate";
    private static final String STATE_INTERNET_DEVICES_SCAN_AT = "state_internet_devices_scan_at";
    private static final String STATE_SPEED = "state_speed";
    private static final String STATE_SPEED_UP = "state_speed_up";
    private static final String STATE_LATENCY = "state_latency";
    private static final String STATE_QUALITY = "state_quality";
    private static final String STATE_INTERNET_SECTION = "state_internet_section";
    private static final String STATE_WIFI = "state_wifi";
    private static final String STATE_WIFI_SSID_24 = "state_wifi_ssid_24";
    private static final String STATE_WIFI_SSID_5 = "state_wifi_ssid_5";
    private static final String STATE_WIFI_MODE_CURRENT = "state_wifi_mode_current";
    private static final String STATE_WIFI_CONNECTED_DEVICES_JSON = "state_wifi_connected_devices_json";
    private static final String STATE_WIFI_CONNECTED_DEVICES_UPDATED_AT = "state_wifi_connected_devices_updated_at";
    private static final String STATE_WIFI_CONNECTED_DEVICES_LOADED_CONTRATO = "state_wifi_connected_devices_loaded_contrato";
    private static final String STATE_WIFI_PROFILE_LOADED_CONTRATO = "state_wifi_profile_loaded_contrato";
    private static final String STATE_WIFI_CHANGE_REQUEST_ID = "state_wifi_change_request_id";
    private static final String STATE_WIFI_CHANGE_PENDING = "state_wifi_change_pending";
    private static final String STATE_WIFI_CHANGE_SUPPORT_ESCALATED = "state_wifi_change_support_escalated";
    private static final String STATE_WIFI_CHANGE_STATUS = "state_wifi_change_status";
    private static final String STATE_WIFI_CHANGE_MESSAGE = "state_wifi_change_message";
    private static final String STATE_EQUIPMENT_ONLINE = "state_equipment_online";
    private static final String STATE_PPPOE_STATUS_KNOWN = "state_pppoe_status_known";
    private static final String STATE_INVOICES_JSON = "state_invoices_json";
    private static final String STATE_TICKETS_JSON = "state_tickets_json";
    private static final String STATE_FAQS_JSON = "state_faqs_json";
    private static final String STATE_PROFILE_NOME = "state_profile_nome";
    private static final String STATE_PROFILE_CPF = "state_profile_cpf";
    private static final String STATE_PROFILE_EMAIL = "state_profile_email";
    private static final String STATE_PROFILE_TELEFONE = "state_profile_telefone";
    private static final String STATE_PROFILE_ENDERECO = "state_profile_endereco";
    private static final String STATE_PROFILE_SINCE = "state_profile_since";
    private static final long SUPPORT_CHAT_POLL_MS = 4000L;
    private static final long BACK_PRESS_EXIT_WINDOW_MS = 1800L;
    private static final String EXTRA_OPEN_SUPPORT_CHAT = "open_support_chat";
    private static final long LATENCY_REFRESH_INTERVAL_MS = 90_000L;
    private static final int LATENCY_SAMPLE_TARGET = 3;
    private static final int LATENCY_TIMEOUT_MS = 2500;
    private static final String[] LATENCY_PROBE_URLS = new String[] {
            "https://cp.cloudflare.com/generate_204",
            "https://www.cloudflare.com/cdn-cgi/trace",
            "https://one.one.one.one/"
    };

    private static final int DIAG_STATUS_LOADING = -1;
    private static final int DIAG_STATUS_PENDING = 0;
    private static final int DIAG_STATUS_OK = 1;
    private static final int DIAG_STATUS_ALERT = 2;
    private static final int DIAG_STATUS_ERROR = 3;

    private enum FinanceFilter {
        ALL,
        OPEN,
        PAID,
        OVERDUE
    }

    private enum SupportSection {
        TICKETS,
        FAQ,
        CHAT
    }

    private enum InternetSection {
        OVERVIEW,
        WIFI,
        DIAGNOSTIC,
        HISTORY
    }

    private enum DiagnosticStep {
        WIFI,
        CENTRAL,
        FINANCE,
        EQUIPMENT,
        INTERNET
    }

    private static class InvoiceItem {
        String invoiceId;
        String faturaId;
        String month;
        String dueDate;
        double amount;
        String status;
        String pixCode;
        String barCode;
        String boletoUrl;
    }

    private static class TicketItem {
        String protocol;
        String category;
        String date;
        String subject;
        String status;
    }

    private static class FaqItem {
        String pergunta;
        String resposta;
        String categoria;
    }

    private static class HomeNoticeItem {
        String tipo;
        String titulo;
        String descricao;
    }

    private static class SupportChatMessageItem {
        long id;
        String from;
        String body;
        String mediaUrl;
        String mediaName;
        String mediaType;
        long mediaSize;
        long timestamp;
    }

    private static class ClientProfile {
        String nome = "Cliente";
        String cpfCnpj = "";
        String email = "";
        String telefone = "";
        String endereco = "";
        String since = "";
    }

    private static class ContractOption {
        String contratoId;
        String endereco;
    }

    private static class RouterConnectedDeviceItem {
        String mac;
        String ip;
        String band;
        String description;
        String time;
    }

    private View homeTab;
    private View financeTab;
    private View internetTab;
    private View supportTab;
    private View profileTab;

    private TextView tvHomeServiceStatus;
    private TextView tvHomeAvatar;
    private TextView tvHomeGreetingPrefix;
    private TextView tvHomeGreetingName;
    private TextView tvHomeContract;
    private TextView tvHomeInvoiceStatus;
    private TextView tvHomeInvoiceAmount;
    private TextView tvHomeInvoiceDue;
    private TextView tvHomeSpeed;
    private TextView tvHomeUpload;
    private TextView tvHomeDevices;
    private View cardHomeUsage;
    private TextView tvHomeUsagePeriod;
    private TextView tvHomeUsageTotal;
    private TextView tvHomeUsagePercent;
    private ProgressBar pbHomeUsagePercent;
    private TextView tvHomeUsageQuota;
    private TextView tvHomeUsageDownload;
    private TextView tvHomeUsageUpload;
    private TextView tvHomeUsageUpdated;
    private TextView tvHomeEventPrimary;
    private TextView tvHomeEventSecondary;
    private Button btnHomePay;
    private Button btnHomeSwitchContrato;

    private TextView tvFinanceOpenTotal;
    private LinearLayout listFinanceInvoices;
    private TextView chipFinanceAll;
    private TextView chipFinanceOpen;
    private TextView chipFinancePaid;
    private TextView chipFinanceOverdue;

    private TextView tvInternetAddress;
    private TextView tvInternetPlanName;
    private TextView tvInternetSpeedPlan;
    private TextView tvInternetSpeedUp;
    private TextView tvInternetEquipmentStatus;
    private TextView tvInternetWifiInfo;
    private TextView tvInternetWifiName24;
    private TextView tvInternetWifiName5;
    private TextView tvInternetWifiPasswordValue;
    private View layoutInternetWifiPasswordRow;
    private TextView tvInternetRouterDevicesMeta;
    private TextView tvInternetRouterDevicesBody;
    private TextView tvInternetDevicesCount;
    private TextView tvInternetHealthStatus;
    private TextView tvInternetHealthDetail;
    private ImageView ivInternetHealthIcon;
    private TextView tvInternetDiagnosticSummary;
    private TextView tvInternetWifiChangeStatus;
    private TextView tvInternetHistoryTitle;
    private TextView tvInternetHistoryBody;
    private TextView chipInternetOverview;
    private TextView chipInternetWifi;
    private TextView chipInternetDiagnostic;
    private TextView chipInternetHistory;
    private View sectionInternetOverview;
    private View sectionInternetWifi;
    private View internetWifiCardLoadingOverlay;
    private View internetRouterDevicesLoadingOverlay;
    private View sectionInternetDiagnostic;
    private View sectionInternetHistory;
    private TextView tvDiagWifiState;
    private TextView tvDiagCentralState;
    private TextView tvDiagFinanceState;
    private TextView tvDiagEquipmentState;
    private TextView tvDiagInternetState;
    private ImageView ivDiagWifi;
    private ImageView ivDiagCentral;
    private ImageView ivDiagFinance;
    private ImageView ivDiagEquipment;
    private ImageView ivDiagInternet;
    private ProgressBar pbDiagWifi;
    private ProgressBar pbDiagCentral;
    private ProgressBar pbDiagFinance;
    private ProgressBar pbDiagEquipment;
    private ProgressBar pbDiagInternet;
    private Button btnInternetChangeWifi;
    private ImageButton btnInternetToggleWifiPassword;
    private Button btnInternetLoadRouterDevices;
    private Button btnInternetRestart;
    private Button btnInternetDiagnostic;
    private Button btnInternetOpenTicket;

    private Button btnSupportWhatsapp;
    private Button btnSupportChat;
    private Button btnSupportNewTicket;
    private Button btnSupportChatSend;
    private Button btnSupportPromisePayment;
    private TextView chipSupportTickets;
    private TextView chipSupportFaq;
    private TextView chipSupportChat;
    private TextView tvSupportSectionTitle;
    private TextView tvSupportPromiseHint;
    private EditText etSupportFaqSearch;
    private EditText etSupportChatMessage;
    private LinearLayout listSupportTickets;
    private LinearLayout listSupportFaqs;
    private LinearLayout listSupportChatMessages;
    private TextView tvSupportChatInlineTitle;
    private View supportChatMessagesScroll;
    private LinearLayout supportTicketsContent;
    private LinearLayout supportFaqContent;
    private LinearLayout supportChatContent;
    private LinearLayout supportChatCard;
    private View supportPromiseCard;
    private View supportChatFullscreenOverlay;
    private View supportChatFullscreenContainer;
    private FrameLayout supportChatFullscreenHost;
    private ImageButton btnSupportChatFullscreenBack;
    private boolean supportChatFullscreen = false;
    private ViewGroup supportChatOriginalParent;
    private ViewGroup.LayoutParams supportChatOriginalLayoutParams;
    private int supportChatOriginalIndex = -1;

    private SwitchMaterial switchTheme;
    private SwitchMaterial switchNotifications;
    private Button btnTestNotification;
    private Button btnChangeAppPassword;
    private Button btnLogout;
    private TextView tvProfileAvatar;
    private TextView tvProfileName;
    private TextView tvProfileSince;
    private TextView tvProfileContractStatus;
    private TextView tvProfileCpfValue;
    private TextView tvProfileEmailValue;
    private TextView tvProfilePhoneValue;
    private TextView tvProfileAddressValue;
    private TextView tvProfileClientSinceValue;
    private BottomNavigationView bottomNavigation;
    private View loadingOverlay;
    private TextView tvLoadingMessage;
    private int loadingRequests = 0;

    private final List<InvoiceItem> invoices = new ArrayList<>();
    private final List<TicketItem> tickets = new ArrayList<>();
    private final List<FaqItem> faqs = new ArrayList<>();
    private final List<HomeNoticeItem> homeNotices = new ArrayList<>();
    private final List<SupportChatMessageItem> supportChatMessages = new ArrayList<>();
    private final ClientProfile clientProfile = new ClientProfile();

    private String authToken = "";
    private String selectedContrato = "";
    private String currentPixCode = "";
    private String currentBoletoUrl = "";
    private String expandedFinanceInvoiceKey = "";
    private FinanceFilter financeFilter = FinanceFilter.ALL;
    private SupportSection supportSection = SupportSection.TICKETS;
    private String supportFaqQuery = "";
    private int currentTabId = R.id.menu_inicio;

    private String homeContractStatus = "Indisponivel";
    private String homeContractStatusDisplayRaw = "";
    private String homeContractStatusCode = "";
    private String homeContractStatusReason = "";
    private boolean homeUsageAvailable = false;
    private double homeUsageTotalGb = 0.0;
    private double homeUsageDownloadGb = 0.0;
    private double homeUsageUploadGb = 0.0;
    private double homeUsageQuotaGb = 0.0;
    private int homeUsagePercent = -1;
    private String homeUsagePeriod = "";
    private String homeUsageUpdatedAt = "";
    private String internetPlanName = "Plano nao informado";
    private String internetAddress = "-";
    private String internetDiagnosticSummary = "";
    private String internetDiagnosticCode = "";
    private int internetDevicesEstimate = -1;
    private long internetDevicesLastScanAt = 0L;
    private boolean internetDevicesScanInProgress = false;
    private int speedMbps = 0;
    private int uploadMbps = 0;
    private int latencyMs = 0;
    private String quality = "N/D";
    private long latencyLastMeasuredAt = 0L;
    private boolean latencyMeasureInProgress = false;
    private String wifiInfo = "SSID: N/D | Canal: N/D";
    private String routerWifiSsid24 = "";
    private String routerWifiSsid5 = "";
    private String routerWifiPassword24 = "";
    private String routerWifiPassword5 = "";
    private String routerWifiModeCurrent = "single";
    private final List<RouterConnectedDeviceItem> routerConnectedDevices = new ArrayList<>();
    private String routerConnectedDevicesUpdatedAt = "";
    private String routerConnectedDevicesLoadedContrato = "";
    private String wifiProfileLoadedContrato = "";
    private boolean equipmentOnline = true;
    private boolean pppoeStatusKnown = false;
    private boolean hasLoadedData = false;
    private boolean hasChosenContratoThisSession = false;
    private boolean contratoSelectionInProgress = false;
    private boolean contratoChooserMandatory = false;
    private boolean promisePaymentRequestInProgress = false;
    private boolean wifiPasswordChangeInProgress = false;
    private boolean wifiProfileLoadInProgress = false;
    private boolean routerDevicesLoadInProgress = false;
    private boolean internetWifiPasswordVisible = false;
    private boolean wifiChangePending = false;
    private boolean wifiChangeSupportEscalated = false;
    private String wifiChangeRequestId = "";
    private String wifiChangeStatus = "";
    private String wifiChangeMessage = "";
    private InternetSection internetSection = InternetSection.OVERVIEW;
    private View pendingFetchAnchor;
    private boolean pendingFetchShowSuccessToast;
    private int promessaPagamentoMesCount = 0;
    private long lastBackPressedAtMs = 0L;
    private long supportChatLastMessageId = 0L;
    private boolean supportChatSessionActive = true;
    private boolean supportChatClosedToastShown = false;
    private String supportChatProtocol = "";
    private MediaPlayer supportChatAudioPlayer;
    private String supportChatAudioPlayingUrl = "";
    private int supportChatAudioDurationMs = 0;
    private SeekBar supportChatAudioSeekBar;
    private TextView supportChatAudioElapsedView;
    private TextView supportChatAudioDurationView;
    private String supportChatAudioUiUrl = "";
    private final Handler supportChatHandler = new Handler(Looper.getMainLooper());
    private final Runnable supportChatAudioProgressRunnable = new Runnable() {
        @Override
        public void run() {
            updateSupportChatAudioUi();
            if (supportChatAudioPlayer != null && supportChatAudioPlayer.isPlaying()) {
                supportChatHandler.postDelayed(this, 300L);
            }
        }
    };
    private final Runnable supportChatPollRunnable = new Runnable() {
        @Override
        public void run() {
            pollSupportChatUpdates();
            supportChatHandler.postDelayed(this, SUPPORT_CHAT_POLL_MS);
        }
    };

    private final ActivityResultLauncher<Intent> contratoChooserLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                contratoSelectionInProgress = false;
                boolean mandatorySelection = contratoChooserMandatory;
                contratoChooserMandatory = false;
                if (result.getResultCode() == ContractChooserActivity.RESULT_LOGOUT) {
                    forceLogoutFromContractChooser();
                    return;
                }
                if (result.getResultCode() != RESULT_OK || result.getData() == null) {
                    if (mandatorySelection && selectedContrato.isEmpty()) {
                        showToast("Selecao de contrato cancelada.");
                    }
                    return;
                }

                String contrato = result.getData().getStringExtra(ContractChooserActivity.EXTRA_SELECTED_CONTRATO);
                if (contrato == null || contrato.trim().isEmpty()) {
                    if (mandatorySelection && selectedContrato.isEmpty()) {
                        showToast("Contrato invalido.");
                    }
                    return;
                }

                selectedContrato = contrato.trim();
                clearWifiChangeState();
                routerWifiSsid24 = "";
                routerWifiSsid5 = "";
                routerWifiPassword24 = "";
                routerWifiPassword5 = "";
                routerWifiModeCurrent = "single";
                routerConnectedDevices.clear();
                routerConnectedDevicesUpdatedAt = "";
                routerConnectedDevicesLoadedContrato = "";
                routerDevicesLoadInProgress = false;
                wifiProfileLoadedContrato = "";
                internetWifiPasswordVisible = false;
                wifiInfo = "SSID: N/D | Canal: N/D";
                resetInternetDiagnosticState();
                synchronized (supportChatMessages) {
                    supportChatMessages.clear();
                }
                supportChatLastMessageId = 0L;
                supportChatSessionActive = true;
                supportChatClosedToastShown = false;
                supportChatProtocol = "";
                hasChosenContratoThisSession = true;
                AppPrefs.setSelectedContrato(this, selectedContrato);
                PushRegistrationHelper.registerIfPossible(this, authToken, selectedContrato);
                fetchRemoteData(pendingFetchAnchor, pendingFetchShowSuccessToast);
                ensureWifiProfileLoaded(false);
                loadRouterConnectedDevices(false);
            });

    private final ActivityResultLauncher<String> notificationsPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (!granted) {
                    AppPrefs.setNotificationsEnabled(this, false);
                    if (switchNotifications != null && switchNotifications.isChecked()) {
                        switchNotifications.setChecked(false);
                    }
                    WifiChangeStatusWorker.cancelAll(this);
                    showToast("Permissao de notificacoes negada.");
                    return;
                }
                syncWifiChangeBackgroundWatcher();
            });

    private void forceLogoutFromContractChooser() {
        showLoadingOverlay("Saindo...");
        new Thread(() -> {
            try {
                PushRegistrationHelper.unregisterBestEffort(this, authToken);
                ApiClient.logout(authToken);
            } catch (Exception ignored) {
            }

            runOnUiThread(() -> {
                hideLoadingOverlay();
                WifiChangeStatusWorker.cancelAll(this);
                AppPrefs.clearSession(this);
                SessionMemory.clear();
                goToLogin();
            });
        }).start();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        authToken = resolveAuthToken();
        if (authToken.isEmpty()) {
            goToLogin();
            return;
        }
        if (AppPrefs.getBackgroundAuthToken(this).trim().isEmpty()) {
            AppPrefs.setBackgroundAuthToken(this, authToken);
        }

        if (selectedContrato == null || selectedContrato.trim().isEmpty()) {
            selectedContrato = AppPrefs.getSelectedContrato(this);
        }
        PushRegistrationHelper.registerIfPossible(this, authToken, selectedContrato);
        if (wifiChangeRequestId == null || wifiChangeRequestId.trim().isEmpty()) {
            wifiChangeRequestId = AppPrefs.getWifiChangeWatchRequestId(this);
        }

        AppCompatDelegate.setDefaultNightMode(
                AppPrefs.isDarkModeEnabled(this) ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );

        if (AppPrefs.isBiometricEnabled(this) && !SessionMemory.isBiometricUnlocked()) {
            if (!BiometricAuthHelper.canAuthenticate(this)) {
                AppPrefs.setBiometricEnabled(this, false);
            } else {
                BiometricAuthHelper.authenticate(
                        this,
                        () -> {
                            SessionMemory.setBiometricUnlocked(true);
                            initMainUi(savedInstanceState);
                        },
                        this::finish
                );
                return;
            }
        }

        initMainUi(savedInstanceState);
    }

    private void initMainUi(Bundle savedInstanceState) {
        setContentView(R.layout.activity_main);
        applySystemBarsStyle();

        bindTabs();
        bindViews();
        applySupportChatFullscreenInsets();
        bindActions();

        bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            renderTab(item.getItemId());
            return true;
        });

        boolean restored = restoreUiState(savedInstanceState);
        int initialTab = restored ? currentTabId : R.id.menu_inicio;
        renderAll();
        renderTab(initialTab);
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(initialTab);
        }

        if (!restored) {
            fetchRemoteData(findViewById(android.R.id.content), false);
        } else {
            updateFinanceBadgeState();
            refreshWifiChangeStatusForSelectedContract(true);
        }

        if (AppPrefs.isNotificationsEnabled(this)) {
            ensureNotificationPermissionIfNeeded();
        }
        syncWifiChangeBackgroundWatcher();
        handleLaunchIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleLaunchIntent(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        startSupportChatPollingIfNeeded();
    }

    @Override
    protected void onPause() {
        stopSupportChatAudioPlayback();
        stopSupportChatPolling();
        super.onPause();
    }

    @Override
    public void onBackPressed() {
        if (handleBackNavigation()) {
            lastBackPressedAtMs = 0L;
            return;
        }

        long now = System.currentTimeMillis();
        if ((now - lastBackPressedAtMs) <= BACK_PRESS_EXIT_WINDOW_MS) {
            finish();
            return;
        }

        lastBackPressedAtMs = now;
        showToast("Pressione voltar novamente para sair.");
    }

    private boolean handleBackNavigation() {
        if (supportChatFullscreen) {
            exitSupportChatFullscreen();
            return true;
        }

        if (currentTabId == R.id.menu_financeiro && !TextUtils.isEmpty(expandedFinanceInvoiceKey)) {
            expandedFinanceInvoiceKey = "";
            renderFinance();
            return true;
        }

        if (currentTabId == R.id.menu_suporte && supportSection != SupportSection.TICKETS) {
            setSupportSection(SupportSection.TICKETS);
            return true;
        }

        if (currentTabId != R.id.menu_inicio) {
            if (bottomNavigation != null) {
                bottomNavigation.setSelectedItemId(R.id.menu_inicio);
            } else {
                renderTab(R.id.menu_inicio);
            }
            return true;
        }

        return false;
    }

    private void applySystemBarsStyle() {
        int statusColor = ContextCompat.getColor(this, R.color.vmx_bg_start);
        int navColor = ContextCompat.getColor(this, R.color.vmx_surface_soft);
        boolean darkMode = AppPrefs.isDarkModeEnabled(this);

        getWindow().setStatusBarColor(statusColor);
        getWindow().setNavigationBarColor(navColor);

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (controller != null) {
            controller.setAppearanceLightStatusBars(!darkMode);
            controller.setAppearanceLightNavigationBars(!darkMode);
        }
    }

    private String resolveAuthToken() {
        String memoryToken = SessionMemory.getAuthToken();
        if (!memoryToken.isEmpty()) return memoryToken;
        return AppPrefs.getAuthToken(this);
    }

    private void ensureNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return;
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED) {
            return;
        }
        notificationsPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
    }

    private void sendTestNotification() {
        if (!AppPrefs.isNotificationsEnabled(this)) {
            showToast("Ative as notificacoes para testar.");
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ensureNotificationPermissionIfNeeded();
            showToast("Permita notificacoes e toque novamente em Testar.");
            return;
        }

        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) {
            showToast("Nao foi possivel acessar o servico de notificacoes.");
            return;
        }
        ensureWifiUpdatesNotificationChannel(manager);

        Intent openIntent = new Intent(this, MainActivity.class);
        openIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                TEST_NOTIFICATION_ID,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        String contratoLabel = selectedContrato == null || selectedContrato.trim().isEmpty()
                ? "-"
                : selectedContrato.trim();
        String message = "Notificacoes do app ativas. Contrato: " + contratoLabel;

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_WIFI_UPDATES)
                .setSmallIcon(R.drawable.ic_fa_circle_check)
                .setContentTitle("Teste de notificacao VMAXNET")
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        NotificationManagerCompat.from(this).notify(TEST_NOTIFICATION_ID, builder.build());
        showToast("Notificacao de teste enviada.");
    }

    private void ensureWifiUpdatesNotificationChannel(NotificationManager manager) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;
        NotificationChannel existing = manager.getNotificationChannel(NOTIFICATION_CHANNEL_WIFI_UPDATES);
        if (existing != null) return;

        NotificationChannel channel = new NotificationChannel(
                NOTIFICATION_CHANNEL_WIFI_UPDATES,
                "Atualizacoes do Wi-Fi",
                NotificationManager.IMPORTANCE_HIGH
        );
        channel.setDescription("Notificacoes sobre alteracoes de Wi-Fi e atualizacoes do app.");
        manager.createNotificationChannel(channel);
    }

    private void showChangeAppPasswordDialog() {
        if (authToken == null || authToken.trim().isEmpty()) {
            showToast("Sessao invalida. Entre novamente.");
            return;
        }

        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        container.setPadding(pad, pad, pad, 0);

        EditText etCurrent = new EditText(this);
        etCurrent.setHint("Senha atual do app");
        etCurrent.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        EditText etNew = new EditText(this);
        etNew.setHint("Nova senha do app");
        etNew.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        EditText etConfirm = new EditText(this);
        etConfirm.setHint("Confirmar nova senha");
        etConfirm.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        container.addView(etCurrent);
        container.addView(etNew);
        container.addView(etConfirm);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Alterar senha do app")
                .setView(container)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Salvar", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnSave = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            btnSave.setOnClickListener(v -> {
                String current = etCurrent.getText() == null ? "" : etCurrent.getText().toString().trim();
                String newPassword = etNew.getText() == null ? "" : etNew.getText().toString().trim();
                String confirm = etConfirm.getText() == null ? "" : etConfirm.getText().toString().trim();

                if (current.length() < 4) {
                    etCurrent.setError("Informe sua senha atual.");
                    etCurrent.requestFocus();
                    return;
                }
                if (newPassword.length() < 6) {
                    etNew.setError("Use pelo menos 6 caracteres.");
                    etNew.requestFocus();
                    return;
                }
                if (!newPassword.equals(confirm)) {
                    etConfirm.setError("A confirmacao nao confere.");
                    etConfirm.requestFocus();
                    return;
                }

                btnSave.setEnabled(false);
                btnSave.setText("Salvando...");

                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse response = ApiClient.changeAppPassword(authToken, current, newPassword, confirm);
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar");

                            if (response.statusCode == 401) {
                                handleSessionExpiredFromWorker();
                                return;
                            }
                            if (!response.isSuccessful()) {
                                showToast(readApiMessage(response, "Nao foi possivel alterar a senha do app."));
                                return;
                            }

                            showToast("Senha do app alterada com sucesso.");
                            dialog.dismiss();
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnSave.setEnabled(true);
                            btnSave.setText("Salvar");
                            showToast("Erro de conexao ao alterar a senha.");
                        });
                    }
                }).start();
            });
        });

        dialog.show();
    }

    private void syncWifiChangeBackgroundWatcher() {
        String requestId = wifiChangeRequestId == null ? "" : wifiChangeRequestId.trim();
        String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        String persistedRequestId = AppPrefs.getWifiChangeWatchRequestId(this).trim();
        String persistedContrato = AppPrefs.getWifiChangeWatchContrato(this).trim();
        boolean hasPersistedWatch = !persistedRequestId.isEmpty() || !persistedContrato.isEmpty();

        if (requestId.isEmpty() && contrato.isEmpty()) {
            requestId = persistedRequestId;
            contrato = persistedContrato;
            if (wifiChangeRequestId == null || wifiChangeRequestId.trim().isEmpty()) {
                wifiChangeRequestId = requestId;
            }
            if (selectedContrato == null || selectedContrato.trim().isEmpty()) {
                selectedContrato = contrato;
            }
        }

        if (!AppPrefs.isNotificationsEnabled(this)) {
            AppPrefs.clearWifiChangeWatchState(this);
            WifiChangeStatusWorker.cancelAll(this);
            return;
        }
        if (requestId.isEmpty() && contrato.isEmpty()) {
            AppPrefs.clearWifiChangeWatchState(this);
            WifiChangeStatusWorker.cancelAll(this);
            return;
        }
        boolean statusUnknownButPersisted = hasPersistedWatch
                && !isWifiChangeCardLocked()
                && (wifiChangeStatus == null || wifiChangeStatus.trim().isEmpty());

        if (!isWifiChangeCardLocked() && !statusUnknownButPersisted) {
            AppPrefs.clearWifiChangeWatchState(this);
            WifiChangeStatusWorker.cancelAll(this);
            return;
        }
        AppPrefs.setWifiChangeWatchState(this, requestId, contrato);
        WifiChangeStatusWorker.enqueue(this, requestId, contrato);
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
        tvHomeAvatar = findViewById(R.id.tvHomeAvatar);
        tvHomeGreetingPrefix = findViewById(R.id.tvHomeGreetingPrefix);
        tvHomeGreetingName = findViewById(R.id.tvHomeGreetingName);
        tvHomeContract = findViewById(R.id.tvHomeContract);
        tvHomeInvoiceStatus = findViewById(R.id.tvHomeInvoiceStatus);
        tvHomeInvoiceAmount = findViewById(R.id.tvHomeInvoiceAmount);
        tvHomeInvoiceDue = findViewById(R.id.tvHomeInvoiceDue);
        tvHomeSpeed = findViewById(R.id.tvHomeSpeed);
        tvHomeUpload = findViewById(R.id.tvHomeUpload);
        tvHomeDevices = findViewById(R.id.tvHomeDevices);
        cardHomeUsage = findViewById(R.id.cardHomeUsage);
        tvHomeUsagePeriod = findViewById(R.id.tvHomeUsagePeriod);
        tvHomeUsageTotal = findViewById(R.id.tvHomeUsageTotal);
        tvHomeUsagePercent = findViewById(R.id.tvHomeUsagePercent);
        pbHomeUsagePercent = findViewById(R.id.pbHomeUsagePercent);
        tvHomeUsageQuota = findViewById(R.id.tvHomeUsageQuota);
        tvHomeUsageDownload = findViewById(R.id.tvHomeUsageDownload);
        tvHomeUsageUpload = findViewById(R.id.tvHomeUsageUpload);
        tvHomeUsageUpdated = findViewById(R.id.tvHomeUsageUpdated);
        tvHomeEventPrimary = findViewById(R.id.tvHomeEventPrimary);
        tvHomeEventSecondary = findViewById(R.id.tvHomeEventSecondary);
        btnHomePay = findViewById(R.id.btnHomePay);
        btnHomeSwitchContrato = findViewById(R.id.btnHomeSwitchContrato);

        tvFinanceOpenTotal = findViewById(R.id.tvFinanceOpenTotal);
        listFinanceInvoices = findViewById(R.id.listFinanceInvoices);
        chipFinanceAll = findViewById(R.id.chipFinanceAll);
        chipFinanceOpen = findViewById(R.id.chipFinanceOpen);
        chipFinancePaid = findViewById(R.id.chipFinancePaid);
        chipFinanceOverdue = findViewById(R.id.chipFinanceOverdue);
        applyFinanceChipIcons();

        tvInternetAddress = findViewById(R.id.tvInternetAddress);
        tvInternetPlanName = findViewById(R.id.tvInternetPlanName);
        tvInternetSpeedPlan = findViewById(R.id.tvInternetSpeedPlan);
        tvInternetSpeedUp = findViewById(R.id.tvInternetSpeedUp);
        tvInternetEquipmentStatus = findViewById(R.id.tvInternetEquipmentStatus);
        tvInternetWifiInfo = findViewById(R.id.tvInternetWifiInfo);
        tvInternetWifiName24 = findViewById(R.id.tvInternetWifiName24);
        tvInternetWifiName5 = findViewById(R.id.tvInternetWifiName5);
        tvInternetWifiPasswordValue = findViewById(R.id.tvInternetWifiPasswordValue);
        layoutInternetWifiPasswordRow = findViewById(R.id.layoutInternetWifiPasswordRow);
        tvInternetRouterDevicesMeta = findViewById(R.id.tvInternetRouterDevicesMeta);
        tvInternetRouterDevicesBody = findViewById(R.id.tvInternetRouterDevicesBody);
        tvInternetWifiChangeStatus = findViewById(R.id.tvInternetWifiChangeStatus);
        tvInternetDevicesCount = findViewById(R.id.tvInternetDevicesCount);
        tvInternetHealthStatus = findViewById(R.id.tvInternetHealthStatus);
        tvInternetHealthDetail = findViewById(R.id.tvInternetHealthDetail);
        ivInternetHealthIcon = findViewById(R.id.ivInternetHealthIcon);
        tvInternetDiagnosticSummary = findViewById(R.id.tvInternetDiagnosticSummary);
        tvInternetHistoryTitle = findViewById(R.id.tvInternetHistoryTitle);
        tvInternetHistoryBody = findViewById(R.id.tvInternetHistoryBody);
        chipInternetOverview = findViewById(R.id.chipInternetOverview);
        chipInternetWifi = findViewById(R.id.chipInternetWifi);
        chipInternetDiagnostic = findViewById(R.id.chipInternetDiagnostic);
        chipInternetHistory = findViewById(R.id.chipInternetHistory);
        applyInternetChipIcons();
        sectionInternetOverview = findViewById(R.id.sectionInternetOverview);
        sectionInternetWifi = findViewById(R.id.sectionInternetWifi);
        internetWifiCardLoadingOverlay = findViewById(R.id.internetWifiCardLoadingOverlay);
        internetRouterDevicesLoadingOverlay = findViewById(R.id.internetRouterDevicesLoadingOverlay);
        sectionInternetDiagnostic = findViewById(R.id.sectionInternetDiagnostic);
        sectionInternetHistory = findViewById(R.id.sectionInternetHistory);
        tvDiagWifiState = findViewById(R.id.tvDiagWifiState);
        tvDiagCentralState = findViewById(R.id.tvDiagCentralState);
        tvDiagFinanceState = findViewById(R.id.tvDiagFinanceState);
        tvDiagEquipmentState = findViewById(R.id.tvDiagEquipmentState);
        tvDiagInternetState = findViewById(R.id.tvDiagInternetState);
        ivDiagWifi = findViewById(R.id.ivDiagWifi);
        ivDiagCentral = findViewById(R.id.ivDiagCentral);
        ivDiagFinance = findViewById(R.id.ivDiagFinance);
        ivDiagEquipment = findViewById(R.id.ivDiagEquipment);
        ivDiagInternet = findViewById(R.id.ivDiagInternet);
        pbDiagWifi = findViewById(R.id.pbDiagWifi);
        pbDiagCentral = findViewById(R.id.pbDiagCentral);
        pbDiagFinance = findViewById(R.id.pbDiagFinance);
        pbDiagEquipment = findViewById(R.id.pbDiagEquipment);
        pbDiagInternet = findViewById(R.id.pbDiagInternet);
        btnInternetChangeWifi = findViewById(R.id.btnInternetChangeWifi);
        btnInternetToggleWifiPassword = findViewById(R.id.btnInternetToggleWifiPassword);
        btnInternetLoadRouterDevices = findViewById(R.id.btnInternetLoadRouterDevices);
        btnInternetRestart = findViewById(R.id.btnInternetRestart);
        btnInternetDiagnostic = findViewById(R.id.btnInternetDiagnostic);
        btnInternetOpenTicket = findViewById(R.id.btnInternetOpenTicket);

        if (tvInternetWifiPasswordValue != null) {
            tvInternetWifiPasswordValue.setOnClickListener(v -> copyWifiPasswordFromCard());
        }

        btnSupportWhatsapp = findViewById(R.id.btnSupportWhatsapp);
        btnSupportChat = findViewById(R.id.btnSupportChat);
        btnSupportNewTicket = findViewById(R.id.btnSupportNewTicket);
        btnSupportChatSend = findViewById(R.id.btnSupportChatSend);
        btnSupportPromisePayment = findViewById(R.id.btnSupportPromisePayment);
        chipSupportTickets = findViewById(R.id.chipSupportTickets);
        chipSupportFaq = findViewById(R.id.chipSupportFaq);
        chipSupportChat = findViewById(R.id.chipSupportChat);
        tvSupportSectionTitle = findViewById(R.id.tvSupportSectionTitle);
        tvSupportPromiseHint = findViewById(R.id.tvSupportPromiseHint);
        etSupportFaqSearch = findViewById(R.id.etSupportFaqSearch);
        etSupportChatMessage = findViewById(R.id.etSupportChatMessage);
        listSupportTickets = findViewById(R.id.listSupportTickets);
        listSupportFaqs = findViewById(R.id.listSupportFaqs);
        listSupportChatMessages = findViewById(R.id.listSupportChatMessages);
        tvSupportChatInlineTitle = findViewById(R.id.tvSupportChatInlineTitle);
        supportChatMessagesScroll = findViewById(R.id.supportChatMessagesScroll);
        supportTicketsContent = findViewById(R.id.supportTicketsContent);
        supportFaqContent = findViewById(R.id.supportFaqContent);
        supportChatContent = findViewById(R.id.supportChatContent);
        supportChatCard = findViewById(R.id.supportChatCard);
        supportPromiseCard = findViewById(R.id.supportPromiseCard);
        supportChatFullscreenOverlay = findViewById(R.id.supportChatFullscreenOverlay);
        supportChatFullscreenContainer = findViewById(R.id.supportChatFullscreenContainer);
        supportChatFullscreenHost = findViewById(R.id.supportChatFullscreenHost);
        btnSupportChatFullscreenBack = findViewById(R.id.btnSupportChatFullscreenBack);

        switchTheme = findViewById(R.id.switchTheme);
        switchNotifications = findViewById(R.id.switchNotifications);
        btnTestNotification = findViewById(R.id.btnTestNotification);
        btnChangeAppPassword = findViewById(R.id.btnChangeAppPassword);
        btnLogout = findViewById(R.id.btnLogout);
        tvProfileAvatar = findViewById(R.id.tvProfileAvatar);
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileSince = findViewById(R.id.tvProfileSince);
        tvProfileContractStatus = findViewById(R.id.tvProfileContractStatus);
        tvProfileCpfValue = findViewById(R.id.tvProfileCpfValue);
        tvProfileEmailValue = findViewById(R.id.tvProfileEmailValue);
        tvProfilePhoneValue = findViewById(R.id.tvProfilePhoneValue);
        tvProfileAddressValue = findViewById(R.id.tvProfileAddressValue);
        tvProfileClientSinceValue = findViewById(R.id.tvProfileClientSinceValue);

        loadingOverlay = findViewById(R.id.loadingOverlay);
        tvLoadingMessage = findViewById(R.id.tvLoadingMessage);
        if (loadingOverlay != null) {
            loadingOverlay.setAlpha(0f);
            loadingOverlay.setVisibility(View.GONE);
        }
        resetDiagnosticChecklistUi();
    }

    private void bindActions() {
        btnHomePay.setOnClickListener(this::openHomePaymentDialog);
        btnHomeSwitchContrato.setOnClickListener(this::openContractChooserFromHome);
        chipFinanceAll.setOnClickListener(v -> setFinanceFilter(FinanceFilter.ALL));
        chipFinanceOpen.setOnClickListener(v -> setFinanceFilter(FinanceFilter.OPEN));
        chipFinancePaid.setOnClickListener(v -> setFinanceFilter(FinanceFilter.PAID));
        chipFinanceOverdue.setOnClickListener(v -> setFinanceFilter(FinanceFilter.OVERDUE));

        setupQuickAction(R.id.actionSecondVia, "", this::openQuickSecondVia);
        setupQuickAction(R.id.actionCopyPix, "", this::openQuickCopyPix);
        setupQuickAction(R.id.actionWifi, "", this::openQuickWifiPassword);
        setupQuickAction(R.id.actionReiniciar, "", this::openQuickRestartEquipment);
        setupQuickAction(R.id.actionDispositivos, "", this::openQuickDevices);
        setupQuickAction(R.id.actionVisita, "", this::openQuickTechVisit);
        setupQuickAction(R.id.actionUpgrade, "", this::openQuickUpgrade);
        setupQuickAction(R.id.actionInfoPagamento, "", this::openQuickPaymentInfo);

        btnInternetChangeWifi.setOnClickListener(v -> showWifiPasswordChangeDialog());
        if (btnInternetToggleWifiPassword != null) {
            btnInternetToggleWifiPassword.setOnClickListener(v -> toggleInternetWifiPasswordVisibility());
        }
        if (btnInternetLoadRouterDevices != null) {
            btnInternetLoadRouterDevices.setOnClickListener(v -> loadRouterConnectedDevices(true));
        }
        if (btnInternetRestart != null) {
            btnInternetRestart.setVisibility(View.GONE);
        }
        btnInternetDiagnostic.setOnClickListener(this::runInternetDiagnostic);
        btnInternetOpenTicket.setOnClickListener(v -> showToast("Abertura de chamado indisponivel neste momento."));
        if (chipInternetOverview != null) chipInternetOverview.setOnClickListener(v -> setInternetSection(InternetSection.OVERVIEW));
        if (chipInternetWifi != null) chipInternetWifi.setOnClickListener(v -> setInternetSection(InternetSection.WIFI));
        if (chipInternetDiagnostic != null) chipInternetDiagnostic.setOnClickListener(v -> setInternetSection(InternetSection.DIAGNOSTIC));
        if (chipInternetHistory != null) chipInternetHistory.setOnClickListener(v -> setInternetSection(InternetSection.HISTORY));

        btnSupportWhatsapp.setOnClickListener(v -> openSupportWhatsapp());
        btnSupportChat.setOnClickListener(v -> setSupportSection(SupportSection.CHAT));
        btnSupportNewTicket.setOnClickListener(v -> openNewTicketDialog());
        if (btnSupportPromisePayment != null) {
            btnSupportPromisePayment.setOnClickListener(v -> showPromisePaymentDialog());
        }
        if (btnSupportChatFullscreenBack != null) {
            btnSupportChatFullscreenBack.setOnClickListener(v -> exitSupportChatFullscreen());
        }
        if (btnSupportChatSend != null) {
            btnSupportChatSend.setOnClickListener(v -> sendSupportChatMessage());
        }
        if (chipSupportTickets != null) chipSupportTickets.setOnClickListener(v -> setSupportSection(SupportSection.TICKETS));
        if (chipSupportFaq != null) chipSupportFaq.setOnClickListener(v -> setSupportSection(SupportSection.FAQ));
        if (chipSupportChat != null) chipSupportChat.setOnClickListener(v -> setSupportSection(SupportSection.CHAT));
        if (etSupportFaqSearch != null) {
            etSupportFaqSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    supportFaqQuery = s == null ? "" : s.toString();
                    if (supportSection == SupportSection.FAQ) {
                        renderSupport();
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {
                }
            });
        }

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (AppPrefs.isDarkModeEnabled(this) == isChecked) {
                return;
            }
            AppPrefs.setDarkModeEnabled(this, isChecked);
            AppCompatDelegate.setDefaultNightMode(isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            recreate();
        });

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            AppPrefs.setNotificationsEnabled(this, isChecked);
            if (isChecked) {
                ensureNotificationPermissionIfNeeded();
                syncWifiChangeBackgroundWatcher();
            } else {
                WifiChangeStatusWorker.cancelAll(this);
            }
            showToast(isChecked ? "Notificacoes ativadas." : "Notificacoes desativadas.");
        });

        if (btnTestNotification != null) {
            btnTestNotification.setOnClickListener(v -> sendTestNotification());
        }
        if (btnChangeAppPassword != null) {
            btnChangeAppPassword.setOnClickListener(v -> showChangeAppPasswordDialog());
        }

        btnLogout.setOnClickListener(v -> logout());
    }

    private void applySupportChatFullscreenInsets() {
        if (supportChatFullscreenOverlay == null || supportChatFullscreenContainer == null) return;

        final int baseStart = supportChatFullscreenContainer.getPaddingStart();
        final int baseTop = supportChatFullscreenContainer.getPaddingTop();
        final int baseEnd = supportChatFullscreenContainer.getPaddingEnd();
        final int baseBottom = supportChatFullscreenContainer.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(supportChatFullscreenOverlay, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            androidx.core.graphics.Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            int bottomInset = Math.max(bars.bottom, ime.bottom);
            supportChatFullscreenContainer.setPaddingRelative(
                    baseStart,
                    baseTop + bars.top,
                    baseEnd,
                    baseBottom + bottomInset
            );
            return insets;
        });
        ViewCompat.requestApplyInsets(supportChatFullscreenOverlay);
    }

    private void resetInternetDiagnosticState() {
        internetDiagnosticSummary = "";
        internetDiagnosticCode = "";
        resetDiagnosticChecklistUi();
    }

    private void scanLocalWifiDevicesEstimate(boolean showToastWhenDone) {
        if (internetDevicesScanInProgress) return;
        if (!isWifiConnected()) {
            internetDevicesEstimate = -1;
            internetDevicesLastScanAt = System.currentTimeMillis();
            renderNetwork();
            if (showToastWhenDone) {
                showToast("Conecte-se ao Wi-Fi para contar dispositivos.");
            }
            return;
        }

        internetDevicesScanInProgress = true;
        renderNetwork();

        new Thread(() -> {
            int estimate = estimateWifiDevicesFromArp();
            runOnUiThread(() -> {
                internetDevicesScanInProgress = false;
                internetDevicesEstimate = estimate;
                internetDevicesLastScanAt = System.currentTimeMillis();
                renderNetwork();
                if (showToastWhenDone) {
                    if (estimate > 0) {
                        showToast("Dispositivos detectados (estimado): " + estimate);
                    } else {
                        showToast("Nao foi possivel detectar dispositivos agora.");
                    }
                }
            });
        }).start();
    }

    private int estimateWifiDevicesFromArp() {
        String ownIp = currentWifiIpAddress();
        String gatewayIp = currentGatewayIpAddress();

        Set<String> macs = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader("/proc/net/arp"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("IP") || line.trim().isEmpty()) continue;
                String[] parts = line.trim().split("\\s+");
                if (parts.length < 6) continue;

                String ip = parts[0].trim();
                String flags = parts[2].trim();
                String mac = parts[3].trim();
                String dev = parts[5].trim();

                if (!"0x2".equals(flags)) continue;
                if (mac.isEmpty() || "00:00:00:00:00:00".equals(mac)) continue;
                if (!dev.startsWith("wlan")) continue;
                if (!ownIp.isEmpty() && ownIp.equals(ip)) continue;
                if (!gatewayIp.isEmpty() && gatewayIp.equals(ip)) continue;

                macs.add(mac.toLowerCase(Locale.ROOT));
            }
        } catch (Exception ignored) {
        }

        // +1 para incluir este aparelho conectado no Wi-Fi.
        int total = macs.size() + 1;
        return Math.max(total, 1);
    }

    private String currentWifiIpAddress() {
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
            if (wifiManager == null || wifiManager.getConnectionInfo() == null) return "";
            int ip = wifiManager.getConnectionInfo().getIpAddress();
            if (ip == 0) return "";
            return intToIp(ip);
        } catch (Exception ignored) {
            return "";
        }
    }

    private String currentGatewayIpAddress() {
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
            if (wifiManager == null) return "";
            DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
            if (dhcpInfo == null || dhcpInfo.gateway == 0) return "";
            return intToIp(dhcpInfo.gateway);
        } catch (Exception ignored) {
            return "";
        }
    }

    private String intToIp(int value) {
        return (value & 0xFF) + "."
                + ((value >> 8) & 0xFF) + "."
                + ((value >> 16) & 0xFF) + "."
                + ((value >> 24) & 0xFF);
    }

    private void runInternetDiagnostic(View anchor) {
        String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty()) {
            showToast("Selecione um contrato para diagnosticar.");
            return;
        }

        btnInternetDiagnostic.setEnabled(false);
        btnInternetDiagnostic.setText("Diagnosticando...");
        tvInternetDiagnosticSummary.setText("Executando diagnostico da rede...");
        tvInternetDiagnosticSummary.setTextColor(getColor(R.color.vmx_text_secondary));
        resetDiagnosticChecklistUi();

        new Thread(() -> {
            setDiagnosticStepLoading(DiagnosticStep.WIFI, "Verificando...");
            sleepShort(280);
            boolean wifiConnected = isWifiConnected();
            setDiagnosticStepState(
                    DiagnosticStep.WIFI,
                    wifiConnected ? DIAG_STATUS_OK : DIAG_STATUS_ALERT,
                    wifiConnected ? "Conectado" : "Sem Wi-Fi"
            );
            sleepShort(220);

            setDiagnosticStepLoading(DiagnosticStep.CENTRAL, "Verificando...");

            ApiClient.ApiResponse response;
            try {
                response = ApiClient.diagnosticoRede(authToken, contrato);
            } catch (Exception e) {
                response = new ApiClient.ApiResponse(500, new JSONObject(), "");
            }

            if (response.statusCode == 401) {
                handleSessionExpiredFromWorker();
                runOnUiThread(() -> {
                    btnInternetDiagnostic.setEnabled(true);
                    btnInternetDiagnostic.setText("Executar diagnostico");
                });
                return;
            }

            boolean centralOk = response.isSuccessful() && response.json.optBoolean("ok", false);
            setDiagnosticStepState(
                    DiagnosticStep.CENTRAL,
                    centralOk ? DIAG_STATUS_OK : DIAG_STATUS_ERROR,
                    centralOk ? "Conectada" : "Falha na consulta"
            );
            sleepShort(220);

            String apiCode = response.json.optString("code", "").trim();
            String apiSummary = response.json.optString("summary", "").trim();
            JSONObject checks = response.json.optJSONObject("checks");

            setDiagnosticStepLoading(DiagnosticStep.FINANCE, "Verificando...");
            sleepShort(180);
            int overdue = checks == null ? -1 : checks.optInt("overdue_invoices", 0);
            boolean blockedByFinance = checks != null && checks.optBoolean("blocked_by_finance", false);
            if (!centralOk) {
                setDiagnosticStepState(DiagnosticStep.FINANCE, DIAG_STATUS_ALERT, "Nao validado");
            } else if (blockedByFinance) {
                setDiagnosticStepState(DiagnosticStep.FINANCE, DIAG_STATUS_ERROR, "Bloqueio financeiro");
            } else if (overdue > 0) {
                setDiagnosticStepState(DiagnosticStep.FINANCE, DIAG_STATUS_ALERT, overdue + " vencida(s)");
            } else {
                setDiagnosticStepState(DiagnosticStep.FINANCE, DIAG_STATUS_OK, "Sem pendencias");
            }
            sleepShort(180);

            setDiagnosticStepLoading(DiagnosticStep.EQUIPMENT, "Verificando...");
            sleepShort(180);
            Boolean equipmentOnlineResult = optNullableBoolean(checks, "equipment_online");
            if (!centralOk) {
                setDiagnosticStepState(DiagnosticStep.EQUIPMENT, DIAG_STATUS_ALERT, "Nao validado");
            } else if (equipmentOnlineResult == null) {
                setDiagnosticStepState(DiagnosticStep.EQUIPMENT, DIAG_STATUS_ALERT, "Indisponivel");
            } else if (equipmentOnlineResult) {
                setDiagnosticStepState(DiagnosticStep.EQUIPMENT, DIAG_STATUS_OK, "Online");
            } else {
                setDiagnosticStepState(DiagnosticStep.EQUIPMENT, DIAG_STATUS_ERROR, "Offline");
            }
            sleepShort(180);

            setDiagnosticStepLoading(DiagnosticStep.INTERNET, "Verificando...");
            sleepShort(180);
            boolean internetReachable = isInternetReachable();
            setDiagnosticStepState(
                    DiagnosticStep.INTERNET,
                    internetReachable ? DIAG_STATUS_OK : DIAG_STATUS_ALERT,
                    internetReachable ? "OK" : "Sem resposta"
            );

            if (apiSummary.isEmpty()) {
                apiSummary = centralOk
                        ? "Nao foi possivel montar o resumo completo agora."
                        : "Nao foi possivel obter diagnostico completo pela central.";
            }

            String localWifi = wifiConnected ? "Wi-Fi conectado" : "Wi-Fi desconectado";
            String localInternet = internetReachable ? "Internet no aparelho: OK" : "Internet no aparelho: sem resposta";

            if (apiCode.isEmpty()) {
                if (!centralOk) {
                    apiCode = "CENTRAL_UNAVAILABLE";
                } else if (!internetReachable) {
                    apiCode = "LOCAL_NO_INTERNET";
                } else if (!wifiConnected) {
                    apiCode = "LOCAL_NOT_WIFI";
                }
            }

            StringBuilder finalSummary = new StringBuilder();
            finalSummary.append(diagnosticHeadline(apiCode)).append("\n");
            finalSummary.append("Resumo: ").append(apiSummary);
            finalSummary.append("\n\nSinal local do aparelho:");
            finalSummary.append("\n").append(wifiConnected ? "✅" : "⚠️").append(" ").append(localWifi);
            finalSummary.append("\n").append(internetReachable ? "✅" : "⚠️").append(" ").append(localInternet);
            finalSummary.append("\n\nProximo passo: ").append(diagnosticNextAction(apiCode));

            final String finalCode = apiCode;
            final String finalText = finalSummary.toString().trim();
            runOnUiThread(() -> {
                internetDiagnosticCode = finalCode;
                internetDiagnosticSummary = finalText;
                renderNetwork();
                btnInternetDiagnostic.setEnabled(true);
                btnInternetDiagnostic.setText("Executar diagnostico");
                if (anchor != null) {
                    Snackbar.make(anchor, "Diagnostico concluido.", Snackbar.LENGTH_SHORT).show();
                } else {
                    showToast("Diagnostico concluido.");
                }
            });
        }).start();
    }

    private String diagnosticHeadline(String code) {
        String normalized = code == null ? "" : code.trim().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) return "⚠️ Diagnostico concluido (parcial)";
        if ("OK".equals(normalized)) return "✅ Diagnostico concluido";
        if (normalized.contains("OFFLINE")
                || normalized.contains("BLOCK")
                || normalized.contains("INACTIVE")) {
            return "❌ Diagnostico concluido com falha";
        }
        return "⚠️ Diagnostico concluido com alerta";
    }

    private String diagnosticNextAction(String code) {
        String normalized = code == null ? "" : code.trim().toUpperCase(Locale.ROOT);
        if ("OK".equals(normalized)) {
            return "Conexao estavel. Se notar lentidao, reinicie o roteador e rode o teste novamente.";
        }
        if (normalized.contains("BLOCK")) {
            return "Regularize as faturas em aberto e solicite liberacao no app.";
        }
        if (normalized.contains("OFFLINE")) {
            return "Reinicie roteador/ONU, confira os cabos e aguarde 2 minutos.";
        }
        if (normalized.contains("INACTIVE")) {
            return "Entre em contato com a central para regularizar o contrato.";
        }
        if (normalized.contains("CENTRAL_UNAVAILABLE")) {
            return "Tente novamente em alguns minutos. A central pode estar instavel.";
        }
        if (normalized.contains("LOCAL_NO_INTERNET")) {
            return "Verifique seu sinal local e teste abrir um site no navegador.";
        }
        if (normalized.contains("LOCAL_NOT_WIFI")) {
            return "Conecte-se no Wi-Fi do contrato e execute o diagnostico novamente.";
        }
        return "Se o problema continuar, abra um chamado com o diagnostico.";
    }

    private void sleepShort(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    private Boolean optNullableBoolean(JSONObject obj, String key) {
        if (obj == null || key == null || key.trim().isEmpty()) return null;
        if (!obj.has(key) || obj.isNull(key)) return null;
        Object raw = obj.opt(key);
        if (raw instanceof Boolean) return (Boolean) raw;
        if (raw == null) return null;

        String value = raw.toString().trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty() || "null".equals(value)) return null;
        if ("1".equals(value) || "true".equals(value) || "online".equals(value) || "on".equals(value)) return true;
        if ("0".equals(value) || "false".equals(value) || "offline".equals(value) || "off".equals(value)) return false;
        return null;
    }

    private void resetDiagnosticChecklistUi() {
        setDiagnosticStepState(DiagnosticStep.WIFI, DIAG_STATUS_PENDING, "Aguardando");
        setDiagnosticStepState(DiagnosticStep.CENTRAL, DIAG_STATUS_PENDING, "Aguardando");
        setDiagnosticStepState(DiagnosticStep.FINANCE, DIAG_STATUS_PENDING, "Aguardando");
        setDiagnosticStepState(DiagnosticStep.EQUIPMENT, DIAG_STATUS_PENDING, "Aguardando");
        setDiagnosticStepState(DiagnosticStep.INTERNET, DIAG_STATUS_PENDING, "Aguardando");
    }

    private void setDiagnosticStepLoading(DiagnosticStep step, String text) {
        setDiagnosticStepState(step, DIAG_STATUS_LOADING, text);
    }

    private void setDiagnosticStepState(DiagnosticStep step, int status, String text) {
        runOnUiThread(() -> {
            TextView stateView = stateViewForStep(step);
            ImageView iconView = iconViewForStep(step);
            ProgressBar progressBar = progressViewForStep(step);
            if (stateView == null || iconView == null || progressBar == null) return;

            stateView.setText(text == null || text.trim().isEmpty() ? "-" : text.trim());

            if (status == DIAG_STATUS_LOADING) {
                progressBar.setVisibility(View.VISIBLE);
                iconView.setVisibility(View.GONE);
                stateView.setTextColor(getColor(R.color.vmx_text_secondary));
                return;
            }

            progressBar.setVisibility(View.GONE);
            iconView.setVisibility(View.VISIBLE);

            if (status == DIAG_STATUS_OK) {
                iconView.setImageResource(R.drawable.ic_fa_circle_check);
                iconView.setColorFilter(getColor(R.color.vmx_success));
                stateView.setTextColor(getColor(R.color.vmx_success));
                return;
            }
            if (status == DIAG_STATUS_ERROR) {
                iconView.setImageResource(R.drawable.ic_fa_triangle_exclamation);
                iconView.setColorFilter(getColor(R.color.vmx_danger));
                stateView.setTextColor(getColor(R.color.vmx_danger));
                return;
            }
            if (status == DIAG_STATUS_ALERT) {
                iconView.setImageResource(R.drawable.ic_fa_triangle_exclamation);
                iconView.setColorFilter(getColor(R.color.vmx_warning));
                stateView.setTextColor(getColor(R.color.vmx_warning));
                return;
            }

            iconView.setImageResource(R.drawable.ic_fa_circle_info);
            iconView.setColorFilter(getColor(R.color.vmx_text_secondary));
            stateView.setTextColor(getColor(R.color.vmx_text_secondary));
        });
    }

    private TextView stateViewForStep(DiagnosticStep step) {
        switch (step) {
            case WIFI:
                return tvDiagWifiState;
            case CENTRAL:
                return tvDiagCentralState;
            case FINANCE:
                return tvDiagFinanceState;
            case EQUIPMENT:
                return tvDiagEquipmentState;
            case INTERNET:
                return tvDiagInternetState;
            default:
                return null;
        }
    }

    private ImageView iconViewForStep(DiagnosticStep step) {
        switch (step) {
            case WIFI:
                return ivDiagWifi;
            case CENTRAL:
                return ivDiagCentral;
            case FINANCE:
                return ivDiagFinance;
            case EQUIPMENT:
                return ivDiagEquipment;
            case INTERNET:
                return ivDiagInternet;
            default:
                return null;
        }
    }

    private ProgressBar progressViewForStep(DiagnosticStep step) {
        switch (step) {
            case WIFI:
                return pbDiagWifi;
            case CENTRAL:
                return pbDiagCentral;
            case FINANCE:
                return pbDiagFinance;
            case EQUIPMENT:
                return pbDiagEquipment;
            case INTERNET:
                return pbDiagInternet;
            default:
                return null;
        }
    }

    private boolean isWifiConnected() {
        try {
            ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) return false;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                android.net.Network network = cm.getActiveNetwork();
                if (network == null) return false;
                NetworkCapabilities caps = cm.getNetworkCapabilities(network);
                return caps != null && caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);
            }
            android.net.NetworkInfo info = cm.getActiveNetworkInfo();
            return info != null && info.isConnected() && info.getType() == ConnectivityManager.TYPE_WIFI;
        } catch (Exception ignored) {
            return false;
        }
    }

    private boolean isInternetReachable() {
        HttpURLConnection connection = null;
        try {
            URL url = new URL("https://cp.cloudflare.com/generate_204");
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(3500);
            connection.setReadTimeout(3500);
            connection.connect();
            int code = connection.getResponseCode();
            return code >= 200 && code < 400;
        } catch (Exception ignored) {
            return false;
        } finally {
            if (connection != null) connection.disconnect();
        }
    }

    private void showLoadingOverlay(String message) {
        runOnUiThread(() -> {
            loadingRequests++;
            if (tvLoadingMessage != null && message != null && !message.trim().isEmpty()) {
                tvLoadingMessage.setText(message.trim());
            }
            if (loadingOverlay != null) {
                loadingOverlay.setVisibility(View.VISIBLE);
                loadingOverlay.animate().alpha(1f).setDuration(140).start();
            }
            if (bottomNavigation != null) {
                bottomNavigation.setEnabled(false);
            }
        });
    }

    private void hideLoadingOverlay() {
        runOnUiThread(() -> {
            if (loadingRequests > 0) {
                loadingRequests--;
            }
            if (loadingRequests > 0) return;

            if (loadingOverlay != null) {
                loadingOverlay.animate()
                        .alpha(0f)
                        .setDuration(120)
                        .withEndAction(() -> loadingOverlay.setVisibility(View.GONE))
                        .start();
            }
            if (bottomNavigation != null) {
                bottomNavigation.setEnabled(true);
            }
        });
    }

    private void fetchRemoteData(View anchor, boolean showSuccessToast) {
        String loadingMessage = (selectedContrato == null || selectedContrato.trim().isEmpty())
                ? "Atualizando informacoes..."
                : ("Carregando contrato " + selectedContrato.trim() + "...");
        showLoadingOverlay(loadingMessage);

        new Thread(() -> {
            try {
                ApiClient.ApiResponse consultaClienteResp = ApiClient.consultaCliente(authToken, true);
                if (!consultaClienteResp.isSuccessful()) {
                    consultaClienteResp = ApiClient.contratos(authToken);
                }

                if (consultaClienteResp.statusCode == 401) {
                    runOnUiThread(() -> {
                        hideLoadingOverlay();
                        AppPrefs.clearSession(this);
                        SessionMemory.clear();
                        showToast("Sessao expirada. Entre novamente.");
                        goToLogin();
                    });
                    return;
                }

                List<ContractOption> contratoOptions = extractContractOptions(consultaClienteResp.json);
                if (contratoOptions.isEmpty()) {
                    runOnUiThread(() -> {
                        hideLoadingOverlay();
                        showToast("Nenhum contrato encontrado para este login.");
                    });
                    return;
                }

                if (shouldAskContratoSelection(contratoOptions)) {
                    pendingFetchAnchor = anchor;
                    pendingFetchShowSuccessToast = showSuccessToast;
                    String optionsJson = toContractOptionsJson(contratoOptions);
                    runOnUiThread(() -> {
                        hideLoadingOverlay();
                        contratoChooserMandatory = true;
                        launchContractChooser(optionsJson);
                    });
                    return;
                }

                String contrato = chooseContrato(contratoOptions);
                if (contrato.isEmpty()) {
                    runOnUiThread(() -> {
                        hideLoadingOverlay();
                        showToast("Nenhum contrato encontrado para este login.");
                    });
                    return;
                }

                selectedContrato = contrato;
                clearWifiChangeState();
                routerWifiSsid24 = "";
                routerWifiSsid5 = "";
                routerWifiPassword24 = "";
                routerWifiPassword5 = "";
                routerWifiModeCurrent = "single";
                routerConnectedDevices.clear();
                routerConnectedDevicesUpdatedAt = "";
                routerConnectedDevicesLoadedContrato = "";
                routerDevicesLoadInProgress = false;
                wifiProfileLoadedContrato = "";
                resetInternetDiagnosticState();
                hasChosenContratoThisSession = true;
                AppPrefs.setSelectedContrato(this, contrato);
                PushRegistrationHelper.registerIfPossible(this, authToken, contrato);

                boolean limitedContractAccess = false;

                ApiClient.ApiResponse titulosResp = ApiClient.historicoFaturas(authToken, contrato);
                if (titulosResp.statusCode == 401) {
                    limitedContractAccess = true;
                    titulosResp = ApiClient.titulos(authToken, contrato);
                }
                if (!titulosResp.isSuccessful()) {
                    titulosResp = ApiClient.titulos(authToken, contrato);
                    if (titulosResp.statusCode == 401) {
                        limitedContractAccess = true;
                    }
                }
                if (!titulosResp.isSuccessful()) {
                    titulosResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                ApiClient.ApiResponse chamadosResp = ApiClient.chamados(authToken, contrato);
                if (chamadosResp.statusCode == 401) {
                    limitedContractAccess = true;
                    chamadosResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!chamadosResp.isSuccessful()) {
                    chamadosResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                Calendar now = Calendar.getInstance();
                ApiClient.ApiResponse extratoResp = ApiClient.extratoUso(
                        authToken,
                        contrato,
                        now.get(Calendar.YEAR),
                        now.get(Calendar.MONTH) + 1
                );
                if (extratoResp.statusCode == 401) {
                    limitedContractAccess = true;
                    extratoResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!extratoResp.isSuccessful()) {
                    extratoResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                ApiClient.ApiResponse verificaAcessoResp = ApiClient.verificaAcesso(authToken, contrato);
                if (verificaAcessoResp.statusCode == 401) {
                    limitedContractAccess = true;
                    verificaAcessoResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!verificaAcessoResp.isSuccessful()) {
                    verificaAcessoResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                ApiClient.ApiResponse faqsResp = ApiClient.faqs(authToken);
                if (faqsResp.statusCode == 401) {
                    limitedContractAccess = true;
                    faqsResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!faqsResp.isSuccessful()) {
                    faqsResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                ApiClient.ApiResponse noticesResp = ApiClient.notices(authToken);
                if (noticesResp.statusCode == 401) {
                    limitedContractAccess = true;
                    noticesResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!noticesResp.isSuccessful()) {
                    noticesResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                ApiClient.ApiResponse chatResp = ApiClient.chatMessages(authToken, contrato, 0L, 120);
                if (chatResp.statusCode == 401) {
                    limitedContractAccess = true;
                    chatResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }
                if (!chatResp.isSuccessful()) {
                    chatResp = new ApiClient.ApiResponse(200, new JSONObject(), "");
                }

                updateInvoicesFromJson(titulosResp.json);
                updateTicketsFromJson(chamadosResp.json);
                updateFaqsFromJson(faqsResp.json);
                updateHomeNoticesFromJson(noticesResp.json);
                updateSupportChatFromJson(chatResp.json, true);
                updateNetworkFromJson(consultaClienteResp.json, extratoResp.json, verificaAcessoResp.json);
                updateHomeUsageFromJson(
                        extratoResp.json,
                        now.get(Calendar.YEAR),
                        now.get(Calendar.MONTH) + 1
                );
                updateClientProfileFromJson(consultaClienteResp.json);
                final boolean limitedContractAccessSnapshot = limitedContractAccess;

                runOnUiThread(() -> {
                    hasLoadedData = true;
                    renderAll();
                    startSupportChatPollingIfNeeded();
                    updateFinanceBadgeState();
                    refreshWifiChangeStatusForSelectedContract(true);
                    if (currentTabId == R.id.menu_internet && internetSection == InternetSection.WIFI) {
                        ensureWifiProfileLoaded(false);
                    }
                    hideLoadingOverlay();
                    if (limitedContractAccessSnapshot) {
                        showToast("Contrato selecionado com dados parciais.");
                    }
                    if (showSuccessToast && anchor != null) {
                        Snackbar.make(anchor, "Dados atualizados com sucesso.", Snackbar.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    hideLoadingOverlay();
                    if (anchor != null) {
                        Snackbar.make(anchor, "Erro ao atualizar os dados do app.", Snackbar.LENGTH_LONG).show();
                    } else {
                        showToast("Erro ao atualizar os dados do app.");
                    }
                });
            }
        }).start();
    }

    private void handleSessionExpiredFromWorker() {
        runOnUiThread(() -> {
            hideLoadingOverlay();
            WifiChangeStatusWorker.cancelAll(this);
            AppPrefs.clearSession(this);
            SessionMemory.clear();
            showToast("Sessao expirada. Entre novamente.");
            goToLogin();
        });
    }

    private void openContractChooserFromHome(View anchor) {
        if (contratoSelectionInProgress) return;
        final View safeAnchor = anchor != null ? anchor : findViewById(android.R.id.content);
        showLoadingOverlay("Carregando contratos...");

        new Thread(() -> {
            try {
                ApiClient.ApiResponse consultaClienteResp = ApiClient.consultaCliente(authToken, true);
                if (!consultaClienteResp.isSuccessful()) {
                    consultaClienteResp = ApiClient.contratos(authToken);
                }

                if (consultaClienteResp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                List<ContractOption> contratoOptions = extractContractOptions(consultaClienteResp.json);
                if (contratoOptions.size() <= 1) {
                    runOnUiThread(() -> {
                        hideLoadingOverlay();
                        showToast("Este login possui apenas 1 contrato.");
                    });
                    return;
                }

                String optionsJson = toContractOptionsJson(contratoOptions);
                runOnUiThread(() -> {
                    hideLoadingOverlay();
                    pendingFetchAnchor = safeAnchor;
                    pendingFetchShowSuccessToast = true;
                    contratoChooserMandatory = false;
                    launchContractChooser(optionsJson);
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    hideLoadingOverlay();
                    Snackbar.make(safeAnchor, "Erro ao carregar contratos.", Snackbar.LENGTH_LONG).show();
                });
            }
        }).start();
    }

    private String chooseContrato(List<ContractOption> contratos) {
        String saved = AppPrefs.getSelectedContrato(this);
        if (!saved.isEmpty()) {
            for (ContractOption option : contratos) {
                if (option == null) continue;
                if (saved.equals(option.contratoId)) return saved;
            }
        }
        if (contratos.isEmpty() || contratos.get(0) == null) return "";
        return contratos.get(0).contratoId;
    }

    private boolean shouldAskContratoSelection(List<ContractOption> contratos) {
        return contratos != null
                && contratos.size() > 1
                && !hasChosenContratoThisSession;
    }

    private void launchContractChooser(String optionsJson) {
        if (isFinishing() || isDestroyed()) return;
        if (contratoSelectionInProgress) return;

        contratoSelectionInProgress = true;
        Intent intent = new Intent(this, ContractChooserActivity.class);
        intent.putExtra(ContractChooserActivity.EXTRA_OPTIONS_JSON, optionsJson);
        intent.putExtra(ContractChooserActivity.EXTRA_PRESELECTED_CONTRATO, AppPrefs.getSelectedContrato(this));
        contratoChooserLauncher.launch(intent);
        overridePendingTransition(R.anim.screen_enter, R.anim.screen_exit);
    }

    private List<ContractOption> extractContractOptions(JSONObject root) {
        Map<String, ContractOption> map = new LinkedHashMap<>();
        JSONArray candidates = extractArray(root, "contratos", "items", "data", "results", "lista");
        if (candidates == null) {
            ContractOption single = buildContractOption(root);
            if (single != null) {
                map.put(single.contratoId, single);
            }
            return new ArrayList<>(map.values());
        }

        for (int i = 0; i < candidates.length(); i++) {
            JSONObject obj = candidates.optJSONObject(i);
            if (obj == null) continue;
            ContractOption option = buildContractOption(obj);
            if (option == null) continue;
            map.put(option.contratoId, option);
        }

        return new ArrayList<>(map.values());
    }

    private ContractOption buildContractOption(JSONObject source) {
        String contrato = extractContratoValue(source);
        if (contrato.isEmpty()) return null;

        ContractOption option = new ContractOption();
        option.contratoId = contrato;
        option.endereco = buildContractAddress(source);
        if (option.endereco.isEmpty()) option.endereco = "Endereco nao informado";
        return option;
    }

    private String buildContractAddress(JSONObject source) {
        if (source == null) return "";

        JSONObject nested = source.optJSONObject("endereco_instalacao");
        String logradouro = firstNonBlank(
                nested,
                "logradouro"
        );
        if (logradouro.isEmpty()) {
            logradouro = firstNonBlank(source, "endereco_logradouro", "logradouro", "rua", "endereco");
        }

        String numero = firstNonBlank(nested, "numero");
        if (numero.isEmpty()) numero = firstNonBlank(source, "endereco_numero", "numero");

        String bairro = firstNonBlank(nested, "bairro");
        if (bairro.isEmpty()) bairro = firstNonBlank(source, "endereco_bairro", "bairro");

        String cidade = firstNonBlank(nested, "cidade");
        if (cidade.isEmpty()) cidade = firstNonBlank(source, "endereco_cidade", "cidade", "municipio");

        String uf = firstNonBlank(nested, "uf");
        if (uf.isEmpty()) uf = firstNonBlank(source, "endereco_uf", "uf", "estado");

        String complemento = firstNonBlank(nested, "complemento");
        if (complemento.isEmpty()) complemento = firstNonBlank(source, "endereco_complemento", "complemento");

        List<String> parts = new ArrayList<>();
        if (!logradouro.isEmpty()) {
            if (!numero.isEmpty()) {
                parts.add(logradouro + ", " + numero);
            } else {
                parts.add(logradouro);
            }
        }
        if (!bairro.isEmpty()) parts.add(bairro);
        if (!cidade.isEmpty() && !uf.isEmpty()) {
            parts.add(cidade + "/" + uf);
        } else if (!cidade.isEmpty()) {
            parts.add(cidade);
        } else if (!uf.isEmpty()) {
            parts.add(uf);
        }
        if (!complemento.isEmpty()) parts.add(complemento);

        if (parts.isEmpty()) return "";
        return TextUtils.join(" - ", parts);
    }

    private String toContractOptionsJson(List<ContractOption> options) {
        JSONArray arr = new JSONArray();
        if (options != null) {
            for (ContractOption option : options) {
                if (option == null || option.contratoId == null || option.contratoId.trim().isEmpty()) continue;
                JSONObject obj = new JSONObject();
                try {
                    obj.put("contratoId", option.contratoId);
                    obj.put("endereco", option.endereco == null ? "" : option.endereco);
                    arr.put(obj);
                } catch (Exception ignored) {
                }
            }
        }
        return arr.toString();
    }

    private String extractContratoValue(JSONObject obj) {
        String[] keys = {"contratoId", "contrato_id", "contrato", "id", "codigo", "numero"};
        for (String key : keys) {
            String value = obj.optString(key, "").trim();
            if (!value.isEmpty() && !"null".equalsIgnoreCase(value)) return value;
        }
        return "";
    }

    private void updateInvoicesFromJson(JSONObject root) {
        List<InvoiceItem> parsed = new ArrayList<>();
        JSONArray array = extractArray(root, "invoices", "titulos", "links", "items", "data", "results", "faturas");
        if (array == null) {
            array = new JSONArray();
        }

        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.optJSONObject(i);
            if (item == null) continue;

            InvoiceItem inv = new InvoiceItem();
            inv.faturaId = firstNonBlank(item, "fatura_id", "fatura", "numero_documento", "id", "titulo_id");
            inv.invoiceId = firstNonBlank(item, "fatura_id", "fatura", "id", "numero_documento", "titulo_id");
            inv.month = firstNonBlank(item, "competencia", "referencia", "mes", "month", "titulo", "fatura", "fatura_id");
            if (inv.month.isEmpty()) inv.month = "Fatura";

            inv.dueDate = firstNonBlank(item, "vencimento_original", "vencimento", "due_date", "data_vencimento");
            if (inv.dueDate.isEmpty()) inv.dueDate = "--/--/----";

            String statusRaw = firstNonBlank(
                    item,
                    "status",
                    "situacao",
                    "estado",
                    "status_human",
                    "status_pagamento",
                    "situacao_pagamento"
            );
            String paidHint = firstNonBlank(
                    item,
                    "paid_at",
                    "data_pagamento",
                    "dt_pagamento",
                    "pago",
                    "is_paid",
                    "quitado",
                    "baixado"
            );
            inv.status = normalizeInvoiceStatus(statusRaw, inv.dueDate, paidHint);
            inv.amount = parseMoney(firstNonBlank(item, "valor", "amount", "valor_total"));
            inv.pixCode = firstNonBlank(item, "pix", "pixcopiaecola", "pix_copiaecola", "pixCopiaECola");
            inv.barCode = firstNonBlank(item, "linhadigitavel", "linha_digitavel", "codigo_barras", "codigoBarras");
            inv.boletoUrl = firstNonBlank(item, "link", "boleto", "url", "url_boleto");
            if (inv.faturaId.isEmpty()) inv.faturaId = inv.invoiceId;

            parsed.add(inv);
        }

        synchronized (invoices) {
            invoices.clear();
            invoices.addAll(parsed);
        }

        applyPromisePaymentResetFlagFromBackend(root);

        InvoiceItem current = null;
        for (InvoiceItem i : parsed) {
            if (!"Paga".equalsIgnoreCase(i.status)) {
                current = i;
                break;
            }
        }
        if (current == null && !parsed.isEmpty()) current = parsed.get(0);

        currentPixCode = current != null ? current.pixCode : "";
        currentBoletoUrl = current != null ? current.boletoUrl : "";
    }

    private void applyPromisePaymentResetFlagFromBackend(JSONObject root) {
        Boolean resetAllowed = readPromisePaymentResetFlag(root);
        if (resetAllowed == null || !resetAllowed) return;

        String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty()) return;
        AppPrefs.setPromessaPagamentoUsed(this, contrato, false);
    }

    private Boolean readPromisePaymentResetFlag(JSONObject root) {
        if (root == null) return null;

        String[] keys = {
                "promessa_pagamento_reutilizacao_liberada",
                "promessaPagamentoReutilizacaoLiberada"
        };

        for (String key : keys) {
            if (!root.has(key)) continue;
            Boolean parsed = parseBooleanFromJsonValue(root.opt(key));
            if (parsed != null) return parsed;
        }

        JSONObject data = root.optJSONObject("data");
        if (data == null) return null;

        for (String key : keys) {
            if (!data.has(key)) continue;
            Boolean parsed = parseBooleanFromJsonValue(data.opt(key));
            if (parsed != null) return parsed;
        }

        return null;
    }

    private Boolean parseBooleanFromJsonValue(Object value) {
        if (value == null) return null;
        if (value instanceof Boolean) return (Boolean) value;
        if (value instanceof Number) return ((Number) value).doubleValue() != 0d;
        return parseBooleanFromStatus(String.valueOf(value));
    }

    private void updateTicketsFromJson(JSONObject root) {
        List<TicketItem> parsed = new ArrayList<>();
        JSONArray array = extractArray(root, "chamados", "items", "data", "results", "tickets", "lista");
        if (array == null) {
            array = new JSONArray();
        }

        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.optJSONObject(i);
            if (item == null) continue;

            TicketItem ticket = new TicketItem();
            ticket.protocol = firstNonBlank(item, "protocolo", "protocol", "id", "numero");
            ticket.category = firstNonBlank(item, "categoria", "setor", "tipo", "category");
            ticket.date = firstNonBlank(item, "data", "data_abertura", "created_at", "date");
            ticket.subject = firstNonBlank(item, "assunto", "titulo", "descricao", "subject");
            ticket.status = firstNonBlank(item, "status", "situacao", "state");

            if (ticket.subject.isEmpty()) ticket.subject = "Chamado";
            if (ticket.protocol.isEmpty()) ticket.protocol = "-";
            if (ticket.category.isEmpty()) ticket.category = "Suporte";
            if (ticket.date.isEmpty()) ticket.date = "";
            if (ticket.status.isEmpty()) ticket.status = "Aberto";

            parsed.add(ticket);
        }

        synchronized (tickets) {
            tickets.clear();
            tickets.addAll(parsed);
        }
    }

    private void updateFaqsFromJson(JSONObject root) {
        List<FaqItem> parsed = new ArrayList<>();
        JSONArray array = extractArray(root, "faqs", "items", "data", "results", "lista");
        if (array == null) {
            array = new JSONArray();
        }

        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.optJSONObject(i);
            if (item == null) continue;

            String pergunta = firstNonBlank(item, "pergunta", "question", "titulo");
            String resposta = firstNonBlank(item, "resposta", "answer", "descricao");
            if (pergunta.isEmpty() || resposta.isEmpty()) continue;

            FaqItem faq = new FaqItem();
            faq.pergunta = pergunta;
            faq.resposta = resposta;
            faq.categoria = firstNonBlank(item, "categoria", "category");
            parsed.add(faq);
        }

        synchronized (faqs) {
            faqs.clear();
            faqs.addAll(parsed);
        }
    }

    private void updateHomeNoticesFromJson(JSONObject root) {
        List<HomeNoticeItem> parsed = new ArrayList<>();
        JSONArray array = extractArray(root, "notices", "avisos", "eventos", "itens", "items", "data", "results", "lista");
        if (array == null) {
            array = new JSONArray();
        }

        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.optJSONObject(i);
            if (item == null) continue;

            String titulo = firstNonBlank(item, "titulo", "title", "nome", "pergunta");
            String descricao = firstNonBlank(item, "descricao", "description", "texto", "resposta");
            if (titulo.isEmpty() && descricao.isEmpty()) continue;

            HomeNoticeItem notice = new HomeNoticeItem();
            notice.tipo = firstNonBlank(item, "tipo", "type", "kind");
            notice.titulo = titulo;
            notice.descricao = descricao;
            parsed.add(notice);
            if (parsed.size() >= 2) break;
        }

        synchronized (homeNotices) {
            homeNotices.clear();
            homeNotices.addAll(parsed);
        }
    }

    private void updateSupportChatFromJson(JSONObject root, boolean replace) {
        try {
            String incomingProtocol = firstNonBlank(root, "protocolo", "protocol", "attendance_protocol").trim();
            boolean protocolChanged = false;
            if (!incomingProtocol.isEmpty() && !incomingProtocol.equals(supportChatProtocol)) {
                supportChatProtocol = incomingProtocol;
                protocolChanged = true;
            }

            String sessionActiveRaw = firstNonBlank(root, "session_active", "chat_active", "atendimento_ativo");
            Boolean sessionActiveFlag = parseBooleanFromStatus(sessionActiveRaw);
            boolean newSessionActive = sessionActiveFlag == null || sessionActiveFlag;

            JSONArray array = extractArray(root, "messages", "items", "data", "results", "lista");
            if (array == null) {
                array = new JSONArray();
                JSONObject single = root == null ? null : root.optJSONObject("message");
                if (single != null) array.put(single);
                JSONObject autoReply = root == null ? null : root.optJSONObject("auto_reply");
                if (autoReply != null) array.put(autoReply);
            }

            if (protocolChanged) {
                synchronized (supportChatMessages) {
                    supportChatMessages.clear();
                }
                supportChatLastMessageId = 0L;
            }

            List<SupportChatMessageItem> parsed = new ArrayList<>();
            long maxSeenId = supportChatLastMessageId;
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item == null) continue;

                String body = firstNonBlank(item, "body", "message", "text", "mensagem");
                String mediaUrl = firstNonBlank(item, "media_url", "mediaUrl", "file_url", "url");
                if (body.isEmpty() && mediaUrl.isEmpty()) continue;

                SupportChatMessageItem chatItem = new SupportChatMessageItem();
                chatItem.id = parseLongSafe(firstNonBlank(item, "id", "message_id", "msg_id"));
                chatItem.from = firstNonBlank(item, "from", "author", "sender");
                if (chatItem.from.isEmpty()) {
                    String fromMe = firstNonBlank(item, "from_me", "fromMe");
                    chatItem.from = "true".equalsIgnoreCase(fromMe) ? "me" : "client";
                }
                chatItem.body = body;
                chatItem.mediaUrl = mediaUrl;
                chatItem.mediaName = firstNonBlank(item, "media_name", "mediaName", "file_name", "filename");
                chatItem.mediaType = firstNonBlank(item, "media_type", "mediaType", "mime_type", "mimetype");
                chatItem.mediaSize = parseLongSafe(firstNonBlank(item, "media_size", "mediaSize", "file_size", "size"));
                chatItem.timestamp = parseLongSafe(firstNonBlank(item, "timestamp", "ts", "created_at_ms"));
                if (chatItem.timestamp <= 0) {
                    chatItem.timestamp = System.currentTimeMillis();
                }

                if (chatItem.id > maxSeenId) {
                    maxSeenId = chatItem.id;
                }
                parsed.add(chatItem);
            }

            synchronized (supportChatMessages) {
                if (replace || protocolChanged) {
                    supportChatMessages.clear();
                    supportChatMessages.addAll(parsed);
                } else {
                    for (SupportChatMessageItem item : parsed) {
                        upsertSupportChatMessage(item);
                    }
                }
            }

            if (maxSeenId > supportChatLastMessageId) {
                supportChatLastMessageId = maxSeenId;
            } else {
                long fromRoot = parseLongSafe(firstNonBlank(root, "last_message_id"));
                if (fromRoot > supportChatLastMessageId) {
                    supportChatLastMessageId = fromRoot;
                }
            }

            boolean wasActive = supportChatSessionActive;
            supportChatSessionActive = newSessionActive;

            if (!supportChatSessionActive) {
                synchronized (supportChatMessages) {
                    supportChatMessages.clear();
                }
                if (!supportChatClosedToastShown && wasActive && !replace) {
                    runOnUiThread(() -> showToast("Atendimento encerrado. Envie uma nova mensagem para iniciar outro chat."));
                    supportChatClosedToastShown = true;
                }
            } else {
                supportChatClosedToastShown = false;
            }
        } catch (Exception e) {
            Log.e(TAG, "updateSupportChatFromJson error", e);
        }
    }

    private void upsertSupportChatMessage(SupportChatMessageItem candidate) {
        if (candidate == null) return;
        for (int i = 0; i < supportChatMessages.size(); i++) {
            SupportChatMessageItem existing = supportChatMessages.get(i);
            if (candidate.id > 0 && existing.id == candidate.id) {
                supportChatMessages.set(i, candidate);
                return;
            }
            if (candidate.id <= 0
                    && existing.timestamp == candidate.timestamp
                    && safeEquals(existing.from, candidate.from)
                    && safeEquals(existing.body, candidate.body)
                    && safeEquals(existing.mediaUrl, candidate.mediaUrl)) {
                supportChatMessages.set(i, candidate);
                return;
            }
        }
        supportChatMessages.add(candidate);
    }

    private void updateNetworkFromJson(JSONObject contratosJson, JSONObject extratoJson, JSONObject verificaAcessoJson) {
        JSONObject root = contratosJson == null ? new JSONObject() : contratosJson;
        JSONObject source = extractPrimaryContrato(root);

        String contratoAddress = buildContractAddress(source);
        if (contratoAddress.isEmpty()) {
            contratoAddress = buildContractAddress(root);
        }
        if (contratoAddress.isEmpty()) {
            String fallbackAddress = firstNonBlank(
                    source,
                    "endereco",
                    "logradouro",
                    "rua",
                    "endereco_logradouro"
            );
            if (fallbackAddress.isEmpty()) {
                fallbackAddress = firstNonBlank(
                        root,
                        "endereco",
                        "logradouro",
                        "rua",
                        "endereco_logradouro"
                );
            }
            contratoAddress = fallbackAddress;
        }
        internetAddress = contratoAddress.isEmpty() ? "-" : contratoAddress;

        String planName = firstNonBlank(
                source,
                "planointernet",
                "servico_plano",
                "plano",
                "plano_nome",
                "nome_plano",
                "plano_descricao"
        );
        if (planName.isEmpty()) {
            planName = firstNonBlank(
                    root,
                    "planointernet",
                    "servico_plano",
                    "plano",
                    "plano_nome",
                    "nome_plano",
                    "plano_descricao"
            );
        }
        internetPlanName = planName.isEmpty() ? "Plano nao informado" : planName;

        int[] speedsFromPlan = extractSpeedsFromPlanLabel(internetPlanName);

        String speedText = firstNonBlank(
                source,
                "velocidade_download",
                "download",
                "plano_velocidade",
                "speed",
                "velocidade",
                "servico_plano",
                "planointernet"
        );
        if (speedText.isEmpty()) {
            speedText = firstNonBlank(
                    root,
                    "velocidade_download",
                    "download",
                    "plano_velocidade",
                    "speed",
                    "velocidade",
                    "servico_plano",
                    "planointernet"
            );
        }
        if (speedText.isEmpty()) {
            speedText = firstNonBlank(extratoJson, "velocidade_download", "download", "velocidade");
        }

        int parsedDown = parseIntOrDefault(speedText, 0);
        if (parsedDown <= 0) parsedDown = speedsFromPlan[0];
        if (parsedDown <= 0) parsedDown = speedMbps > 0 ? speedMbps : 600;
        speedMbps = parsedDown;

        String uploadText = firstNonBlank(
                source,
                "velocidade_upload",
                "upload",
                "up",
                "plano_upload"
        );
        if (uploadText.isEmpty()) {
            uploadText = firstNonBlank(root, "velocidade_upload", "upload", "up", "plano_upload");
        }
        if (uploadText.isEmpty()) {
            uploadText = firstNonBlank(extratoJson, "velocidade_upload", "upload", "up");
        }

        int parsedUp = parseIntOrDefault(uploadText, 0);
        if (parsedUp <= 0) parsedUp = speedsFromPlan[1];
        if (parsedUp <= 0) parsedUp = Math.max(100, Math.round(speedMbps * 0.5f));
        uploadMbps = parsedUp;

        String latencyText = firstNonBlank(extratoJson, "latencia", "latency", "ping", "latencia_media");
        int parsedLatency = parseIntOrDefault(latencyText, 0);
        if (parsedLatency > 0) {
            latencyMs = parsedLatency;
            latencyLastMeasuredAt = System.currentTimeMillis();
        }
        quality = qualityFromLatency(latencyMs);

        Boolean accessOnline = resolveAccessStatusFromVerificaAcesso(verificaAcessoJson);
        if (accessOnline != null) {
            equipmentOnline = accessOnline;
            pppoeStatusKnown = true;
        } else {
            Boolean pppoeOnline = resolvePppoeOnlineStatus(source, root);
            if (pppoeOnline != null) {
                equipmentOnline = pppoeOnline;
                pppoeStatusKnown = true;
            } else {
                pppoeStatusKnown = false;
            }
        }
        String wifiSsid24 = firstNonBlank(
                source,
                "servico_wifi_ssid",
                "wifi_ssid",
                "ssid",
                "ssid_24",
                "wifi_ssid_24"
        );
        if (wifiSsid24.isEmpty()) {
            wifiSsid24 = firstNonBlank(
                    root,
                    "servico_wifi_ssid",
                    "wifi_ssid",
                    "ssid",
                    "ssid_24",
                    "wifi_ssid_24"
            );
        }

        String wifiSsid5 = firstNonBlank(
                source,
                "servico_wifi_ssid_5",
                "wifi_ssid_5",
                "ssid_5"
        );
        if (wifiSsid5.isEmpty()) {
            wifiSsid5 = firstNonBlank(
                    root,
                    "servico_wifi_ssid_5",
                    "wifi_ssid_5",
                    "ssid_5"
            );
        }

        String wifiPass24 = firstNonBlank(
                source,
                "servico_wifi_password",
                "wifi_password",
                "senha_wifi",
                "wifi_password_24",
                "senha_wifi_24",
                "servico_wifi_password_24"
        );
        if (wifiPass24.isEmpty()) {
            wifiPass24 = firstNonBlank(
                    root,
                    "servico_wifi_password",
                    "wifi_password",
                    "senha_wifi",
                    "wifi_password_24",
                    "senha_wifi_24",
                    "servico_wifi_password_24"
            );
        }

        String wifiPass5 = firstNonBlank(
                source,
                "servico_wifi_password_5",
                "wifi_password_5",
                "senha_wifi_5",
                "servico_wifi_password5"
        );
        if (wifiPass5.isEmpty()) {
            wifiPass5 = firstNonBlank(
                    root,
                    "servico_wifi_password_5",
                    "wifi_password_5",
                    "senha_wifi_5",
                    "servico_wifi_password5"
            );
        }

        wifiPass24 = normalizeWifiSecret(wifiPass24);
        wifiPass5 = normalizeWifiSecret(wifiPass5);

        if (wifiSsid24.isEmpty()) {
            wifiSsid24 = extractCurrentSsidLabel();
        }
        if (wifiSsid5.isEmpty() && !wifiSsid24.isEmpty()) {
            wifiSsid5 = wifiSsid24 + "_5G";
        }

        routerWifiSsid24 = wifiSsid24;
        routerWifiSsid5 = wifiSsid5;
        routerWifiPassword24 = wifiPass24;
        routerWifiPassword5 = wifiPass5;
        routerWifiModeCurrent = detectCurrentWifiMode(wifiSsid24, wifiSsid5, wifiPass24, wifiPass5);
        internetWifiPasswordVisible = false;

        String channel24 = firstNonBlank(source, "servico_wifi_channel", "wifi_channel", "canal_wifi", "channel");
        if (channel24.isEmpty()) {
            channel24 = firstNonBlank(root, "servico_wifi_channel", "wifi_channel", "canal_wifi", "channel");
        }
        if (channel24.isEmpty()) channel24 = "Auto";

        String displaySsid = wifiSsid24;
        if (displaySsid.isEmpty()) displaySsid = wifiSsid5;
        if (displaySsid.isEmpty()) displaySsid = "N/D";
        if (!wifiSsid24.isEmpty() && !wifiSsid5.isEmpty() && !wifiSsid24.equalsIgnoreCase(wifiSsid5)) {
            displaySsid = wifiSsid24 + " / " + wifiSsid5;
        }

        wifiInfo = "SSID: " + displaySsid + " | Canal: " + channel24 + " | Modo: " + wifiModeLabel(routerWifiModeCurrent);
    }

    private Boolean resolveAccessStatusFromVerificaAcesso(JSONObject root) {
        if (root == null) return null;

        String message = normalizeStatusForMatch(firstNonBlank(root, "msg", "message", "detail"));
        if (message.contains("offline")) return false;
        if (message.contains("online")) return true;

        int status = parseIntOrDefault(firstNonBlank(root, "status"), -1);
        if (status == 1) return true;

        int accessStatus = parseIntOrDefault(firstNonBlank(root, "staus", "status_acesso", "access_status"), -1);
        if (accessStatus == 2) return false;
        if (accessStatus == 1) return true;

        return null;
    }

    private void updateClientProfileFromJson(JSONObject contratosJson) {
        JSONObject root = contratosJson == null ? new JSONObject() : contratosJson;
        JSONObject source = extractPrimaryContrato(root);

        String nome = firstNonBlank(
                source,
                "nome",
                "nome_cliente",
                "cliente",
                "razaoSocial",
                "razao_social",
                "titular"
        );
        if (nome.isEmpty()) {
            nome = firstNonBlank(
                    root,
                    "nome",
                    "nome_cliente",
                    "cliente",
                    "razaoSocial",
                    "razao_social",
                    "titular"
            );
        }

        String cpfCnpj = firstNonBlank(source, "cpfcnpj", "cpf_cnpj", "cpf", "cnpj", "documento", "cpfCnpj", "cpfCNPJ");
        if (cpfCnpj.isEmpty()) {
            cpfCnpj = firstNonBlank(root, "cpfcnpj", "cpf_cnpj", "cpf", "cnpj", "documento", "cpfCnpj", "cpfCNPJ");
        }
        if (cpfCnpj.isEmpty()) {
            cpfCnpj = AppPrefs.getCpfCnpj(this);
        }

        String email = firstNonBlank(source, "email", "email_principal", "emailPrincipal");
        if (email.isEmpty()) email = firstNonBlank(root, "email", "email_principal", "emailPrincipal");

        String telefone = firstNonBlank(source, "telefone", "celular", "fone", "whatsapp", "telefone1", "celular1");
        if (telefone.isEmpty()) telefone = firstNonBlank(root, "telefone", "celular", "fone", "whatsapp", "telefone1", "celular1");

        String endereco = firstNonBlank(source, "endereco", "logradouro", "rua", "endereco_rua", "enderecoRua");
        if (endereco.isEmpty()) endereco = firstNonBlank(root, "endereco", "logradouro", "rua", "endereco_rua", "enderecoRua");

        String numero = firstNonBlank(source, "numero", "numero_endereco", "endereco_numero", "enderecoNumero");
        String bairro = firstNonBlank(source, "bairro", "endereco_bairro", "enderecoBairro");
        String cidade = firstNonBlank(source, "cidade", "municipio", "endereco_cidade", "enderecoCidade");
        String uf = firstNonBlank(source, "uf", "estado", "endereco_uf", "enderecoUf");
        if (cidade.isEmpty()) cidade = firstNonBlank(root, "cidade", "municipio", "endereco_cidade", "enderecoCidade");
        if (uf.isEmpty()) uf = firstNonBlank(root, "uf", "estado", "endereco_uf", "enderecoUf");

        if (!numero.isEmpty()) endereco = joinAddress(endereco, "N " + numero);
        if (!bairro.isEmpty()) endereco = joinAddress(endereco, bairro);
        if (!cidade.isEmpty() || !uf.isEmpty()) {
            String cityUf = cidade;
            if (!uf.isEmpty()) {
                cityUf = cityUf.isEmpty() ? uf : (cityUf + "/" + uf);
            }
            endereco = joinAddress(endereco, cityUf);
        }

        String since = firstNonBlank(source, "data_cadastro", "cliente_desde", "cadastrado_em");
        if (since.isEmpty()) since = firstNonBlank(root, "data_cadastro", "cliente_desde", "cadastrado_em");

        String statusDisplay = firstNonBlank(source, "contratoStatusDisplay", "contrato_status_display", "status_contrato_display");
        if (statusDisplay.isEmpty()) statusDisplay = firstNonBlank(root, "contratoStatusDisplay", "contrato_status_display", "status_contrato_display");
        String statusCode = firstNonBlank(source, "contratoStatus", "contrato_status", "status_contrato");
        if (statusCode.isEmpty()) statusCode = firstNonBlank(root, "contratoStatus", "contrato_status", "status_contrato");
        String statusReason = firstNonBlank(source, "motivo_status", "motivoStatus", "motivo");
        if (statusReason.isEmpty()) statusReason = firstNonBlank(root, "motivo_status", "motivoStatus", "motivo");
        homeContractStatusDisplayRaw = statusDisplay;
        homeContractStatusCode = statusCode;
        homeContractStatusReason = statusReason;
        homeContractStatus = normalizeContractStatus(statusDisplay, statusCode, statusReason);

        String promessasMesRaw = firstNonBlank(
                source,
                "promessasPagamentoMes",
                "promessas_pagamento_mes",
                "promessaPagamentoMes"
        );
        if (promessasMesRaw.isEmpty()) {
            promessasMesRaw = firstNonBlank(
                    root,
                    "promessasPagamentoMes",
                    "promessas_pagamento_mes",
                    "promessaPagamentoMes"
            );
        }
        promessaPagamentoMesCount = Math.max(0, parseIntOrDefault(promessasMesRaw, 0));

        clientProfile.nome = nome.isEmpty() ? "Cliente" : nome;
        clientProfile.cpfCnpj = cpfCnpj;
        clientProfile.email = email;
        clientProfile.telefone = telefone;
        clientProfile.endereco = endereco;
        clientProfile.since = since;
    }

    private String normalizeContractStatus(String display, String code, String reason) {
        String displayText = normalizeStatusForMatch(display);
        if (displayText.contains("reduz")) return "Velocidade reduzida";
        if (displayText.contains("susp")) return "Suspenso";
        if (displayText.contains("cancel")) return "Cancelado";
        if (displayText.contains("inativ") || displayText.contains("bloque")) return "Inativo";
        if (displayText.contains("ativ")) return "Ativo";

        String reasonText = (reason == null ? "" : reason.trim()).toLowerCase(Locale.ROOT);
        if (reasonText.contains("cancel")) return "Cancelado";
        if (reasonText.contains("susp")) return "Suspenso";
        if (reasonText.contains("reduz")) return "Velocidade reduzida";
        if (reasonText.contains("inativ") || reasonText.contains("bloque")) return "Inativo";

        int statusCode = parseIntOrDefault(code, -1);
        if (statusCode == 1) return "Ativo";
        if (statusCode == 2) return "Inativo";
        if (statusCode == 3) return "Suspenso";
        if (statusCode == 4) return "Cancelado";

        String normalizedDisplay = titleCaseWords(display);
        if (!normalizedDisplay.isEmpty()) return normalizedDisplay;

        return "Indisponivel";
    }

    private String titleCaseWords(String raw) {
        String value = raw == null ? "" : raw.trim();
        if (value.isEmpty()) return "";

        String lower = value.toLowerCase(Locale.ROOT);
        String[] parts = lower.split("\\s+");
        StringBuilder out = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) continue;
            if (out.length() > 0) out.append(' ');
            out.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return out.toString();
    }

    private int contractStatusColor(String status) {
        String value = status == null ? "" : status.trim().toLowerCase(Locale.ROOT);
        if (value.contains("cancel") || value.contains("inativ")) return R.color.vmx_danger;
        if (value.contains("reduz")) return R.color.vmx_warning;
        if (value.contains("susp")) return R.color.vmx_warning;
        if (value.contains("ativ")) return R.color.vmx_success;
        return R.color.vmx_text_secondary;
    }

    private JSONObject extractPrimaryContrato(JSONObject root) {
        JSONArray contratos = extractArray(root, "contratos", "items", "data", "results", "lista");
        if (contratos == null || contratos.length() == 0) return root;

        String selected = selectedContrato == null ? "" : selectedContrato.trim();
        if (!selected.isEmpty()) {
            for (int i = 0; i < contratos.length(); i++) {
                JSONObject obj = contratos.optJSONObject(i);
                if (obj == null) continue;
                String candidate = extractContratoValue(obj);
                if (selected.equals(candidate)) return obj;
            }
        }

        JSONObject first = contratos.optJSONObject(0);
        return first == null ? root : first;
    }

    private int[] extractSpeedsFromPlanLabel(String planLabel) {
        int[] result = new int[]{0, 0};
        if (planLabel == null || planLabel.trim().isEmpty()) return result;

        Matcher matcher = Pattern.compile("(\\d{2,5})").matcher(planLabel);
        List<Integer> numbers = new ArrayList<>();
        while (matcher.find()) {
            try {
                numbers.add(Integer.parseInt(matcher.group(1)));
            } catch (Exception ignored) {
            }
        }

        if (!numbers.isEmpty()) {
            result[0] = numbers.get(0);
        }
        if (numbers.size() > 1) {
            result[1] = numbers.get(1);
        }
        return result;
    }

    private Boolean resolvePppoeOnlineStatus(JSONObject source, JSONObject root) {
        String statusRaw = firstNonBlank(
                source,
                "pppoe_status",
                "status_pppoe",
                "pppoeStatus",
                "statusPppoe",
                "servico_status",
                "status_conexao",
                "conexao_status",
                "online",
                "conectado"
        );
        if (statusRaw.isEmpty()) {
            statusRaw = firstNonBlank(
                    root,
                    "pppoe_status",
                    "status_pppoe",
                    "pppoeStatus",
                    "statusPppoe",
                    "servico_status",
                    "status_conexao",
                    "conexao_status",
                    "online",
                    "conectado"
            );
        }

        return parseBooleanFromStatus(statusRaw);
    }

    private Boolean parseBooleanFromStatus(String value) {
        if (value == null) return null;
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty() || "null".equals(normalized)) return null;

        if ("1".equals(normalized) || "true".equals(normalized) || "sim".equals(normalized) || "on".equals(normalized)) return true;
        if ("0".equals(normalized) || "false".equals(normalized) || "nao".equals(normalized) || "não".equals(normalized) || "off".equals(normalized)) return false;

        if (normalized.contains("offline")
                || normalized.contains("desconect")
                || normalized.contains("down")) {
            return false;
        }

        if (normalized.contains("online")
                || normalized.contains("conect")
                || normalized.contains("up")) {
            return true;
        }

        return null;
    }

    private String joinAddress(String base, String piece) {
        String trimmedBase = base == null ? "" : base.trim();
        String trimmedPiece = piece == null ? "" : piece.trim();
        if (trimmedPiece.isEmpty()) return trimmedBase;
        if (trimmedBase.isEmpty()) return trimmedPiece;
        return trimmedBase + ", " + trimmedPiece;
    }

    private void setupQuickAction(int viewId, String message) {
        findViewById(viewId).setOnClickListener(v -> showToast(message));
    }

    private void setupQuickAction(int viewId, String message, Runnable action) {
        findViewById(viewId).setOnClickListener(v -> {
            action.run();
            if (!message.isEmpty()) showToast(message);
        });
    }

    private void navigateToTab(int itemId) {
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(itemId);
        } else {
            renderTab(itemId);
        }
    }

    private void openQuickSecondVia() {
        navigateToTab(R.id.menu_financeiro);
        openHomePaymentDialog(findViewById(android.R.id.content));
    }

    private void openQuickCopyPix() {
        if (!TextUtils.isEmpty(currentPixCode)) {
            copyPixCode();
            return;
        }
        navigateToTab(R.id.menu_financeiro);
        openHomePaymentDialog(findViewById(android.R.id.content));
    }

    private void openQuickWifiPassword() {
        navigateToTab(R.id.menu_internet);
        setInternetSection(InternetSection.WIFI);
        ensureWifiProfileLoaded(false);
        showWifiPasswordChangeDialog();
    }

    private void openQuickRestartEquipment() {
        navigateToTab(R.id.menu_internet);
        restartEquipment();
    }

    private void openQuickDevices() {
        navigateToTab(R.id.menu_internet);
        setInternetSection(InternetSection.WIFI);
        ensureWifiProfileLoaded(false);
        loadRouterConnectedDevices(true);
    }

    private void openQuickTechVisit() {
        openSupportWhatsapp("agendar uma visita tecnica");
    }

    private void openQuickUpgrade() {
        openSupportWhatsapp("solicitar upgrade de plano");
    }

    private void openQuickPaymentInfo() {
        navigateToTab(R.id.menu_financeiro);
        setFinanceFilter(FinanceFilter.OPEN);
        fetchRemoteData(findViewById(android.R.id.content), true);
    }

    private void renderAll() {
        renderHome();
        renderFinance();
        renderNetwork();
        renderSupport();
        renderProfile();
    }

    private void renderHome() {
        String displayName = clientProfile.nome == null || clientProfile.nome.trim().isEmpty() ? "Cliente" : clientProfile.nome.trim();
        tvHomeGreetingPrefix.setText(greetingByHour());
        tvHomeGreetingName.setText(firstName(displayName));
        tvHomeContract.setText(selectedContrato.isEmpty() ? "Contrato: -" : ("Contrato: " + selectedContrato));
        tvHomeAvatar.setText(initialLetter(displayName));

        String contractStatus = homeContractStatus == null || homeContractStatus.trim().isEmpty()
                ? "Indisponivel"
                : homeContractStatus.trim();
        tvHomeServiceStatus.setText("Contrato: " + contractStatus);
        tvHomeServiceStatus.setBackgroundResource(R.drawable.bg_surface_chip);
        tvHomeServiceStatus.setTextColor(getColor(contractStatusColor(contractStatus)));

        InvoiceItem current = currentInvoice();
        String status = current != null ? current.status : "Sem faturas";
        tvHomeInvoiceStatus.setText(status);
        boolean healthyInvoice = "Paga".equalsIgnoreCase(status) || "Em dia".equalsIgnoreCase(status);
        tvHomeInvoiceStatus.setTextColor(getColor(healthyInvoice ? R.color.vmx_success : R.color.vmx_warning));

        double value = current != null ? current.amount : 0.0;
        tvHomeInvoiceAmount.setText(formatCurrency(value));
        tvHomeInvoiceDue.setText("Vencimento: " + (current != null ? formatDisplayDate(current.dueDate) : "--/--/----"));
        btnHomePay.setText("Pagar agora");

        int downDisplay = speedMbps > 0 ? speedMbps : 600;
        int upDisplay = uploadMbps > 0 ? uploadMbps : Math.max(100, downDisplay / 2);
        int devicesDisplay = !routerConnectedDevices.isEmpty()
                ? routerConnectedDevices.size()
                : internetDevicesEstimate;

        tvHomeSpeed.setText(String.valueOf(downDisplay));
        tvHomeUpload.setText(String.valueOf(upDisplay));
        tvHomeDevices.setText(devicesDisplay >= 0 ? String.valueOf(devicesDisplay) : "--");
        renderHomeUsageCard();

        HomeNoticeItem firstNotice = null;
        HomeNoticeItem secondNotice = null;
        synchronized (homeNotices) {
            if (!homeNotices.isEmpty()) firstNotice = homeNotices.get(0);
            if (homeNotices.size() > 1) secondNotice = homeNotices.get(1);
        }
        applyHomeNoticeCard(tvHomeEventPrimary, firstNotice, true);
        applyHomeNoticeCard(tvHomeEventSecondary, secondNotice, false);
    }

    private void renderHomeUsageCard() {
        if (cardHomeUsage == null) return;
        cardHomeUsage.setVisibility(View.VISIBLE);

        String periodLabel = homeUsagePeriod == null ? "" : homeUsagePeriod.trim();
        if (periodLabel.isEmpty()) {
            Calendar now = Calendar.getInstance();
            periodLabel = buildMonthYearLabel(now.get(Calendar.YEAR), now.get(Calendar.MONTH) + 1);
        }
        tvHomeUsagePeriod.setText(periodLabel);

        int percent = homeUsagePercent;
        if (percent < 0 && homeUsageQuotaGb > 0.0 && homeUsageTotalGb > 0.0) {
            percent = (int) Math.round((homeUsageTotalGb / homeUsageQuotaGb) * 100.0);
        }
        if (percent < 0) {
            percent = 0;
        }
        percent = Math.max(0, Math.min(100, percent));

        boolean hasUsageData = homeUsageAvailable
                || homeUsageTotalGb > 0.0
                || homeUsageDownloadGb > 0.0
                || homeUsageUploadGb > 0.0
                || homeUsageQuotaGb > 0.0
                || homeUsagePercent >= 0;

        if (!hasUsageData) {
            tvHomeUsageTotal.setText("-- GB");
            tvHomeUsagePercent.setText("Sem leitura de consumo para este periodo.");
            pbHomeUsagePercent.setProgress(0);
            tvHomeUsageQuota.setText("Franquia: nao informada");
            tvHomeUsageDownload.setText("Download: --");
            tvHomeUsageUpload.setText("Upload: --");
            tvHomeUsageUpdated.setText("Atualizacao: aguardando consulta");
            return;
        }

        tvHomeUsageTotal.setText(formatTrafficGb(homeUsageTotalGb));
        if (homeUsageQuotaGb > 0.0) {
            tvHomeUsagePercent.setText(percent + "% da franquia utilizada");
        } else {
            tvHomeUsagePercent.setText("Consumo acumulado no periodo");
        }
        pbHomeUsagePercent.setProgress(percent);
        tvHomeUsageQuota.setText(homeUsageQuotaGb > 0.0
                ? ("Franquia: " + formatTrafficGb(homeUsageQuotaGb))
                : "Franquia: nao informada");
        tvHomeUsageDownload.setText("Download: " + formatTrafficGb(homeUsageDownloadGb));
        tvHomeUsageUpload.setText("Upload: " + formatTrafficGb(homeUsageUploadGb));

        String updatedLabel = homeUsageUpdatedAt == null ? "" : homeUsageUpdatedAt.trim();
        if (updatedLabel.isEmpty()) {
            tvHomeUsageUpdated.setText("Atualizacao: horario nao informado");
        } else {
            tvHomeUsageUpdated.setText("Atualizacao: " + updatedLabel);
        }
    }

    private void updateHomeUsageFromJson(JSONObject root, int fallbackYear, int fallbackMonth) {
        JSONObject source = root == null ? new JSONObject() : root;
        JSONObject data = source.optJSONObject("data");
        JSONObject base = data != null ? data : source;

        JSONObject nested = firstObject(
                base,
                "extratouso",
                "extrato_uso",
                "extratoUso",
                "uso",
                "consumo",
                "resumo"
        );
        if (nested == null) {
            nested = base;
        }

        double totalGb = parseTrafficToGb(firstNonBlank(
                nested,
                "consumo_total",
                "consumo_total_gb",
                "consumo_mes",
                "consumo_mensal",
                "total",
                "total_uso",
                "uso_total",
                "consumo",
                "utilizado",
                "usado",
                "total_gb"
        ));
        if (totalGb <= 0.0) {
            totalGb = parseTrafficToGb(firstNonBlank(base, "consumo_total", "total", "consumo"));
        }

        double downloadGb = parseTrafficToGb(firstNonBlank(
                nested,
                "download",
                "download_total",
                "consumo_download",
                "download_gb",
                "down",
                "rx"
        ));
        if (downloadGb <= 0.0) {
            downloadGb = parseTrafficToGb(firstNonBlank(base, "download", "consumo_download", "download_gb"));
        }

        double uploadGb = parseTrafficToGb(firstNonBlank(
                nested,
                "upload",
                "upload_total",
                "consumo_upload",
                "upload_gb",
                "up",
                "tx"
        ));
        if (uploadGb <= 0.0) {
            uploadGb = parseTrafficToGb(firstNonBlank(base, "upload", "consumo_upload", "upload_gb"));
        }

        double quotaGb = parseTrafficToGb(firstNonBlank(
                nested,
                "franquia",
                "franquia_total",
                "franquia_gb",
                "limite",
                "limite_gb",
                "plano_franquia",
                "quota"
        ));
        if (quotaGb <= 0.0) {
            quotaGb = parseTrafficToGb(firstNonBlank(base, "franquia", "franquia_total", "limite"));
        }

        int percent = parseIntOrDefault(firstNonBlank(
                nested,
                "percentual",
                "percentual_uso",
                "porcentagem",
                "percent",
                "usage_percent"
        ), -1);
        if (percent < 0) {
            percent = parseIntOrDefault(firstNonBlank(base, "percentual", "percent"), -1);
        }

        String updatedAt = firstNonBlank(
                nested,
                "atualizado_em",
                "updated_at",
                "data_consulta",
                "consulta_em",
                "gerado_em",
                "geradoem"
        );
        if (updatedAt.isEmpty()) {
            updatedAt = firstNonBlank(base, "atualizado_em", "updated_at", "data_consulta");
        }
        updatedAt = formatDisplayDate(updatedAt);

        JSONArray rows = extractArray(
                nested,
                "itens",
                "items",
                "lista",
                "dados",
                "consumos",
                "usos",
                "extrato"
        );
        if (rows == null || rows.length() == 0) {
            rows = extractArray(base, "itens", "items", "lista", "dados", "consumos", "usos", "extrato");
        }
        if (rows != null && rows.length() > 0) {
            double sumTotal = 0.0;
            double sumDownload = 0.0;
            double sumUpload = 0.0;
            for (int i = 0; i < rows.length(); i++) {
                JSONObject item = rows.optJSONObject(i);
                if (item == null) continue;

                double itemTotal = parseTrafficToGb(firstNonBlank(
                        item,
                        "consumo_total",
                        "total",
                        "consumo",
                        "uso",
                        "utilizado",
                        "usado",
                        "gb"
                ));
                double itemDownload = parseTrafficToGb(firstNonBlank(
                        item,
                        "download",
                        "consumo_download",
                        "download_gb",
                        "down",
                        "rx"
                ));
                double itemUpload = parseTrafficToGb(firstNonBlank(
                        item,
                        "upload",
                        "consumo_upload",
                        "upload_gb",
                        "up",
                        "tx"
                ));

                if (itemTotal <= 0.0) {
                    itemTotal = itemDownload + itemUpload;
                }
                sumTotal += Math.max(0.0, itemTotal);
                sumDownload += Math.max(0.0, itemDownload);
                sumUpload += Math.max(0.0, itemUpload);
            }

            if (totalGb <= 0.0 && sumTotal > 0.0) totalGb = sumTotal;
            if (downloadGb <= 0.0 && sumDownload > 0.0) downloadGb = sumDownload;
            if (uploadGb <= 0.0 && sumUpload > 0.0) uploadGb = sumUpload;
        }

        if (totalGb <= 0.0 && (downloadGb > 0.0 || uploadGb > 0.0)) {
            totalGb = downloadGb + uploadGb;
        }
        if (downloadGb <= 0.0 && totalGb > 0.0 && uploadGb > 0.0 && uploadGb < totalGb) {
            downloadGb = totalGb - uploadGb;
        }
        if (uploadGb <= 0.0 && totalGb > 0.0 && downloadGb > 0.0 && downloadGb < totalGb) {
            uploadGb = totalGb - downloadGb;
        }

        if (percent < 0 && quotaGb > 0.0 && totalGb > 0.0) {
            percent = (int) Math.round((totalGb / quotaGb) * 100.0);
        }
        if (percent > 100) {
            percent = 100;
        }

        String period = firstNonBlank(
                nested,
                "competencia",
                "referencia",
                "periodo",
                "period",
                "mes_ano",
                "mesAno"
        );
        if (period.isEmpty()) {
            period = firstNonBlank(base, "competencia", "referencia", "periodo", "mes_ano");
        }

        int yearFromApi = parseIntOrDefault(firstNonBlank(nested, "ano"), fallbackYear);
        if (yearFromApi <= 0) yearFromApi = parseIntOrDefault(firstNonBlank(base, "ano"), fallbackYear);
        int monthFromApi = parseIntOrDefault(firstNonBlank(nested, "mes"), fallbackMonth);
        if (monthFromApi <= 0) monthFromApi = parseIntOrDefault(firstNonBlank(base, "mes"), fallbackMonth);

        if (period.isEmpty()) {
            period = buildMonthYearLabel(yearFromApi, monthFromApi);
        }

        homeUsageTotalGb = Math.max(0.0, totalGb);
        homeUsageDownloadGb = Math.max(0.0, downloadGb);
        homeUsageUploadGb = Math.max(0.0, uploadGb);
        homeUsageQuotaGb = Math.max(0.0, quotaGb);
        homeUsagePercent = percent;
        homeUsagePeriod = period;
        homeUsageUpdatedAt = updatedAt;
        homeUsageAvailable = homeUsageTotalGb > 0.0
                || homeUsageDownloadGb > 0.0
                || homeUsageUploadGb > 0.0
                || homeUsageQuotaGb > 0.0
                || homeUsagePercent >= 0;
    }

    private double parseTrafficToGb(String raw) {
        if (raw == null || raw.trim().isEmpty()) return 0.0;

        String normalized = raw.trim().toLowerCase(Locale.ROOT);
        double value = parseMoney(raw);
        if (value <= 0.0) return 0.0;

        if (normalized.contains("tb")) return value * 1024.0;
        if (normalized.contains("mb")) return value / 1024.0;
        if (normalized.contains("kb")) return value / (1024.0 * 1024.0);
        if (normalized.contains("byte")) return value / (1024.0 * 1024.0 * 1024.0);
        return value;
    }

    private String formatTrafficGb(double valueGb) {
        if (valueGb <= 0.0) return "-- GB";
        if (valueGb >= 1024.0) {
            double valueTb = valueGb / 1024.0;
            String patternTb = valueTb >= 100.0 ? "%.0f TB" : (valueTb >= 10.0 ? "%.1f TB" : "%.2f TB");
            return String.format(Locale.US, patternTb, valueTb).replace('.', ',');
        }
        String patternGb = valueGb >= 100.0 ? "%.0f GB" : (valueGb >= 10.0 ? "%.1f GB" : "%.2f GB");
        return String.format(Locale.US, patternGb, valueGb).replace('.', ',');
    }

    private String buildMonthYearLabel(int year, int month) {
        int safeMonth = month;
        if (safeMonth < 1 || safeMonth > 12) safeMonth = Calendar.getInstance().get(Calendar.MONTH) + 1;
        int safeYear = year > 0 ? year : Calendar.getInstance().get(Calendar.YEAR);

        final String[] monthLabels = {
                "Jan", "Fev", "Mar", "Abr", "Mai", "Jun",
                "Jul", "Ago", "Set", "Out", "Nov", "Dez"
        };
        return monthLabels[safeMonth - 1] + "/" + safeYear;
    }

    private void applyHomeNoticeCard(TextView view, HomeNoticeItem item, boolean primarySlot) {
        if (view == null) return;

        String tipo = item == null ? "" : (item.tipo == null ? "" : item.tipo.trim().toLowerCase(Locale.ROOT));
        boolean isEvento = tipo.contains("evento");
        boolean isAviso = tipo.contains("aviso") || tipo.contains("alert");

        if (item == null) {
            if (primarySlot) {
                view.setVisibility(View.VISIBLE);
                applyHomeNoticeStyle(
                        view,
                        R.drawable.bg_home_notice_info,
                        R.drawable.ic_fa_circle_info,
                        R.color.vmx_primary
                );
                view.setText("Sem eventos e avisos no momento.\nQuando houver novidades, voce vera aqui.");
            } else {
                view.setVisibility(View.GONE);
            }
            return;
        }

        view.setVisibility(View.VISIBLE);
        int cardBackground;
        int iconRes;
        int iconColorRes;
        String label;

        if (isEvento) {
            cardBackground = R.drawable.bg_home_notice_event;
            iconRes = R.drawable.ic_fa_calendar_days;
            iconColorRes = R.color.vmx_primary;
            label = "EVENTO";
        } else if (isAviso) {
            cardBackground = R.drawable.bg_home_notice_warning;
            iconRes = R.drawable.ic_fa_triangle_exclamation;
            iconColorRes = R.color.vmx_warning;
            label = "AVISO";
        } else if (primarySlot) {
            cardBackground = R.drawable.bg_home_notice_warning;
            iconRes = R.drawable.ic_fa_circle_info;
            iconColorRes = R.color.vmx_warning;
            label = "COMUNICADO";
        } else {
            cardBackground = R.drawable.bg_home_notice_event;
            iconRes = R.drawable.ic_fa_circle_info;
            iconColorRes = R.color.vmx_primary;
            label = "COMUNICADO";
        }
        applyHomeNoticeStyle(view, cardBackground, iconRes, iconColorRes);

        String titulo = item.titulo == null ? "" : item.titulo.trim();
        String descricao = item.descricao == null ? "" : item.descricao.trim();
        if (titulo.isEmpty() && descricao.isEmpty()) {
            view.setText(primarySlot
                    ? "Sem eventos e avisos no momento.\nQuando houver novidades, voce vera aqui."
                    : "Nenhum outro aviso disponivel.");
            return;
        }
        String headline = titulo.isEmpty() ? "Atualizacao" : titulo;
        String detail = descricao.isEmpty() ? "Acompanhe os comunicados da VMAXNET por aqui." : descricao;
        view.setText(label + " • " + headline + "\n" + detail);
    }

    private void applyHomeNoticeStyle(TextView view, int backgroundRes, int iconRes, int iconColorRes) {
        view.setBackgroundResource(backgroundRes);
        view.setTextColor(getColor(R.color.vmx_text_primary));
        view.setCompoundDrawablesRelativeWithIntrinsicBounds(iconRes, 0, 0, 0);
        view.setCompoundDrawablePadding(dp(8));
        TextViewCompat.setCompoundDrawableTintList(view, ColorStateList.valueOf(getColor(iconColorRes)));
    }

    private void tintCompoundStart(TextView view, int colorRes) {
        if (view == null) return;
        TextViewCompat.setCompoundDrawableTintList(view, ColorStateList.valueOf(getColor(colorRes)));
    }

    private void styleWifiDialogInput(EditText field, int startIconRes) {
        if (field == null) return;
        field.setBackgroundResource(R.drawable.bg_input_modal_field);
        field.setTextColor(getColor(R.color.vmx_text_primary));
        field.setHintTextColor(getColor(R.color.vmx_text_secondary));
        field.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        field.setMinHeight(dp(48));
        field.setPadding(dp(14), dp(12), dp(14), dp(12));
        field.setCompoundDrawablesRelativeWithIntrinsicBounds(startIconRes, 0, 0, 0);
        field.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(field, R.color.vmx_text_secondary);
    }

    private void openHomePaymentDialog(View view) {
        InvoiceItem current = currentInvoice();
        if (current == null) {
            if (view != null) {
                Snackbar.make(view, "Nenhuma fatura disponivel.", Snackbar.LENGTH_SHORT).show();
            } else {
                showToast("Nenhuma fatura disponivel.");
            }
            return;
        }
        showPaymentOptionsDialog(current);
    }

    private void renderFinance() {
        updatePromisePaymentCard();

        double openTotal = 0.0;
        synchronized (invoices) {
            for (InvoiceItem invoice : invoices) {
                if (!isInvoicePaid(invoice)) {
                    openTotal += invoice.amount;
                }
            }
        }

        tvFinanceOpenTotal.setText(formatCurrency(openTotal));
        updateFinanceChipDots();
        updateFinanceFilterChips();
        listFinanceInvoices.removeAllViews();

        List<InvoiceItem> visibleInvoices = new ArrayList<>();
        synchronized (invoices) {
            for (InvoiceItem invoice : invoices) {
                if (!matchesFinanceFilter(invoice)) continue;
                visibleInvoices.add(invoice);
            }
        }

        Collections.sort(visibleInvoices, (a, b) -> {
            int pa = invoicePriority(a);
            int pb = invoicePriority(b);
            if (pa != pb) return Integer.compare(pa, pb); // abertas/vencidas primeiro

            long ta = invoiceSortTimestamp(a);
            long tb = invoiceSortTimestamp(b);
            if (ta != tb) return Long.compare(tb, ta); // maior data no topo
            return buildFinanceListTitle(a).compareToIgnoreCase(buildFinanceListTitle(b));
        });

        for (InvoiceItem invoice : visibleInvoices) {
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.topMargin = dp(8);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(14), dp(14), dp(14), dp(14));
            card.setBackgroundResource(R.drawable.bg_surface_card);
            card.setLayoutParams(params);

            String invoiceKey = invoiceSignatureToken(invoice);
            boolean isExpanded = invoiceKey.equals(expandedFinanceInvoiceKey);

            LinearLayout rowTop = new LinearLayout(this);
            rowTop.setOrientation(LinearLayout.HORIZONTAL);
            rowTop.setGravity(android.view.Gravity.CENTER_VERTICAL);
            rowTop.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));

            LinearLayout colLeft = new LinearLayout(this);
            colLeft.setOrientation(LinearLayout.VERTICAL);
            colLeft.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            ));

            TextView title = new TextView(this);
            title.setText(buildFinanceListTitle(invoice));
            title.setTextColor(getColor(R.color.vmx_text_primary));
            title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            colLeft.addView(title);

            TextView due = new TextView(this);
            due.setText("Venc: " + formatDisplayDate(invoice.dueDate));
            due.setTextColor(getColor(R.color.vmx_text_secondary));
            due.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            colLeft.addView(due);
            rowTop.addView(colLeft);

            TextView statusChip = new TextView(this);
            statusChip.setText(" " + prettyStatusLabel(invoice) + " ");
            statusChip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
            statusChip.setTextColor(getColor(android.R.color.white));
            statusChip.setPadding(dp(8), dp(4), dp(8), dp(4));
            statusChip.setBackgroundResource(statusChipBackground(invoice));
            rowTop.addView(statusChip);

            TextView amount = new TextView(this);
            amount.setText("  " + formatCurrency(invoice.amount));
            amount.setTextColor(getColor(R.color.vmx_text_primary));
            amount.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            rowTop.addView(amount);

            TextView caret = new TextView(this);
            caret.setText(isExpanded ? "  ˄" : "  ˅");
            caret.setTextColor(getColor(R.color.vmx_text_secondary));
            caret.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            rowTop.addView(caret);

            card.addView(rowTop);

            LinearLayout details = new LinearLayout(this);
            details.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams detailsParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            detailsParams.topMargin = dp(12);
            details.setLayoutParams(detailsParams);

            if (isExpanded) {
                View divider = new View(this);
                divider.setLayoutParams(new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        dp(1)
                ));
                divider.setBackgroundColor(getColor(R.color.vmx_stroke));
                details.addView(divider);

                TextView lineItem = new TextView(this);
                lineItem.setText("Fatura selecionada");
                lineItem.setTextColor(getColor(R.color.vmx_text_secondary));
                lineItem.setPadding(0, dp(10), 0, 0);
                details.addView(lineItem);

                TextView lineAmount = new TextView(this);
                lineAmount.setText(formatCurrency(invoice.amount));
                lineAmount.setTextColor(getColor(R.color.vmx_text_primary));
                lineAmount.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
                details.addView(lineAmount);

                if (!isInvoicePaid(invoice)) {
                    Button btnPayNow = new Button(this);
                    btnPayNow.setText("Pagar agora");
                    btnPayNow.setAllCaps(false);
                    btnPayNow.setTextColor(getColor(android.R.color.white));
                    btnPayNow.setBackgroundResource(R.drawable.bg_button_primary);

                    LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    btnParams.topMargin = dp(12);
                    btnPayNow.setLayoutParams(btnParams);
                    btnPayNow.setOnClickListener(v -> showPaymentOptionsDialog(invoice));
                    details.addView(btnPayNow);
                }

                details.setAlpha(0f);
                details.setTranslationY(dp(8));
                details.animate()
                        .alpha(1f)
                        .translationY(0f)
                        .setDuration(180)
                        .start();
            } else {
                details.setVisibility(View.GONE);
            }
            card.addView(details);

            card.setOnClickListener(v -> {
                if (invoiceKey.equals(expandedFinanceInvoiceKey)) {
                    expandedFinanceInvoiceKey = "";
                } else {
                    expandedFinanceInvoiceKey = invoiceKey;
                }
                renderFinance();
            });

            listFinanceInvoices.addView(card);
        }

        if (listFinanceInvoices.getChildCount() == 0) {
            TextView empty = new TextView(this);
            empty.setText("Nenhuma fatura encontrada.");
            empty.setTextColor(getColor(R.color.vmx_text_primary));
            listFinanceInvoices.addView(empty);
        }
    }

    private void renderNetwork() {
        int downDisplay = speedMbps > 0 ? speedMbps : 600;
        int upDisplay = uploadMbps > 0 ? uploadMbps : downDisplay;
        tvInternetPlanName.setText(internetPlanName);
        tvInternetSpeedPlan.setText(downDisplay + " Mbps");
        tvInternetSpeedUp.setText("Upload " + upDisplay + " Mbps");
        tvInternetAddress.setText("Endereco\n" + (internetAddress == null || internetAddress.trim().isEmpty() ? "-" : internetAddress));
        if (pppoeStatusKnown) {
            tvInternetEquipmentStatus.setText("Equipamento\n" + (equipmentOnline ? "Online" : "Offline"));
            tvInternetEquipmentStatus.setTextColor(getColor(equipmentOnline ? R.color.vmx_success : R.color.vmx_danger));
        } else {
            tvInternetEquipmentStatus.setText("Equipamento\nIndisponivel");
            tvInternetEquipmentStatus.setTextColor(getColor(R.color.vmx_text_secondary));
        }
        boolean showWifiCardLoading = wifiProfileLoadInProgress && internetSection == InternetSection.WIFI;
        if (internetWifiCardLoadingOverlay != null) {
            internetWifiCardLoadingOverlay.setVisibility(showWifiCardLoading ? View.VISIBLE : View.GONE);
        }
        tvInternetWifiInfo.setText("Minha rede Wi-Fi");
        String ssid24 = routerWifiSsid24 == null ? "" : routerWifiSsid24.trim();
        String ssid5 = routerWifiSsid5 == null ? "" : routerWifiSsid5.trim();
        if (ssid24.isEmpty()) ssid24 = extractCurrentSsidLabel();
        if (ssid5.isEmpty() && !ssid24.isEmpty()) ssid5 = ssid24 + "_5G";
        if (tvInternetWifiName24 != null) {
            tvInternetWifiName24.setText("Nome 2.4G: " + (ssid24.isEmpty() ? "-" : ssid24));
        }
        if (tvInternetWifiName5 != null) {
            tvInternetWifiName5.setText("Nome 5G: " + (ssid5.isEmpty() ? "-" : ssid5));
        }
        String effectivePassword = effectiveRouterWifiPassword();
        if (tvInternetWifiPasswordValue != null) {
            if (showWifiCardLoading) {
                tvInternetWifiPasswordValue.setText("Senha atual: carregando...");
            } else if (effectivePassword.isEmpty()) {
                tvInternetWifiPasswordValue.setText("Senha atual: Indisponivel");
            } else if (internetWifiPasswordVisible) {
                tvInternetWifiPasswordValue.setText("Senha atual: " + effectivePassword);
            } else {
                tvInternetWifiPasswordValue.setText("Senha atual: " + maskSecret(effectivePassword));
            }
            boolean canCopy = !showWifiCardLoading && !effectivePassword.isEmpty() && internetWifiPasswordVisible;
            tvInternetWifiPasswordValue.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    0,
                    0,
                    canCopy ? R.drawable.ic_fa_copy : 0,
                    0
            );
            tvInternetWifiPasswordValue.setCompoundDrawablePadding(dp(8));
            TextViewCompat.setCompoundDrawableTintList(
                    tvInternetWifiPasswordValue,
                    ColorStateList.valueOf(getColor(canCopy ? R.color.vmx_primary : R.color.vmx_text_secondary))
            );
        }
        if (internetRouterDevicesLoadingOverlay != null) {
            boolean showDevicesLoading = routerDevicesLoadInProgress && internetSection == InternetSection.WIFI;
            internetRouterDevicesLoadingOverlay.setVisibility(showDevicesLoading ? View.VISIBLE : View.GONE);
        }
        if (btnInternetLoadRouterDevices != null) {
            btnInternetLoadRouterDevices.setEnabled(!routerDevicesLoadInProgress);
            if (routerDevicesLoadInProgress) {
                btnInternetLoadRouterDevices.setText("Consultando dispositivos...");
            } else if (routerConnectedDevices.isEmpty()) {
                btnInternetLoadRouterDevices.setText("Ver dispositivos conectados");
            } else {
                btnInternetLoadRouterDevices.setText("Atualizar dispositivos");
            }
        }
        if (tvInternetRouterDevicesMeta != null) {
            if (routerConnectedDevicesUpdatedAt != null && !routerConnectedDevicesUpdatedAt.trim().isEmpty()) {
                tvInternetRouterDevicesMeta.setText("Ultima atualizacao: " + routerConnectedDevicesUpdatedAt.trim());
                tvInternetRouterDevicesMeta.setTextColor(getColor(R.color.vmx_text_secondary));
            } else {
                tvInternetRouterDevicesMeta.setText("Toque no botao para consultar no roteador.");
                tvInternetRouterDevicesMeta.setTextColor(getColor(R.color.vmx_text_secondary));
            }
        }
        if (tvInternetRouterDevicesBody != null) {
            if (routerDevicesLoadInProgress) {
                tvInternetRouterDevicesBody.setText("Consultando dispositivos conectados...");
                tvInternetRouterDevicesBody.setTextColor(getColor(R.color.vmx_text_secondary));
            } else if (routerConnectedDevices.isEmpty()) {
                boolean alreadyQueried = selectedContrato != null
                        && selectedContrato.trim().equals(routerConnectedDevicesLoadedContrato);
                tvInternetRouterDevicesBody.setText(
                        alreadyQueried
                                ? "Nenhum dispositivo foi informado pelo roteador neste momento."
                                : "Nenhum dispositivo consultado ainda."
                );
                tvInternetRouterDevicesBody.setTextColor(
                        getColor(alreadyQueried ? R.color.vmx_text_secondary : R.color.vmx_warning)
                );
            } else {
                tvInternetRouterDevicesBody.setText(formatRouterConnectedDevicesText(routerConnectedDevices));
                tvInternetRouterDevicesBody.setTextColor(getColor(R.color.vmx_text_primary));
            }
        }
        if (btnInternetToggleWifiPassword != null) {
            btnInternetToggleWifiPassword.setImageResource(
                    internetWifiPasswordVisible ? R.drawable.ic_fa_eye_slash : R.drawable.ic_fa_eye
            );
            btnInternetToggleWifiPassword.setImageTintList(ColorStateList.valueOf(getColor(R.color.vmx_text_primary)));
            btnInternetToggleWifiPassword.setContentDescription(
                    internetWifiPasswordVisible ? "Ocultar senha do Wi-Fi" : "Exibir senha do Wi-Fi"
            );
            btnInternetToggleWifiPassword.setEnabled(!showWifiCardLoading);
        }
        if (btnInternetChangeWifi != null) {
            btnInternetChangeWifi.setEnabled(!showWifiCardLoading);
        }
        boolean wifiCardLocked = isWifiChangeCardLocked();
        if (wifiCardLocked) {
            if (tvInternetWifiName24 != null) tvInternetWifiName24.setVisibility(View.GONE);
            if (tvInternetWifiName5 != null) tvInternetWifiName5.setVisibility(View.GONE);
            if (layoutInternetWifiPasswordRow != null) layoutInternetWifiPasswordRow.setVisibility(View.GONE);
            if (btnInternetChangeWifi != null) btnInternetChangeWifi.setVisibility(View.GONE);
            if (btnInternetToggleWifiPassword != null) btnInternetToggleWifiPassword.setVisibility(View.GONE);
            if (tvInternetWifiChangeStatus != null) {
                tvInternetWifiChangeStatus.setVisibility(View.VISIBLE);
                String statusLabel = wifiChangeStatus == null ? "" : wifiChangeStatus.trim();
                String messageLabel = wifiChangeMessage == null ? "" : wifiChangeMessage.trim();
                boolean supportEscalation = isSupportEscalation(statusLabel, messageLabel, wifiChangeSupportEscalated);
                if (supportEscalation) {
                    tvInternetWifiChangeStatus.setText("Sua solicitacao foi enviada para o suporte. Aguarde a conclusao. Avisaremos assim que concluir.");
                } else if (!messageLabel.isEmpty()) {
                    tvInternetWifiChangeStatus.setText("Alterando senha do Wi-Fi: " + messageLabel);
                } else if (!statusLabel.isEmpty()) {
                    tvInternetWifiChangeStatus.setText("Alterando senha do Wi-Fi (" + statusLabel + ").");
                } else {
                    tvInternetWifiChangeStatus.setText("Alterando senha do Wi-Fi. Aguarde a conclusao.");
                }
                tvInternetWifiChangeStatus.setCompoundDrawablesRelativeWithIntrinsicBounds(
                        R.drawable.ic_fa_circle_info,
                        0,
                        0,
                        0
                );
                tvInternetWifiChangeStatus.setCompoundDrawablePadding(dp(8));
                TextViewCompat.setCompoundDrawableTintList(
                        tvInternetWifiChangeStatus,
                        ColorStateList.valueOf(getColor(R.color.vmx_warning))
                );
                tvInternetWifiChangeStatus.setTextColor(getColor(R.color.vmx_warning));
            }
        } else {
            if (tvInternetWifiName24 != null) tvInternetWifiName24.setVisibility(View.VISIBLE);
            if (tvInternetWifiName5 != null) tvInternetWifiName5.setVisibility(View.VISIBLE);
            if (layoutInternetWifiPasswordRow != null) layoutInternetWifiPasswordRow.setVisibility(View.VISIBLE);
            if (btnInternetChangeWifi != null) btnInternetChangeWifi.setVisibility(View.VISIBLE);
            if (btnInternetToggleWifiPassword != null) btnInternetToggleWifiPassword.setVisibility(View.VISIBLE);
            if (tvInternetWifiChangeStatus != null) {
                tvInternetWifiChangeStatus.setVisibility(View.GONE);
                tvInternetWifiChangeStatus.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
        if (tvInternetHistoryBody != null) {
            String statusLabel = wifiChangeStatus == null ? "" : wifiChangeStatus.trim();
            String messageLabel = wifiChangeMessage == null ? "" : wifiChangeMessage.trim();
            String historyText;
            if (!wifiChangeRequestId.isEmpty()) {
                historyText = "Contrato: " + (selectedContrato.isEmpty() ? "-" : selectedContrato)
                        + "\nSolicitacao: " + wifiChangeRequestId
                        + "\nStatus: " + (statusLabel.isEmpty() ? "desconhecido" : statusLabel)
                        + "\nDetalhe: " + (messageLabel.isEmpty() ? "-" : messageLabel);
            } else {
                historyText = "Nenhuma solicitacao registrada para este contrato.";
            }
            tvInternetHistoryBody.setText(historyText);
            tvInternetHistoryBody.setTextColor(getColor(wifiCardLocked ? R.color.vmx_warning : R.color.vmx_text_secondary));
        }
        if (tvInternetHistoryTitle != null) {
            String contratoLabel = selectedContrato == null || selectedContrato.trim().isEmpty() ? "-" : selectedContrato.trim();
            tvInternetHistoryTitle.setText("Historico de alteracao de Wi-Fi • Contrato " + contratoLabel);
        }

        if (tvInternetDevicesCount != null) {
            if (routerDevicesLoadInProgress) {
                tvInternetDevicesCount.setText("Dispositivos conectados: consultando...");
                tvInternetDevicesCount.setTextColor(getColor(R.color.vmx_text_secondary));
            } else if (!routerConnectedDevices.isEmpty()) {
                tvInternetDevicesCount.setText("Dispositivos conectados: " + routerConnectedDevices.size());
                tvInternetDevicesCount.setTextColor(getColor(R.color.vmx_text_primary));
            } else {
                tvInternetDevicesCount.setText("Dispositivos conectados: consulte na aba Wi-Fi");
                tvInternetDevicesCount.setTextColor(getColor(R.color.vmx_text_secondary));
            }
        }
        renderInternetHealthRadar();

        String summary = internetDiagnosticSummary == null ? "" : internetDiagnosticSummary.trim();
        if (summary.isEmpty()) {
            String devicesLabel = !routerConnectedDevices.isEmpty()
                    ? String.valueOf(routerConnectedDevices.size())
                    : (internetDevicesEstimate >= 0 ? String.valueOf(internetDevicesEstimate) : "N/D");
            summary = "Diagnostico rapido"
                    + "\n✅ Contrato: " + (selectedContrato.isEmpty() ? "-" : selectedContrato)
                    + "\n✅ Velocidade upload: " + upDisplay + " Mbps"
                    + "\n✅ Dispositivos conectados: " + devicesLabel
                    + "\n" + (pppoeStatusKnown ? (equipmentOnline ? "✅ Equipamento: Online" : "❌ Equipamento: Offline") : "⚠️ Equipamento: Indisponivel")
                    + "\n\nToque em \"Executar diagnostico\" para analise completa.";
        }
        tvInternetDiagnosticSummary.setText(summary);

        String code = internetDiagnosticCode == null ? "" : internetDiagnosticCode.trim().toUpperCase(Locale.ROOT);
        int colorRes = R.color.vmx_text_secondary;
        if (code.equals("OK")) {
            colorRes = R.color.vmx_success;
        } else if (code.contains("OFFLINE") || code.contains("BLOCK") || code.contains("INACTIVE")) {
            colorRes = R.color.vmx_danger;
        } else if (!code.isEmpty()) {
            colorRes = R.color.vmx_warning;
        }
        tvInternetDiagnosticSummary.setTextColor(getColor(colorRes));

        long now = System.currentTimeMillis();
        boolean stale = internetDevicesLastScanAt <= 0 || (now - internetDevicesLastScanAt) > 120_000;
        if (isWifiConnected() && stale && !internetDevicesScanInProgress) {
            scanLocalWifiDevicesEstimate(false);
        }
        updateInternetSectionUI();
    }

    private void renderInternetHealthRadar() {
        if (tvInternetHealthStatus == null || tvInternetHealthDetail == null || ivInternetHealthIcon == null) {
            return;
        }

        String code = internetDiagnosticCode == null ? "" : internetDiagnosticCode.trim().toUpperCase(Locale.ROOT);
        String statusText = "Radar da rede: sem dados";
        String detailText = "Execute o diagnostico para atualizar o status.";
        int colorRes = R.color.vmx_text_secondary;
        int iconRes = R.drawable.ic_fa_circle_info;

        if (routerDevicesLoadInProgress || internetDevicesScanInProgress) {
            statusText = "Radar da rede: analisando";
            detailText = "Coletando dados locais do contrato...";
        } else if ("OK".equals(code)) {
            statusText = "Radar da rede: normal";
            detailText = "Sem indicios de incidente no ultimo diagnostico.";
            colorRes = R.color.vmx_success;
            iconRes = R.drawable.ic_fa_circle_check;
        } else if (!code.isEmpty()) {
            boolean severe = code.contains("OFFLINE")
                    || code.contains("BLOCK")
                    || code.contains("INACTIVE")
                    || code.contains("CENTRAL_UNAVAILABLE");
            if (severe) {
                statusText = "Radar da rede: indisponibilidade";
                detailText = "Falha relevante detectada. Recomendado abrir chamado.";
                colorRes = R.color.vmx_danger;
                iconRes = R.drawable.ic_fa_triangle_exclamation;
            } else {
                statusText = "Radar da rede: instabilidade";
                detailText = "Foram encontrados alertas no ultimo diagnostico.";
                colorRes = R.color.vmx_warning;
                iconRes = R.drawable.ic_fa_triangle_exclamation;
            }
        } else if (pppoeStatusKnown && !equipmentOnline) {
            statusText = "Radar da rede: indisponibilidade";
            detailText = "Equipamento do contrato reportado como offline.";
            colorRes = R.color.vmx_danger;
            iconRes = R.drawable.ic_fa_triangle_exclamation;
        } else if (pppoeStatusKnown && equipmentOnline) {
            statusText = "Radar da rede: normal";
            detailText = "Equipamento online. Execute diagnostico para validar toda a rota.";
            colorRes = R.color.vmx_success;
            iconRes = R.drawable.ic_fa_circle_check;
        }

        tvInternetHealthStatus.setText(statusText);
        tvInternetHealthStatus.setTextColor(getColor(colorRes));
        tvInternetHealthDetail.setText(detailText);
        tvInternetHealthDetail.setTextColor(getColor(R.color.vmx_text_secondary));
        ivInternetHealthIcon.setImageResource(iconRes);
        ivInternetHealthIcon.setImageTintList(ColorStateList.valueOf(getColor(colorRes)));
    }

    private void maybeRefreshHomeLatency(boolean force) {
        long now = System.currentTimeMillis();
        if (latencyMeasureInProgress) return;
        if (!force && latencyLastMeasuredAt > 0L && (now - latencyLastMeasuredAt) < LATENCY_REFRESH_INTERVAL_MS) return;

        latencyMeasureInProgress = true;
        latencyLastMeasuredAt = now;
        new Thread(() -> {
            int measuredLatency = measureInternetLatencyMedianMs();
            runOnUiThread(() -> {
                latencyMeasureInProgress = false;
                if (measuredLatency > 0) {
                    latencyMs = measuredLatency;
                    latencyLastMeasuredAt = System.currentTimeMillis();
                }
                quality = qualityFromLatency(latencyMs);
                renderHome();
                renderNetwork();
            });
        }).start();
    }

    private int measureInternetLatencyMedianMs() {
        List<Integer> samples = new ArrayList<>();
        int attempts = Math.max(LATENCY_SAMPLE_TARGET * 2, LATENCY_PROBE_URLS.length);
        for (int i = 0; i < attempts && samples.size() < LATENCY_SAMPLE_TARGET; i++) {
            String probeUrl = LATENCY_PROBE_URLS[i % LATENCY_PROBE_URLS.length];
            int sample = measureInternetLatencySampleMs(probeUrl);
            if (sample > 0) {
                samples.add(sample);
            }
        }
        if (samples.isEmpty()) return -1;
        Collections.sort(samples);
        return samples.get(samples.size() / 2);
    }

    private int measureInternetLatencySampleMs(String endpoint) {
        HttpURLConnection connection = null;
        long startedAtNs = System.nanoTime();
        try {
            String separator = endpoint.contains("?") ? "&" : "?";
            URL url = new URL(endpoint + separator + "t=" + System.currentTimeMillis());
            connection = (HttpURLConnection) url.openConnection();
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(LATENCY_TIMEOUT_MS);
            connection.setReadTimeout(LATENCY_TIMEOUT_MS);
            connection.setRequestProperty("Cache-Control", "no-cache");
            connection.setRequestProperty("Pragma", "no-cache");
            connection.connect();
            int code = connection.getResponseCode();
            if (code < 200 || code >= 400) return -1;
            long elapsedMs = (System.nanoTime() - startedAtNs) / 1_000_000L;
            if (elapsedMs <= 0L) elapsedMs = 1L;
            if (elapsedMs > 5000L) return -1;
            return (int) elapsedMs;
        } catch (Exception ignored) {
            return -1;
        } finally {
            if (connection != null) connection.disconnect();
        }
    }

    private String qualityFromLatency(int latency) {
        if (latency <= 0) return "N/D";
        if (latency <= 25) return "Excelente";
        if (latency <= 45) return "Boa";
        if (latency <= 80) return "Regular";
        return "Ruim";
    }

    private void setInternetSection(InternetSection section) {
        if (section == null) return;
        internetSection = section;
        if (internetSection != InternetSection.WIFI && internetWifiPasswordVisible) {
            internetWifiPasswordVisible = false;
        }
        updateInternetSectionUI();
        renderNetwork();
        if (internetSection == InternetSection.WIFI) {
            boolean missingWifiProfile = (routerWifiSsid24 == null || routerWifiSsid24.trim().isEmpty())
                    && (routerWifiSsid5 == null || routerWifiSsid5.trim().isEmpty());
            ensureWifiProfileLoaded(missingWifiProfile);
            loadRouterConnectedDevices(routerConnectedDevices.isEmpty());
        }
    }

    private void updateInternetSectionUI() {
        applyInternetChipStyle(chipInternetOverview, internetSection == InternetSection.OVERVIEW);
        applyInternetChipStyle(chipInternetWifi, internetSection == InternetSection.WIFI);
        applyInternetChipStyle(chipInternetDiagnostic, internetSection == InternetSection.DIAGNOSTIC);
        applyInternetChipStyle(chipInternetHistory, internetSection == InternetSection.HISTORY);

        if (sectionInternetOverview != null) {
            sectionInternetOverview.setVisibility(internetSection == InternetSection.OVERVIEW ? View.VISIBLE : View.GONE);
        }
        if (sectionInternetWifi != null) {
            sectionInternetWifi.setVisibility(internetSection == InternetSection.WIFI ? View.VISIBLE : View.GONE);
        }
        if (sectionInternetDiagnostic != null) {
            sectionInternetDiagnostic.setVisibility(internetSection == InternetSection.DIAGNOSTIC ? View.VISIBLE : View.GONE);
        }
        if (sectionInternetHistory != null) {
            sectionInternetHistory.setVisibility(internetSection == InternetSection.HISTORY ? View.VISIBLE : View.GONE);
        }
    }

    private void applyInternetChipStyle(TextView chip, boolean active) {
        if (chip == null) return;
        chip.setBackgroundResource(active ? R.drawable.bg_button_primary : R.drawable.bg_surface_chip);
        int textColor = getColor(active ? android.R.color.white : R.color.vmx_text_secondary);
        chip.setTextColor(textColor);
        TextViewCompat.setCompoundDrawableTintList(chip, ColorStateList.valueOf(textColor));
    }

    private void applyInternetChipIcons() {
        setChipStartIcon(chipInternetOverview, R.drawable.ic_fa_desktop);
        setChipStartIcon(chipInternetWifi, R.drawable.ic_fa_wifi);
        setChipStartIcon(chipInternetDiagnostic, R.drawable.ic_fa_magnifying_glass);
        setChipStartIcon(chipInternetHistory, R.drawable.ic_fa_clock);
    }

    private String effectiveRouterWifiPassword() {
        String pass24 = normalizeWifiSecret(routerWifiPassword24);
        String pass5 = normalizeWifiSecret(routerWifiPassword5);
        if (!pass24.isEmpty()) return pass24;
        return pass5;
    }

    private String normalizeWifiSecret(String value) {
        String raw = value == null ? "" : value.trim();
        if (raw.isEmpty()) return "";
        if (raw.matches("^\\*+$")) return "";

        String normalized = raw.toLowerCase(Locale.ROOT);
        if (normalized.equals("indisponivel")
                || normalized.equals("não disponível")
                || normalized.equals("nao disponivel")
                || normalized.equals("n/d")
                || normalized.equals("-")) {
            return "";
        }

        return raw;
    }

    private String normalizeWifiMode(String mode) {
        String raw = mode == null ? "" : mode.trim().toLowerCase(Locale.ROOT);
        if (raw.equals("individual") || raw.equals("separado") || raw.equals("separate")) {
            return "individual";
        }
        if (raw.equals("single") || raw.equals("unico") || raw.equals("unified") || raw.equals("same")) {
            return "single";
        }
        return "single";
    }

    private String detectCurrentWifiMode(String ssid24, String ssid5, String pass24, String pass5) {
        String n24 = ssid24 == null ? "" : ssid24.trim();
        String n5 = ssid5 == null ? "" : ssid5.trim();
        String p24 = normalizeWifiSecret(pass24);
        String p5 = normalizeWifiSecret(pass5);

        if (!n24.isEmpty() && !n5.isEmpty() && !n24.equalsIgnoreCase(n5)) {
            return "individual";
        }
        if (!p24.isEmpty() && !p5.isEmpty() && !p24.equals(p5)) {
            return "individual";
        }
        return "single";
    }

    private String wifiModeLabel(String mode) {
        String normalized = normalizeWifiMode(mode);
        return normalized.equals("individual") ? "Separado" : "Unico";
    }

    private String maskSecret(String value) {
        String raw = value == null ? "" : value.trim();
        if (raw.isEmpty()) return "Indisponivel";
        int len = Math.max(8, Math.min(raw.length(), 16));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append('*');
        return sb.toString();
    }

    private void toggleInternetWifiPasswordVisibility() {
        String password = effectiveRouterWifiPassword();
        if (password.isEmpty()) {
            showToast("Senha atual indisponivel para este contrato.");
            return;
        }

        if (internetWifiPasswordVisible) {
            internetWifiPasswordVisible = false;
            renderNetwork();
            return;
        }

        // O cliente já está autenticado no aplicativo. A biometria continua
        // obrigatória para alterar a senha, mas não bloqueia a simples consulta.
        internetWifiPasswordVisible = true;
        renderNetwork();
    }

    private void copyWifiPasswordFromCard() {
        String password = effectiveRouterWifiPassword();
        if (password.isEmpty()) {
            showToast("Senha atual indisponivel para este contrato.");
            return;
        }
        if (!internetWifiPasswordVisible) {
            showToast("Toque no olho para exibir a senha e depois toque na senha para copiar.");
            return;
        }
        copyToClipboard("wifi_password", password, "Senha do Wi-Fi copiada.");
    }

    private void ensureWifiProfileLoaded(boolean forceRefresh) {
        final String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty()) return;
        if (authToken == null || authToken.trim().isEmpty()) return;

        boolean sameContrato = contrato.equals(wifiProfileLoadedContrato);
        boolean hasLocalSsid = (routerWifiSsid24 != null && !routerWifiSsid24.trim().isEmpty())
                || (routerWifiSsid5 != null && !routerWifiSsid5.trim().isEmpty());
        if (!forceRefresh && (wifiProfileLoadInProgress || (sameContrato && hasLocalSsid))) {
            return;
        }

        runOnUiThread(() -> {
            wifiProfileLoadInProgress = true;
            renderNetwork();
        });

        new Thread(() -> {
            try {
                boolean shouldRefreshBackend = forceRefresh;
                ApiClient.ApiResponse resp = ApiClient.wifiPerfil(authToken, contrato, shouldRefreshBackend);
                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }
                if (!resp.isSuccessful()) {
                    JSONObject fail = resp.json == null ? new JSONObject() : resp.json;
                    String message = firstNonBlank(fail, "message", "detail", "error");
                    if (message.isEmpty()) {
                        message = "Nao foi possivel consultar Wi-Fi agora (HTTP " + resp.statusCode + ").";
                    }
                    final String failMessage = message;
                    wifiProfileLoadedContrato = "";
                    runOnUiThread(() -> {
                        showToast("Falha ao consultar Wi-Fi: " + failMessage);
                        renderNetwork();
                    });
                    return;
                }

                JSONObject root = resp.json == null ? new JSONObject() : resp.json;
                boolean hasProfile = root.optBoolean("has_profile", false);
                boolean applied = applyWifiProfileFromResponse(root);
                boolean hasDevicesPayload = hasRouterConnectedDevicesPayload(root);
                if (hasProfile || applied) {
                    wifiProfileLoadedContrato = contrato;
                }
                if (hasDevicesPayload) {
                    routerConnectedDevicesLoadedContrato = contrato;
                }
                runOnUiThread(this::renderNetwork);
            } catch (Exception ignored) {
            } finally {
                runOnUiThread(() -> {
                    wifiProfileLoadInProgress = false;
                    renderNetwork();
                });
            }
        }).start();
    }

    private void loadRouterConnectedDevices(boolean forceRefresh) {
        final String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty()) {
            showToast("Selecione um contrato para consultar dispositivos.");
            return;
        }
        if (authToken == null || authToken.trim().isEmpty()) return;
        if (routerDevicesLoadInProgress) return;

        if (!forceRefresh
                && contrato.equals(routerConnectedDevicesLoadedContrato)
                && !routerConnectedDevices.isEmpty()) {
            renderNetwork();
            return;
        }

        runOnUiThread(() -> {
            routerDevicesLoadInProgress = true;
            renderNetwork();
        });

        new Thread(() -> {
            try {
                ApiClient.ApiResponse resp = ApiClient.wifiDispositivos(authToken, contrato, forceRefresh);
                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                JSONObject root = resp.json == null ? new JSONObject() : resp.json;
                if (!resp.isSuccessful() && !root.optBoolean("ok", false)) {
                    String message = firstNonBlank(root, "message", "detail", "error");
                    if (message.isEmpty()) {
                        message = "Nao foi possivel consultar dispositivos agora.";
                    }
                    final String failMessage = message;
                    runOnUiThread(() -> showToast(failMessage));
                    return;
                }

                boolean changed = applyRouterConnectedDevicesPayload(root);
                if (changed || root.has("connected_devices")) {
                    routerConnectedDevicesLoadedContrato = contrato;
                }
                if (root.optBoolean("stale", false)) {
                    String staleReason = firstNonBlank(root, "reader_message", "resolver_message", "message");
                    if (staleReason.isEmpty()) staleReason = "Mostrando ultima lista em cache.";
                    final String finalStaleReason = staleReason;
                    runOnUiThread(() -> showToast(finalStaleReason));
                }

                runOnUiThread(this::renderNetwork);
            } catch (Exception ignored) {
            } finally {
                runOnUiThread(() -> {
                    routerDevicesLoadInProgress = false;
                    renderNetwork();
                });
            }
        }).start();
    }

    private boolean applyWifiProfileFromResponse(JSONObject root) {
        if (root == null) return false;

        JSONObject wifiNode = root.optJSONObject("wifi");
        JSONObject source = wifiNode != null ? wifiNode : root;

        String ssid24 = firstNonBlank(source, "ssid_24", "ssid24", "ssid");
        String ssid5 = firstNonBlank(source, "ssid_5", "ssid5");
        String pass24 = firstNonBlank(source, "senha_24", "wifi_password_24", "new_wifi_password_24", "senha_wifi_24");
        String pass5 = firstNonBlank(source, "senha_5", "wifi_password_5", "new_wifi_password_5", "senha_wifi_5");
        String modeCurrent = firstNonBlank(source, "mode_current", "wifi_mode_current", "mode");

        if (ssid24.isEmpty()) ssid24 = firstNonBlank(root, "ssid_24", "ssid24", "ssid");
        if (ssid5.isEmpty()) ssid5 = firstNonBlank(root, "ssid_5", "ssid5");
        if (pass24.isEmpty()) pass24 = firstNonBlank(root, "senha_24", "wifi_password_24", "new_wifi_password_24", "senha_wifi_24");
        if (pass5.isEmpty()) pass5 = firstNonBlank(root, "senha_5", "wifi_password_5", "new_wifi_password_5", "senha_wifi_5");
        if (modeCurrent.isEmpty()) modeCurrent = firstNonBlank(root, "mode_current", "wifi_mode_current", "mode");

        pass24 = normalizeWifiSecret(pass24);
        pass5 = normalizeWifiSecret(pass5);

        if (ssid5.isEmpty() && !ssid24.isEmpty()) ssid5 = ssid24 + "_5G";
        if (pass5.isEmpty() && !pass24.isEmpty()) pass5 = pass24;
        boolean changed = false;
        if (modeCurrent.isEmpty()) {
            modeCurrent = detectCurrentWifiMode(ssid24, ssid5, pass24, pass5);
        } else {
            modeCurrent = normalizeWifiMode(modeCurrent);
        }
        boolean devicesChanged = applyRouterConnectedDevicesPayload(root);
        if (devicesChanged) changed = true;

        if (!modeCurrent.equals(routerWifiModeCurrent)) {
            routerWifiModeCurrent = modeCurrent;
            changed = true;
        }

        if (!ssid24.isEmpty() && !ssid24.equals(routerWifiSsid24)) {
            routerWifiSsid24 = ssid24;
            changed = true;
        }
        if (!ssid5.isEmpty() && !ssid5.equals(routerWifiSsid5)) {
            routerWifiSsid5 = ssid5;
            changed = true;
        }
        if (!pass24.isEmpty() && !pass24.equals(routerWifiPassword24)) {
            routerWifiPassword24 = pass24;
            changed = true;
        }
        if (!pass5.isEmpty() && !pass5.equals(routerWifiPassword5)) {
            routerWifiPassword5 = pass5;
            changed = true;
        }

        if (changed) {
            String displaySsid = !routerWifiSsid24.trim().isEmpty() ? routerWifiSsid24.trim() : routerWifiSsid5.trim();
            if (!routerWifiSsid24.trim().isEmpty()
                    && !routerWifiSsid5.trim().isEmpty()
                    && !routerWifiSsid24.trim().equalsIgnoreCase(routerWifiSsid5.trim())) {
                displaySsid = routerWifiSsid24.trim() + " / " + routerWifiSsid5.trim();
            }
            String channel = extractCurrentWifiChannel();
            wifiInfo = "SSID: " + (displaySsid.isEmpty() ? "N/D" : displaySsid) + " | Canal: " + channel + " | Modo: " + wifiModeLabel(routerWifiModeCurrent);
            internetWifiPasswordVisible = false;
        }

        return changed;
    }

    private boolean applyRouterConnectedDevicesPayload(JSONObject root) {
        if (root == null) return false;
        JSONObject source = root.optJSONObject("wifi");
        if (source == null) source = root;
        if (!hasRouterConnectedDevicesPayload(root)) {
            return false;
        }

        JSONArray connectedDevices = source.optJSONArray("connected_devices");
        if (connectedDevices == null) {
            connectedDevices = root.optJSONArray("connected_devices");
        }

        boolean changed = applyRouterConnectedDevicesFromResponse(connectedDevices);
        String updatedAtRaw = firstNonBlank(source, "connected_devices_updated_at", "updated_at", "fetched_at");
        if (updatedAtRaw.isEmpty()) {
            updatedAtRaw = firstNonBlank(root, "connected_devices_updated_at", "updated_at", "fetched_at");
        }
        String updatedAtLabel = formatConnectedDevicesUpdatedAt(updatedAtRaw);
        if (!safeEquals(routerConnectedDevicesUpdatedAt, updatedAtLabel)) {
            routerConnectedDevicesUpdatedAt = updatedAtLabel;
            changed = true;
        }
        return changed;
    }

    private boolean hasRouterConnectedDevicesPayload(JSONObject root) {
        if (root == null) return false;
        JSONObject source = root.optJSONObject("wifi");
        if (source == null) source = root;
        return source.has("connected_devices")
                || root.has("connected_devices")
                || source.has("connected_devices_updated_at")
                || root.has("connected_devices_updated_at");
    }

    private boolean applyRouterConnectedDevicesFromResponse(JSONArray array) {
        if (array == null) return false;
        List<RouterConnectedDeviceItem> parsed = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.optJSONObject(i);
            if (item == null) continue;

            String mac = firstNonBlank(item, "mac", "mac_address", "macAddress");
            String ip = firstNonBlank(item, "ip", "ipv4", "address");
            String band = firstNonBlank(item, "band", "radio", "wifi_band");
            String description = firstNonBlank(item, "description", "device", "name", "hostname");
            String connectedTime = firstNonBlank(item, "time", "connected_time", "uptime", "session_time");
            mac = sanitizeMac(mac);
            ip = sanitizeIpv4(ip);
            band = normalizeWifiBand(band);
            description = sanitizeDeviceDescription(description);
            connectedTime = sanitizeDeviceConnectedTime(connectedTime);

            if (mac.isEmpty() && ip.isEmpty()) continue;

            RouterConnectedDeviceItem device = new RouterConnectedDeviceItem();
            device.mac = mac;
            device.ip = ip;
            device.band = band;
            device.description = description;
            device.time = connectedTime;
            parsed.add(device);
        }

        dedupeRouterConnectedDevices(parsed);
        return replaceRouterConnectedDevicesIfChanged(parsed);
    }

    private boolean replaceRouterConnectedDevicesIfChanged(List<RouterConnectedDeviceItem> parsed) {
        String current = serializeRouterConnectedDevices(routerConnectedDevices);
        String incoming = serializeRouterConnectedDevices(parsed);
        if (current.equals(incoming)) {
            return false;
        }
        routerConnectedDevices.clear();
        routerConnectedDevices.addAll(parsed);
        return true;
    }

    private void dedupeRouterConnectedDevices(List<RouterConnectedDeviceItem> source) {
        Map<String, RouterConnectedDeviceItem> map = new LinkedHashMap<>();
        for (RouterConnectedDeviceItem item : source) {
            String key = !item.mac.isEmpty() ? item.mac : item.ip;
            if (key.isEmpty()) continue;

            RouterConnectedDeviceItem existing = map.get(key);
            if (existing == null) {
                map.put(key, item);
            } else {
                if (existing.mac.isEmpty() && !item.mac.isEmpty()) existing.mac = item.mac;
                if (existing.ip.isEmpty() && !item.ip.isEmpty()) existing.ip = item.ip;
                if (existing.band.isEmpty() && !item.band.isEmpty()) existing.band = item.band;
                if ((existing.description == null || existing.description.isEmpty()) && item.description != null && !item.description.isEmpty()) {
                    existing.description = item.description;
                }
                if ((existing.time == null || existing.time.isEmpty()) && item.time != null && !item.time.isEmpty()) {
                    existing.time = item.time;
                }
            }
        }
        source.clear();
        source.addAll(map.values());
    }

    private String sanitizeMac(String value) {
        String raw = value == null ? "" : value.trim().toLowerCase(Locale.ROOT).replace('-', ':');
        if (!raw.matches("^(?:[0-9a-f]{2}:){5}[0-9a-f]{2}$")) return "";
        if (raw.equals("00:00:00:00:00:00")) return "";
        if (raw.equals("ff:ff:ff:ff:ff:ff")) return "";
        return raw;
    }

    private String sanitizeIpv4(String value) {
        String raw = value == null ? "" : value.trim();
        if (!raw.matches("^(?:25[0-5]|2[0-4]\\d|[01]?\\d\\d?)(?:\\.(?:25[0-5]|2[0-4]\\d|[01]?\\d\\d?)){3}$")) {
            return "";
        }
        return raw;
    }

    private String normalizeWifiBand(String value) {
        String raw = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
        if (raw.matches("^(5g|5ghz|5\\.8g)$")) return "5G";
        if (raw.matches("^(2\\.4g|2g|2\\.4ghz)$")) return "2.4G";
        return "";
    }

    private String sanitizeDeviceDescription(String value) {
        if (value == null) return "";
        String raw = value.trim();
        if (raw.isEmpty()) return "";
        return raw.replaceAll("\\s+", " ");
    }

    private String sanitizeDeviceConnectedTime(String value) {
        if (value == null) return "";
        String raw = value.trim();
        if (raw.isEmpty()) return "";
        if (raw.matches("^\\d{1,3}:\\d{2}:\\d{2}$")) return raw;
        if (raw.matches("^\\d+\\s*(?:s|m|h|d)(?:\\s*\\d+\\s*(?:s|m|h|d))*$")) {
            return raw.replaceAll("\\s+", "");
        }
        return "";
    }

    private String formatConnectedDevicesUpdatedAt(String raw) {
        if (raw == null || raw.trim().isEmpty()) return "";
        String value = raw.trim();
        String[] patterns = {
                "yyyy-MM-dd'T'HH:mm:ss",
                "yyyy-MM-dd'T'HH:mm:ssXXX",
                "yyyy-MM-dd HH:mm:ss",
                "dd/MM/yyyy HH:mm:ss",
                "dd/MM/yyyy HH:mm"
        };
        for (String pattern : patterns) {
            try {
                SimpleDateFormat in = new SimpleDateFormat(pattern, Locale.US);
                in.setLenient(false);
                Date parsed = in.parse(value);
                if (parsed != null) {
                    return new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US).format(parsed);
                }
            } catch (Exception ignored) {
            }
        }
        return value;
    }

    private String formatRouterConnectedDevicesText(List<RouterConnectedDeviceItem> devices) {
        StringBuilder sb = new StringBuilder();
        sb.append("Total conectado: ").append(devices.size());
        int max = Math.min(devices.size(), 8);
        for (int i = 0; i < max; i++) {
            RouterConnectedDeviceItem item = devices.get(i);
            sb.append("\n")
                    .append(i + 1)
                    .append(". ");

            String description = item.description == null ? "" : item.description.trim();
            if (!description.isEmpty()) {
                sb.append(description);
            } else if (!item.mac.isEmpty()) {
                sb.append(item.mac.toUpperCase(Locale.ROOT));
            } else if (!item.ip.isEmpty()) {
                sb.append(item.ip);
            } else {
                sb.append("Dispositivo");
            }

            if (!item.mac.isEmpty()) {
                sb.append("\n   MAC: ").append(item.mac.toUpperCase(Locale.ROOT));
            }
            if (!item.ip.isEmpty() && (item.mac.isEmpty() || !item.ip.equals(item.mac))) {
                sb.append(" • IP: ").append(item.ip);
            }
            if (!item.band.isEmpty()) {
                sb.append(" • ").append(item.band);
            }
            String connectedTime = item.time == null ? "" : item.time.trim();
            if (!connectedTime.isEmpty()) {
                sb.append(" • Tempo: ").append(connectedTime);
            }
        }
        if (devices.size() > max) {
            sb.append("\n+").append(devices.size() - max).append(" dispositivo(s)");
        }
        return sb.toString();
    }

    private String serializeRouterConnectedDevices(List<RouterConnectedDeviceItem> devices) {
        JSONArray arr = new JSONArray();
        for (RouterConnectedDeviceItem item : devices) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("mac", item.mac == null ? "" : item.mac);
                obj.put("ip", item.ip == null ? "" : item.ip);
                obj.put("band", item.band == null ? "" : item.band);
                obj.put("description", item.description == null ? "" : item.description);
                obj.put("time", item.time == null ? "" : item.time);
            } catch (Exception ignored) {
            }
            arr.put(obj);
        }
        return arr.toString();
    }

    private void restoreRouterConnectedDevices(String raw) {
        routerConnectedDevices.clear();
        if (raw == null || raw.trim().isEmpty()) return;
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;
                RouterConnectedDeviceItem item = new RouterConnectedDeviceItem();
                item.mac = sanitizeMac(obj.optString("mac", ""));
                item.ip = sanitizeIpv4(obj.optString("ip", ""));
                item.band = normalizeWifiBand(obj.optString("band", ""));
                item.description = sanitizeDeviceDescription(obj.optString("description", ""));
                item.time = sanitizeDeviceConnectedTime(obj.optString("time", ""));
                if (item.mac.isEmpty() && item.ip.isEmpty()) continue;
                routerConnectedDevices.add(item);
            }
            dedupeRouterConnectedDevices(routerConnectedDevices);
        } catch (Exception ignored) {
            routerConnectedDevices.clear();
        }
    }

    private String extractCurrentWifiChannel() {
        String raw = wifiInfo == null ? "" : wifiInfo.trim();
        if (raw.isEmpty()) return "N/D";
        String marker = "Canal:";
        int idx = raw.indexOf(marker);
        if (idx < 0) return "N/D";
        String channel = raw.substring(idx + marker.length()).trim();
        return channel.isEmpty() ? "N/D" : channel;
    }

    private void renderSupport() {
        updateSupportSectionUI();
        updatePromisePaymentCard();
        listSupportTickets.removeAllViews();

        synchronized (tickets) {
            for (TicketItem ticket : tickets) {
                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(dp(14), dp(14), dp(14), dp(14));
                card.setBackgroundResource(R.drawable.bg_surface_card);

                LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                cardParams.topMargin = dp(8);
                card.setLayoutParams(cardParams);

                LinearLayout header = new LinearLayout(this);
                header.setOrientation(LinearLayout.HORIZONTAL);
                header.setGravity(android.view.Gravity.CENTER_VERTICAL);

                ImageView icon = new ImageView(this);
                icon.setImageResource(R.drawable.ic_fa_headset);
                icon.setColorFilter(getColor(R.color.vmx_primary));
                LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(16), dp(16));
                iconParams.rightMargin = dp(8);
                icon.setLayoutParams(iconParams);
                header.addView(icon);

                TextView title = new TextView(this);
                title.setText(ticket.subject == null || ticket.subject.trim().isEmpty() ? "Chamado" : ticket.subject.trim());
                title.setTextColor(getColor(R.color.vmx_text_primary));
                title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
                title.setTypeface(null, android.graphics.Typeface.BOLD);
                LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1f
                );
                title.setLayoutParams(titleParams);
                header.addView(title);

                TextView statusChip = new TextView(this);
                String statusLabel = supportStatusLabel(ticket.status);
                statusChip.setText(" " + statusLabel + " ");
                statusChip.setTextColor(getColor(supportStatusColor(statusLabel)));
                statusChip.setBackgroundResource(R.drawable.bg_surface_chip);
                statusChip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
                statusChip.setTypeface(null, android.graphics.Typeface.BOLD);
                statusChip.setPadding(dp(8), dp(4), dp(8), dp(4));
                header.addView(statusChip);

                card.addView(header);

                TextView protocol = new TextView(this);
                protocol.setText("Protocolo: " + (ticket.protocol == null || ticket.protocol.trim().isEmpty() ? "-" : ticket.protocol.trim()));
                protocol.setTextColor(getColor(R.color.vmx_text_secondary));
                protocol.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
                LinearLayout.LayoutParams protocolParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                protocolParams.topMargin = dp(8);
                protocol.setLayoutParams(protocolParams);
                card.addView(protocol);

                String category = ticket.category == null || ticket.category.trim().isEmpty() ? "Suporte" : ticket.category.trim();
                String date = ticket.date == null || ticket.date.trim().isEmpty() ? "--/--/----" : ticket.date.trim();
                TextView meta = new TextView(this);
                meta.setText(category + " • " + date);
                meta.setTextColor(getColor(R.color.vmx_text_secondary));
                meta.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
                LinearLayout.LayoutParams metaParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                metaParams.topMargin = dp(3);
                meta.setLayoutParams(metaParams);
                card.addView(meta);

                listSupportTickets.addView(card);
            }
        }

        if (listSupportTickets.getChildCount() == 0) {
            TextView empty = new TextView(this);
            empty.setText("Nenhum chamado encontrado.");
            empty.setTextColor(getColor(R.color.vmx_text_primary));
            empty.setBackgroundResource(R.drawable.bg_surface_card);
            empty.setPadding(dp(14), dp(14), dp(14), dp(14));
            listSupportTickets.addView(empty);
        }

        if (listSupportFaqs != null) {
            listSupportFaqs.removeAllViews();
            String query = normalizeSupportSearch(supportFaqQuery);

            synchronized (faqs) {
                for (FaqItem faq : faqs) {
                    String pergunta = faq.pergunta == null ? "" : faq.pergunta.trim();
                    String resposta = faq.resposta == null ? "" : faq.resposta.trim();
                    String categoria = faq.categoria == null ? "" : faq.categoria.trim();
                    if (pergunta.isEmpty() || resposta.isEmpty()) continue;
                    if (!faqMatchesQuery(pergunta, resposta, categoria, query)) continue;

                    LinearLayout card = new LinearLayout(this);
                    card.setOrientation(LinearLayout.VERTICAL);
                    card.setPadding(dp(14), dp(14), dp(14), dp(14));
                    card.setBackgroundResource(R.drawable.bg_support_faq_item);

                    LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    cardParams.topMargin = dp(8);
                    card.setLayoutParams(cardParams);

                    LinearLayout rowQuestion = new LinearLayout(this);
                    rowQuestion.setOrientation(LinearLayout.HORIZONTAL);
                    rowQuestion.setGravity(android.view.Gravity.CENTER_VERTICAL);
                    rowQuestion.setLayoutParams(new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    ));

                    ImageView questionIcon = new ImageView(this);
                    questionIcon.setImageResource(R.drawable.ic_fa_circle_info);
                    questionIcon.setColorFilter(getColor(R.color.vmx_primary));
                    LinearLayout.LayoutParams questionIconParams = new LinearLayout.LayoutParams(dp(16), dp(16));
                    questionIconParams.rightMargin = dp(8);
                    questionIcon.setLayoutParams(questionIconParams);
                    rowQuestion.addView(questionIcon);

                    TextView question = new TextView(this);
                    question.setText(pergunta);
                    question.setTextColor(getColor(R.color.vmx_text_primary));
                    question.setTypeface(null, android.graphics.Typeface.BOLD);
                    question.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17);
                    LinearLayout.LayoutParams questionParams = new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            1f
                    );
                    question.setLayoutParams(questionParams);
                    rowQuestion.addView(question);
                    card.addView(rowQuestion);

                    TextView answer = new TextView(this);
                    answer.setText(resposta);
                    answer.setTextColor(getColor(R.color.vmx_text_secondary));
                    answer.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
                    answer.setMaxLines(3);
                    answer.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams answerParams = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );
                    answerParams.topMargin = dp(6);
                    answer.setLayoutParams(answerParams);
                    card.addView(answer);

                    if (!categoria.isEmpty()) {
                        TextView category = new TextView(this);
                        category.setText(categoria);
                        category.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
                        category.setTextColor(getColor(R.color.vmx_text_secondary));
                        category.setBackgroundResource(R.drawable.bg_surface_chip);
                        category.setPadding(dp(8), dp(4), dp(8), dp(4));
                        LinearLayout.LayoutParams categoryParams = new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.WRAP_CONTENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );
                        categoryParams.topMargin = dp(8);
                        category.setLayoutParams(categoryParams);
                        card.addView(category);
                    }

                    listSupportFaqs.addView(card);
                }
            }

            if (listSupportFaqs.getChildCount() == 0) {
                TextView emptyFaq = new TextView(this);
                if (query.isEmpty()) {
                    emptyFaq.setText("Nenhuma FAQ disponivel no momento.");
                } else {
                    emptyFaq.setText("Nenhuma pergunta encontrada para \"" + supportFaqQuery.trim() + "\".");
                }
                emptyFaq.setTextColor(getColor(R.color.vmx_text_primary));
                emptyFaq.setBackgroundResource(R.drawable.bg_surface_card);
                emptyFaq.setPadding(dp(14), dp(14), dp(14), dp(14));
                listSupportFaqs.addView(emptyFaq);
            }
        }

        renderSupportChatMessages();
    }

    private void updatePromisePaymentCard() {
        if (supportPromiseCard == null) return;

        boolean eligibleStatus = isContractEligibleForPromisePayment();
        boolean usedLocally = isPromisePaymentUsedLocally();
        boolean usedByBackend = promessaPagamentoMesCount > 0;
        boolean canRequest = eligibleStatus && !usedLocally && !usedByBackend;

        supportPromiseCard.setVisibility(canRequest ? View.VISIBLE : View.GONE);

        if (tvSupportPromiseHint != null) {
            tvSupportPromiseHint.setText("Solicite liberacao por confianca por 1 dia.");
        }

        if (btnSupportPromisePayment != null) {
            btnSupportPromisePayment.setEnabled(canRequest && !promisePaymentRequestInProgress);
        }
    }

    private boolean isContractEligibleForPromisePayment() {
        String status = normalizeStatusForMatch(homeContractStatus);
        String display = normalizeStatusForMatch(homeContractStatusDisplayRaw);
        String reason = normalizeStatusForMatch(homeContractStatusReason);

        boolean hasSuspended =
                status.contains("susp")
                        || display.contains("susp")
                        || reason.contains("susp");

        boolean hasReduced =
                status.contains("reduz")
                        || display.contains("reduz")
                        || reason.contains("reduz")
                        || display.contains("v reduz")
                        || display.contains("v. reduz")
                        || status.contains("v reduz")
                        || status.contains("v. reduz");

        if (hasSuspended || hasReduced) return true;

        int code = parseIntOrDefault(homeContractStatusCode, -1);
        return code == 3;
    }

    private String normalizeStatusForMatch(String raw) {
        if (raw == null) return "";
        String value = raw.trim().toLowerCase(Locale.ROOT);
        return Normalizer.normalize(value, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .replaceAll("[^a-z0-9. ]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private boolean isPromisePaymentUsedLocally() {
        if (selectedContrato == null || selectedContrato.trim().isEmpty()) return false;
        return AppPrefs.isPromessaPagamentoUsed(this, selectedContrato.trim());
    }

    private void showPromisePaymentDialog() {
        if (promisePaymentRequestInProgress) return;

        final String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty()) {
            showToast("Selecione um contrato antes de solicitar.");
            return;
        }

        if (!isContractEligibleForPromisePayment()) {
            showToast("Disponivel apenas para contrato suspenso ou com velocidade reduzida.");
            return;
        }

        if (isPromisePaymentUsedLocally() || promessaPagamentoMesCount > 0) {
            showToast("Liberacao por confianca ja utilizada para este contrato.");
            return;
        }

        String message = "Contrato: " + contrato
                + "\n\nEssa opcao e de uso unico para este contrato.";

        new MaterialAlertDialogBuilder(this)
                .setTitle("Liberacao por confianca")
                .setMessage(message)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Solicitar", (dialog, which) -> requestPromisePayment(contrato))
                .show();
    }

    private void requestPromisePayment(String contrato) {
        if (promisePaymentRequestInProgress) return;
        promisePaymentRequestInProgress = true;
        updatePromisePaymentCard();
        showLoadingOverlay("Solicitando liberacao por confianca...");

        new Thread(() -> {
            try {
                ApiClient.ApiResponse resp = ApiClient.promessaPagamento(authToken, contrato);

                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                JSONObject root = resp.json == null ? new JSONObject() : resp.json;
                String serverMessage = firstNonBlank(root, "msg", "message", "detail", "error");
                boolean liberado = root.optBoolean("liberado", false);
                String protocolo = firstNonBlank(root, "protocolo", "protocol");
                String dataPromessa = firstNonBlank(root, "data_promessa", "dataPromessa", "data");

                if (!resp.isSuccessful()) {
                    String fail = serverMessage.isEmpty() ? "Nao foi possivel solicitar a liberacao agora." : serverMessage;
                    runOnUiThread(() -> new MaterialAlertDialogBuilder(this)
                            .setTitle("Liberacao indisponivel")
                            .setMessage(fail)
                            .setPositiveButton("OK", null)
                            .show());
                    return;
                }

                if (liberado) {
                    AppPrefs.setPromessaPagamentoUsed(this, contrato, true);
                    promessaPagamentoMesCount = Math.max(promessaPagamentoMesCount, 1);

                    final String dataLabel = formatDisplayDate(dataPromessa);
                    final String successMessage;
                    if (dataLabel == null || dataLabel.trim().isEmpty()) {
                        successMessage = "Liberacao aprovada para o contrato " + contrato + "."
                                + "\n\nValidade: 1 dia"
                                + "\nProtocolo: " + (protocolo.isEmpty() ? "-" : protocolo);
                    } else {
                        successMessage = "Liberacao aprovada para o contrato " + contrato + "."
                                + "\n\nValidade: 1 dia"
                                + "\nData da promessa: " + dataLabel
                                + "\nProtocolo: " + (protocolo.isEmpty() ? "-" : protocolo);
                    }

                    runOnUiThread(() -> new MaterialAlertDialogBuilder(this)
                            .setTitle("Liberacao confirmada")
                            .setMessage(successMessage)
                            .setPositiveButton("OK", null)
                            .show());
                } else {
                    final String fail = serverMessage.isEmpty()
                            ? "Nao foi possivel liberar por confianca neste momento."
                            : serverMessage;
                    runOnUiThread(() -> new MaterialAlertDialogBuilder(this)
                            .setTitle("Liberacao indisponivel")
                            .setMessage(fail)
                            .setPositiveButton("OK", null)
                            .show());
                }
            } catch (Exception e) {
                runOnUiThread(() -> showToast("Falha ao solicitar liberacao por confianca."));
            } finally {
                runOnUiThread(() -> {
                    hideLoadingOverlay();
                    promisePaymentRequestInProgress = false;
                    updatePromisePaymentCard();
                });
            }
        }).start();
    }

    private void renderSupportChatMessages() {
        if (listSupportChatMessages == null) return;

        supportChatAudioSeekBar = null;
        supportChatAudioElapsedView = null;
        supportChatAudioDurationView = null;
        supportChatAudioUiUrl = "";

        listSupportChatMessages.removeAllViews();
        List<SupportChatMessageItem> snapshot = new ArrayList<>();
        synchronized (supportChatMessages) {
            snapshot.addAll(supportChatMessages);
        }
        Collections.sort(snapshot, (a, b) -> {
            if (a.id > 0 && b.id > 0) return Long.compare(a.id, b.id);
            return Long.compare(a.timestamp, b.timestamp);
        });

        if (snapshot.isEmpty()) {
            TextView empty = new TextView(this);
            if (supportChatSessionActive) {
                empty.setText("Envie uma mensagem para iniciar o atendimento.");
            } else {
                empty.setText("Atendimento encerrado. Envie uma nova mensagem para iniciar outro chat.");
            }
            empty.setTextColor(getColor(R.color.vmx_text_secondary));
            empty.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            empty.setPadding(dp(8), dp(8), dp(8), dp(8));
            listSupportChatMessages.addView(empty);
            return;
        }

        for (SupportChatMessageItem item : snapshot) {
            boolean fromAppUser = "client".equalsIgnoreCase(item.from);

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(fromAppUser ? Gravity.END : Gravity.START);
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            rowParams.topMargin = dp(6);
            row.setLayoutParams(rowParams);

            LinearLayout bubble = new LinearLayout(this);
            bubble.setOrientation(LinearLayout.VERTICAL);
            bubble.setBackgroundResource(fromAppUser ? R.drawable.bg_support_chat_bubble_me : R.drawable.bg_support_chat_bubble_client);
            bubble.setPadding(dp(10), dp(8), dp(10), dp(8));

            String bodyText = item.body == null ? "" : item.body.trim();
            if (!bodyText.isEmpty()) {
                TextView body = new TextView(this);
                body.setText(bodyText);
                body.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_primary));
                body.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
                bubble.addView(body);
            }

            renderSupportChatMediaIntoBubble(bubble, item, fromAppUser);

            TextView ts = new TextView(this);
            ts.setText(formatSupportChatTimestamp(item.timestamp));
            ts.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
            ts.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_secondary));
            ts.setAlpha(fromAppUser ? 0.84f : 1f);
            LinearLayout.LayoutParams tsParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            tsParams.topMargin = dp(4);
            ts.setLayoutParams(tsParams);
            bubble.addView(ts);

            LinearLayout.LayoutParams bubbleParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            bubbleParams.width = Math.min(dp(300), (int) (getResources().getDisplayMetrics().widthPixels * 0.78f));
            bubble.setLayoutParams(bubbleParams);
            row.addView(bubble);
            listSupportChatMessages.addView(row);
        }

        scrollSupportChatToBottom();
        updateSupportChatAudioUi();
    }

    private void renderSupportChatMediaIntoBubble(LinearLayout bubble, SupportChatMessageItem item, boolean fromAppUser) {
        if (bubble == null || item == null) return;

        String mediaUrl = resolveSupportMediaUrl(item.mediaUrl);
        if (mediaUrl.isEmpty()) return;

        boolean isImage = isSupportMediaImage(item.mediaType, item.mediaName, mediaUrl);
        boolean isAudio = isSupportMediaAudio(item.mediaType, item.mediaName, mediaUrl);
        boolean wasNearBottom = isSupportChatNearBottom();

        if (isImage) {
            LinearLayout imageWrap = new LinearLayout(this);
            imageWrap.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams wrapParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            wrapParams.topMargin = dp(6);
            imageWrap.setLayoutParams(wrapParams);

            ProgressBar loading = new ProgressBar(this);
            LinearLayout.LayoutParams loadParams = new LinearLayout.LayoutParams(dp(20), dp(20));
            loadParams.gravity = Gravity.CENTER_HORIZONTAL;
            loading.setLayoutParams(loadParams);
            imageWrap.addView(loading);

            ImageView preview = new ImageView(this);
            LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(dp(180), dp(180));
            imgParams.topMargin = dp(6);
            preview.setLayoutParams(imgParams);
            preview.setScaleType(ImageView.ScaleType.CENTER_CROP);
            preview.setAdjustViewBounds(true);
            preview.setBackgroundResource(R.drawable.bg_surface_card);
            preview.setVisibility(View.GONE);
            preview.setOnClickListener(v -> openSupportMediaUrl(mediaUrl));
            imageWrap.addView(preview);
            bubble.addView(imageWrap);

            loadSupportChatImagePreview(mediaUrl, preview, loading, wasNearBottom);
        } else if (isAudio) {
            LinearLayout playerCard = new LinearLayout(this);
            playerCard.setOrientation(LinearLayout.VERTICAL);
            playerCard.setBackgroundResource(R.drawable.bg_support_audio_player);
            playerCard.setPadding(dp(8), dp(8), dp(8), dp(8));
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            cardParams.topMargin = dp(6);
            playerCard.setLayoutParams(cardParams);

            TextView title = new TextView(this);
            title.setText(extractSupportMediaLabel(item, true));
            title.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_primary));
            title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
            title.setMaxLines(1);
            title.setEllipsize(TextUtils.TruncateAt.END);
            playerCard.addView(title);

            LinearLayout controls = new LinearLayout(this);
            controls.setOrientation(LinearLayout.HORIZONTAL);
            controls.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams controlsParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            controlsParams.topMargin = dp(6);
            controls.setLayoutParams(controlsParams);

            ImageButton playBtn = new ImageButton(this);
            boolean isPlayingThis = mediaUrl.equals(supportChatAudioPlayingUrl)
                    && supportChatAudioPlayer != null
                    && supportChatAudioPlayer.isPlaying();
            playBtn.setImageResource(isPlayingThis ? R.drawable.ic_player_pause : R.drawable.ic_player_play);
            playBtn.setImageTintList(ColorStateList.valueOf(getColor(android.R.color.white)));
            playBtn.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            playBtn.setBackgroundResource(R.drawable.bg_support_audio_play_button);
            LinearLayout.LayoutParams playParams = new LinearLayout.LayoutParams(dp(30), dp(30));
            playBtn.setLayoutParams(playParams);
            playBtn.setOnClickListener(v -> toggleSupportChatAudioPlayback(mediaUrl));
            controls.addView(playBtn);

            SeekBar seek = new SeekBar(this);
            LinearLayout.LayoutParams seekParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            seekParams.leftMargin = dp(8);
            seek.setLayoutParams(seekParams);
            controls.addView(seek);
            playerCard.addView(controls);

            LinearLayout times = new LinearLayout(this);
            times.setOrientation(LinearLayout.HORIZONTAL);
            times.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams timesParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            timesParams.topMargin = dp(2);
            times.setLayoutParams(timesParams);

            TextView elapsed = new TextView(this);
            elapsed.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
            elapsed.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_secondary));
            elapsed.setText("00:00");
            LinearLayout.LayoutParams elapsedParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            elapsed.setLayoutParams(elapsedParams);
            times.addView(elapsed);

            TextView duration = new TextView(this);
            duration.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
            duration.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_secondary));
            duration.setText("--:--");
            duration.setGravity(Gravity.END);
            times.addView(duration);
            playerCard.addView(times);

            bubble.addView(playerCard);
            bindSupportChatAudioUi(mediaUrl, seek, elapsed, duration);
        } else {
            TextView mediaLabel = new TextView(this);
            mediaLabel.setText(extractSupportMediaLabel(item, isAudio));
            mediaLabel.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_text_primary));
            mediaLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            labelParams.topMargin = dp(6);
            mediaLabel.setLayoutParams(labelParams);
            bubble.addView(mediaLabel);
        }

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams actionsParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        actionsParams.topMargin = dp(6);
        actions.setLayoutParams(actionsParams);

        TextView open = buildSupportMediaActionLabel(isImage ? "Abrir imagem" : "Abrir arquivo", fromAppUser);
        open.setOnClickListener(v -> openSupportMediaUrl(mediaUrl));
        actions.addView(open);
        bubble.addView(actions);
    }

    private TextView buildSupportMediaActionLabel(String text, boolean fromAppUser) {
        TextView action = new TextView(this);
        action.setText(text);
        action.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        action.setTypeface(null, Typeface.BOLD);
        action.setTextColor(getColor(fromAppUser ? android.R.color.white : R.color.vmx_primary));
        action.setBackgroundResource(R.drawable.bg_support_audio_player);
        action.setPadding(dp(8), dp(5), dp(8), dp(5));
        action.setClickable(true);
        action.setFocusable(true);
        action.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        return action;
    }

    private String extractSupportMediaLabel(SupportChatMessageItem item, boolean isAudio) {
        String name = item == null ? "" : (item.mediaName == null ? "" : item.mediaName.trim());
        if (!name.isEmpty()) return name;
        return isAudio ? "Audio recebido" : "Arquivo recebido";
    }

    private String resolveSupportMediaUrl(String rawUrl) {
        String value = rawUrl == null ? "" : rawUrl.trim();
        if (value.isEmpty()) return "";
        if (value.startsWith("https://") || value.startsWith("http://")) return value;
        if (value.startsWith("//")) return "https:" + value;
        if (value.startsWith("/")) return ApiClient.PUBLIC_BASE_URL + value;
        return ApiClient.PUBLIC_BASE_URL + "/" + value;
    }

    private boolean isSupportMediaImage(String mediaType, String mediaName, String mediaUrl) {
        String type = mediaType == null ? "" : mediaType.toLowerCase(Locale.ROOT);
        if (type.startsWith("image/")) return true;

        String probe = ((mediaName == null ? "" : mediaName) + " " + (mediaUrl == null ? "" : mediaUrl)).toLowerCase(Locale.ROOT);
        return probe.contains(".png")
                || probe.contains(".jpg")
                || probe.contains(".jpeg")
                || probe.contains(".webp")
                || probe.contains(".gif");
    }

    private boolean isSupportMediaAudio(String mediaType, String mediaName, String mediaUrl) {
        String type = mediaType == null ? "" : mediaType.toLowerCase(Locale.ROOT);
        if (type.startsWith("audio/") || type.contains("opus")) return true;

        String probe = ((mediaName == null ? "" : mediaName) + " " + (mediaUrl == null ? "" : mediaUrl)).toLowerCase(Locale.ROOT);
        return probe.contains(".ogg")
                || probe.contains(".oga")
                || probe.contains(".opus")
                || probe.contains(".mp3")
                || probe.contains(".wav")
                || probe.contains(".m4a")
                || probe.contains(".aac")
                || probe.contains(".webm")
                || probe.contains("ptt-");
    }

    private void loadSupportChatImagePreview(String mediaUrl, ImageView preview, ProgressBar loading, boolean keepBottom) {
        if (mediaUrl == null || mediaUrl.trim().isEmpty()) {
            if (loading != null) loading.setVisibility(View.GONE);
            if (preview != null) preview.setVisibility(View.GONE);
            return;
        }

        new Thread(() -> {
            Bitmap bitmap = null;
            HttpURLConnection connection = null;
            InputStream input = null;
            ByteArrayOutputStream output = null;
            try {
                URL url = new URL(mediaUrl);
                connection = (HttpURLConnection) url.openConnection();
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(15000);
                connection.setUseCaches(false);
                connection.connect();
                input = connection.getInputStream();
                output = new ByteArrayOutputStream();
                byte[] buffer = new byte[8192];
                int len;
                while ((len = input.read(buffer)) != -1) {
                    output.write(buffer, 0, len);
                }
                byte[] data = output.toByteArray();
                bitmap = decodeSupportPreviewBitmap(data, dp(180), dp(180));
            } catch (Exception ignored) {
            } finally {
                try {
                    if (input != null) input.close();
                } catch (Exception ignored) {
                }
                try {
                    if (output != null) output.close();
                } catch (Exception ignored) {
                }
                if (connection != null) connection.disconnect();
            }

            Bitmap finalBitmap = bitmap;
            runOnUiThread(() -> {
                if (loading != null) loading.setVisibility(View.GONE);
                if (preview == null) return;
                if (finalBitmap != null) {
                    preview.setImageBitmap(finalBitmap);
                    preview.setVisibility(View.VISIBLE);
                    if (keepBottom) scrollSupportChatToBottom();
                } else {
                    preview.setVisibility(View.GONE);
                }
            });
        }).start();
    }

    private void openSupportMediaUrl(String mediaUrl) {
        if (mediaUrl == null || mediaUrl.trim().isEmpty()) {
            showToast("Midia indisponivel.");
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(mediaUrl));
            startActivity(intent);
        } catch (Exception e) {
            showToast("Nao foi possivel abrir a midia.");
        }
    }

    private Bitmap decodeSupportPreviewBitmap(byte[] data, int reqWidth, int reqHeight) {
        if (data == null || data.length == 0) return null;

        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(data, 0, data.length, bounds);

        int inSampleSize = 1;
        int width = bounds.outWidth;
        int height = bounds.outHeight;
        if (height > reqHeight || width > reqWidth) {
            int halfHeight = height / 2;
            int halfWidth = width / 2;
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }

        BitmapFactory.Options decode = new BitmapFactory.Options();
        decode.inSampleSize = Math.max(1, inSampleSize);
        decode.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeByteArray(data, 0, data.length, decode);
    }

    private void bindSupportChatAudioUi(String mediaUrl, SeekBar seekBar, TextView elapsedView, TextView durationView) {
        if (seekBar == null || elapsedView == null || durationView == null) return;

        boolean isThisAudio = mediaUrl.equals(supportChatAudioPlayingUrl);
        int duration = 0;
        int position = 0;
        if (isThisAudio && supportChatAudioPlayer != null) {
            try {
                duration = Math.max(0, supportChatAudioPlayer.getDuration());
                position = Math.max(0, supportChatAudioPlayer.getCurrentPosition());
            } catch (Exception ignored) {
            }
        }

        seekBar.setMax(duration > 0 ? duration : 1000);
        seekBar.setProgress(Math.min(position, seekBar.getMax()));
        elapsedView.setText(formatSupportAudioTime(position));
        durationView.setText(duration > 0 ? formatSupportAudioTime(duration) : "--:--");

        if (isThisAudio) {
            supportChatAudioSeekBar = seekBar;
            supportChatAudioElapsedView = elapsedView;
            supportChatAudioDurationView = durationView;
            supportChatAudioUiUrl = mediaUrl;
            supportChatAudioDurationMs = duration;
        }

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) return;
                if (!mediaUrl.equals(supportChatAudioPlayingUrl) || supportChatAudioPlayer == null) return;
                try {
                    supportChatAudioPlayer.seekTo(progress);
                    if (elapsedView != null) elapsedView.setText(formatSupportAudioTime(progress));
                } catch (Exception ignored) {
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void updateSupportChatAudioUi() {
        if (supportChatAudioPlayer == null) return;
        if (supportChatAudioSeekBar == null || supportChatAudioElapsedView == null || supportChatAudioDurationView == null) return;
        if (!supportChatAudioUiUrl.equals(supportChatAudioPlayingUrl)) return;

        int position;
        int duration;
        try {
            position = Math.max(0, supportChatAudioPlayer.getCurrentPosition());
            duration = Math.max(0, supportChatAudioPlayer.getDuration());
        } catch (Exception e) {
            return;
        }

        supportChatAudioDurationMs = duration;
        supportChatAudioSeekBar.setMax(duration > 0 ? duration : 1000);
        supportChatAudioSeekBar.setProgress(Math.min(position, supportChatAudioSeekBar.getMax()));
        supportChatAudioElapsedView.setText(formatSupportAudioTime(position));
        supportChatAudioDurationView.setText(duration > 0 ? formatSupportAudioTime(duration) : "--:--");
    }

    private void startSupportChatAudioProgressUpdates() {
        supportChatHandler.removeCallbacks(supportChatAudioProgressRunnable);
        supportChatHandler.post(supportChatAudioProgressRunnable);
    }

    private void stopSupportChatAudioProgressUpdates() {
        supportChatHandler.removeCallbacks(supportChatAudioProgressRunnable);
    }

    private String formatSupportAudioTime(int millis) {
        int totalSeconds = Math.max(0, millis / 1000);
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format(Locale.US, "%02d:%02d", minutes, seconds);
    }

    private boolean isSupportChatNearBottom() {
        if (!(supportChatMessagesScroll instanceof ScrollView)) return true;
        ScrollView scroll = (ScrollView) supportChatMessagesScroll;
        View child = scroll.getChildAt(0);
        if (child == null) return true;
        int diff = child.getBottom() - (scroll.getHeight() + scroll.getScrollY());
        return diff <= dp(72);
    }

    private void scrollSupportChatToBottom() {
        if (supportChatMessagesScroll instanceof NestedScrollView) {
            NestedScrollView scroll = (NestedScrollView) supportChatMessagesScroll;
            scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
        } else if (supportChatMessagesScroll instanceof ScrollView) {
            ScrollView scroll = (ScrollView) supportChatMessagesScroll;
            scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
        }
    }

    private void toggleSupportChatAudioPlayback(String mediaUrl) {
        if (mediaUrl == null || mediaUrl.trim().isEmpty()) {
            showToast("Audio indisponivel.");
            return;
        }

        if (mediaUrl.equals(supportChatAudioPlayingUrl) && supportChatAudioPlayer != null) {
            try {
                if (supportChatAudioPlayer.isPlaying()) {
                    supportChatAudioPlayer.pause();
                    stopSupportChatAudioProgressUpdates();
                } else {
                    supportChatAudioPlayer.start();
                    startSupportChatAudioProgressUpdates();
                }
                renderSupport();
                return;
            } catch (Exception ignored) {
                stopSupportChatAudioPlayback();
            }
        }

        playSupportChatAudio(mediaUrl);
    }

    private void playSupportChatAudio(String mediaUrl) {
        if (mediaUrl == null || mediaUrl.trim().isEmpty()) {
            showToast("Audio indisponivel.");
            return;
        }

        stopSupportChatAudioPlayback();
        try {
            MediaPlayer player = new MediaPlayer();
            player.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build());
            player.setDataSource(mediaUrl);
            supportChatAudioPlayer = player;
            supportChatAudioPlayingUrl = mediaUrl;
            supportChatAudioDurationMs = 0;

            player.setOnPreparedListener(mp -> {
                if (mp != supportChatAudioPlayer) {
                    try {
                        mp.release();
                    } catch (Exception ignored) {
                    }
                    return;
                }
                try {
                    supportChatAudioDurationMs = Math.max(0, mp.getDuration());
                } catch (Exception ignored) {
                }
                mp.start();
                startSupportChatAudioProgressUpdates();
                runOnUiThread(this::renderSupport);
            });
            player.setOnCompletionListener(mp -> {
                stopSupportChatAudioPlayback();
                runOnUiThread(this::renderSupport);
            });
            player.setOnErrorListener((mp, what, extra) -> {
                stopSupportChatAudioPlayback();
                runOnUiThread(() -> {
                    showToast("Nao foi possivel reproduzir o audio.");
                    renderSupport();
                });
                return true;
            });
            player.prepareAsync();
        } catch (Exception e) {
            stopSupportChatAudioPlayback();
            showToast("Nao foi possivel reproduzir o audio.");
        }
    }

    private void stopSupportChatAudioPlayback() {
        stopSupportChatAudioProgressUpdates();
        if (supportChatAudioPlayer != null) {
            try {
                supportChatAudioPlayer.stop();
            } catch (Exception ignored) {
            }
            try {
                supportChatAudioPlayer.release();
            } catch (Exception ignored) {
            }
        }
        supportChatAudioPlayer = null;
        supportChatAudioPlayingUrl = "";
        supportChatAudioDurationMs = 0;
        supportChatAudioSeekBar = null;
        supportChatAudioElapsedView = null;
        supportChatAudioDurationView = null;
        supportChatAudioUiUrl = "";
    }

    private void renderProfile() {
        String displayName = clientProfile.nome == null || clientProfile.nome.trim().isEmpty() ? "Cliente" : clientProfile.nome.trim();
        tvProfileName.setText(displayName);
        tvProfileAvatar.setText(initialLetter(displayName));
        tvProfileSince.setText(selectedContrato.isEmpty() ? "Contrato: -" : ("Contrato: " + selectedContrato));

        String cpfCnpj = clientProfile.cpfCnpj == null || clientProfile.cpfCnpj.trim().isEmpty() ? "-" : clientProfile.cpfCnpj.trim();
        String email = clientProfile.email == null || clientProfile.email.trim().isEmpty() ? "Nao informado" : clientProfile.email.trim();
        String telefone = clientProfile.telefone == null || clientProfile.telefone.trim().isEmpty() ? "Nao informado" : clientProfile.telefone.trim();
        String endereco = clientProfile.endereco == null || clientProfile.endereco.trim().isEmpty() ? "Nao informado" : clientProfile.endereco.trim();
        String since = formatClientSince(clientProfile.since);

        String contractStatus = homeContractStatus == null || homeContractStatus.trim().isEmpty()
                ? "Indisponivel"
                : homeContractStatus.trim();

        tvProfileContractStatus.setText("Status: " + contractStatus);
        tvProfileContractStatus.setTextColor(getColor(contractStatusColor(contractStatus)));

        tvProfileCpfValue.setText(cpfCnpj);
        tvProfileEmailValue.setText(email);
        tvProfilePhoneValue.setText(telefone);
        tvProfileAddressValue.setText(endereco);
        tvProfileClientSinceValue.setText(since);

        if (switchTheme.isChecked() != AppPrefs.isDarkModeEnabled(this)) {
            switchTheme.setChecked(AppPrefs.isDarkModeEnabled(this));
        }
        if (switchNotifications.isChecked() != AppPrefs.isNotificationsEnabled(this)) {
            switchNotifications.setChecked(AppPrefs.isNotificationsEnabled(this));
        }
    }

    private void copyPixCode() {
        String value = currentPixCode;
        if (TextUtils.isEmpty(value)) {
            showToast("Nao ha codigo Pix disponivel para a fatura atual.");
            return;
        }

        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("pix", value);
        clipboard.setPrimaryClip(clip);
        showToast("Codigo Pix copiado.");
    }

    private void showPaymentOptionsDialog(InvoiceItem invoice) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(20), dp(12), dp(20), dp(12));
        scroll.addView(container);

        TextView title = new TextView(this);
        title.setText("📄 " + buildInvoiceTitle(invoice));
        title.setTextColor(getColor(R.color.vmx_text_primary));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        container.addView(title);

        TextView summary = new TextView(this);
        summary.setText("📅 Vencimento: " + formatDisplayDate(invoice.dueDate)
                + "\n💰 Valor: " + formatCurrency(invoice.amount)
                + "\n🏷️ Status: " + prettyStatusLabel(invoice));
        summary.setTextColor(getColor(R.color.vmx_text_secondary));
        summary.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        LinearLayout.LayoutParams summaryParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        summaryParams.topMargin = dp(8);
        summary.setLayoutParams(summaryParams);
        container.addView(summary);

        TextView tvPixValue = new TextView(this);
        tvPixValue.setTextColor(getColor(R.color.vmx_text_primary));
        tvPixValue.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvPixValue.setText("🔑 PIX: carregando...");
        LinearLayout.LayoutParams pixValueParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pixValueParams.topMargin = dp(10);
        tvPixValue.setLayoutParams(pixValueParams);
        container.addView(tvPixValue);

        TextView tvBarCodeValue = new TextView(this);
        tvBarCodeValue.setTextColor(getColor(R.color.vmx_text_primary));
        tvBarCodeValue.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvBarCodeValue.setText("🏦 Código de barras: carregando...");
        LinearLayout.LayoutParams barValueParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        barValueParams.topMargin = dp(6);
        tvBarCodeValue.setLayoutParams(barValueParams);
        container.addView(tvBarCodeValue);

        LinearLayout qrCard = new LinearLayout(this);
        qrCard.setOrientation(LinearLayout.VERTICAL);
        qrCard.setPadding(dp(12), dp(12), dp(12), dp(12));
        qrCard.setBackgroundResource(R.drawable.bg_surface_card);
        LinearLayout.LayoutParams qrCardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        qrCardParams.topMargin = dp(12);
        qrCard.setLayoutParams(qrCardParams);
        container.addView(qrCard);

        TextView qrLabel = new TextView(this);
        qrLabel.setText("📷 Escaneie o QR Code PIX");
        qrLabel.setTextColor(getColor(R.color.vmx_text_primary));
        qrLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        qrCard.addView(qrLabel);

        ImageView qrView = new ImageView(this);
        LinearLayout.LayoutParams qrParams = new LinearLayout.LayoutParams(dp(220), dp(220));
        qrParams.topMargin = dp(12);
        qrParams.bottomMargin = dp(4);
        qrParams.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        qrView.setLayoutParams(qrParams);
        qrCard.addView(qrView);

        Button btnCopyPix = buildDialogActionButton("📋 Copiar PIX", R.drawable.bg_button_pix);
        btnCopyPix.setOnClickListener(v -> {
            String pixNow = invoice.pixCode == null ? "" : invoice.pixCode.trim();
            if (pixNow.isEmpty()) {
                showToast("Pix indisponivel para esta fatura.");
            } else {
                copyToClipboard("pix", pixNow, "Codigo Pix copiado.");
            }
        });
        container.addView(btnCopyPix);

        Button btnDownloadBoleto = buildDialogActionButton("🧾 Baixar boleto", R.drawable.bg_button_boleto);
        btnDownloadBoleto.setOnClickListener(v -> {
            if (TextUtils.isEmpty(invoice.boletoUrl)) {
                showToast("Boleto indisponivel para esta fatura.");
                return;
            }
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(invoice.boletoUrl)));
        });
        container.addView(btnDownloadBoleto);

        Button btnCopyBarCode = buildDialogActionButton("🏦 Copiar código de barras", R.drawable.bg_button_barcode);
        btnCopyBarCode.setOnClickListener(v -> {
            String barCodeNow = invoice.barCode == null ? "" : invoice.barCode.trim();
            if (barCodeNow.isEmpty()) {
                showToast("Codigo de barras indisponivel.");
            } else {
                copyToClipboard("barcode", barCodeNow, "Codigo de barras copiado.");
            }
        });
        container.addView(btnCopyBarCode);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Pagamento da fatura")
                .setView(scroll)
                .setPositiveButton("Fechar", null)
                .show();

        resolveInvoicePaymentData(invoice, () -> {
            String pixNow = invoice.pixCode == null ? "" : invoice.pixCode.trim();
            String barNow = invoice.barCode == null ? "" : invoice.barCode.trim();

            tvPixValue.setText("🔑 PIX: " + (pixNow.isEmpty() ? "indisponivel" : pixNow));
            tvBarCodeValue.setText("🏦 Código de barras: " + (barNow.isEmpty() ? "indisponivel" : barNow));

            if (!pixNow.isEmpty()) {
                Bitmap qrBitmap = generateQrBitmap(pixNow, dp(220));
                if (qrBitmap != null) qrView.setImageBitmap(qrBitmap);
            }
        });
    }

    private Button buildDialogActionButton(String text, int backgroundResId) {
        Button button = new Button(this);
        button.setText(text);
        button.setAllCaps(false);
        button.setTextColor(getColor(android.R.color.white));
        button.setBackgroundResource(backgroundResId);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(8);
        button.setLayoutParams(params);
        return button;
    }

    private void copyToClipboard(String label, String value, String successMessage) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText(label, value);
        clipboard.setPrimaryClip(clip);
        showToast(successMessage);
    }

    private Bitmap generateQrBitmap(String content, int sizePx) {
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(
                    content,
                    BarcodeFormat.QR_CODE,
                    sizePx,
                    sizePx
            );
            int width = matrix.getWidth();
            int height = matrix.getHeight();
            int[] pixels = new int[width * height];
            for (int y = 0; y < height; y++) {
                int offset = y * width;
                for (int x = 0; x < width; x++) {
                    pixels[offset + x] = matrix.get(x, y) ? Color.BLACK : Color.WHITE;
                }
            }
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
            return bitmap;
        } catch (Exception ignored) {
            return null;
        }
    }

    private interface PaymentDataReady {
        void onReady();
    }

    private void resolveInvoicePaymentData(InvoiceItem invoice, PaymentDataReady callback) {
        new Thread(() -> {
            String faturaId = invoice.faturaId == null ? "" : invoice.faturaId.trim();

            try {
                ApiClient.ApiResponse detailsResp = ApiClient.faturaDetalhes(
                        authToken,
                        selectedContrato,
                        faturaId,
                        invoice.dueDate,
                        invoice.amount
                );
                if (detailsResp.isSuccessful()) {
                    JSONObject inv = detailsResp.json.optJSONObject("invoice");
                    if (inv != null) {
                        String resolvedFaturaId = firstNonBlank(inv, "fatura_id", "fatura", "id", "numero_documento", "titulo_id");
                        if (!resolvedFaturaId.isEmpty()) invoice.faturaId = resolvedFaturaId;

                        String pix = firstNonBlank(inv, "pix", "pixcopiaecola", "pix_copiaecola", "pixCopiaECola");
                        if (isLikelyPixPayload(pix)) invoice.pixCode = pix;

                        String line = firstNonBlank(inv, "linhadigitavel", "linha_digitavel", "codigo_barras", "codigoBarras");
                        if (!line.isEmpty()) invoice.barCode = line;

                        String link = firstNonBlank(inv, "link", "boleto", "url", "url_boleto");
                        if (!link.isEmpty()) invoice.boletoUrl = link;

                        // Fallback principal: usa o endpoint tokenizado do FaturasController (/pix/t/:token)
                        if (invoice.pixCode == null || invoice.pixCode.trim().isEmpty()) {
                            String pixPath = firstNonBlank(inv, "pix_path");
                            if (!pixPath.isEmpty()) {
                                ApiClient.PublicTextResponse pixTextResp = ApiClient.fetchPublicText(pixPath);
                                if (pixTextResp.isSuccessful()) {
                                    String pixText = pixTextResp.body == null ? "" : pixTextResp.body.trim();
                                    if (isLikelyPixPayload(pixText)) {
                                        invoice.pixCode = pixText;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception ignored) {
            }

            try {
                if (invoice.barCode == null || invoice.barCode.trim().isEmpty() || invoice.boletoUrl == null || invoice.boletoUrl.trim().isEmpty()) {
                    ApiClient.ApiResponse fatura2ViaResp = ApiClient.fatura2Via(authToken, selectedContrato);
                    if (fatura2ViaResp.isSuccessful()) {
                        JSONArray links = extractArray(fatura2ViaResp.json, "links", "titulos", "items", "data", "results");
                        if (links != null) {
                            JSONObject match = null;
                            for (int i = 0; i < links.length(); i++) {
                                JSONObject item = links.optJSONObject(i);
                                if (item == null) continue;
                                String itemFatura = firstNonBlank(item, "fatura", "fatura_id", "id", "numero_documento", "titulo_id");
                                String targetFaturaId = invoice.faturaId == null ? "" : invoice.faturaId.trim();
                                if (!targetFaturaId.isEmpty() && targetFaturaId.equals(itemFatura)) {
                                    match = item;
                                    break;
                                }
                                if (match == null && matchesInvoiceByValueAndDueDate(invoice, item)) {
                                    match = item;
                                }
                            }

                            if (match != null) {
                                String resolved = firstNonBlank(match, "fatura", "fatura_id", "id", "numero_documento", "titulo_id");
                                if (!resolved.isEmpty()) invoice.faturaId = resolved;
                                String line = firstNonBlank(match, "linhadigitavel", "linha_digitavel", "codigo_barras", "codigoBarras");
                                if (!line.isEmpty()) invoice.barCode = line;
                                String link = firstNonBlank(match, "link", "boleto", "url", "url_boleto");
                                if (!link.isEmpty()) invoice.boletoUrl = link;
                            }
                        }
                    }
                }
            } catch (Exception ignored) {
            }

            try {
                String resolvedFaturaId = invoice.faturaId == null ? "" : invoice.faturaId.trim();
                if ((invoice.pixCode == null || invoice.pixCode.trim().isEmpty()) && !resolvedFaturaId.isEmpty()) {
                    ApiClient.ApiResponse pixResp = ApiClient.pix(authToken, selectedContrato, resolvedFaturaId);
                    if (pixResp.isSuccessful()) {
                        String pix = firstNonBlank(pixResp.json, "pix", "pixcopiaecola", "pix_copiaecola", "pixCopiaECola");
                        if (pix.isEmpty()) pix = pixResp.rawBody == null ? "" : pixResp.rawBody.trim();
                        if (isLikelyPixPayload(pix)) invoice.pixCode = pix;
                    }
                }
            } catch (Exception ignored) {
            }

            runOnUiThread(callback::onReady);
        }).start();
    }

    private boolean matchesInvoiceByValueAndDueDate(InvoiceItem invoice, JSONObject item) {
        if (invoice == null || item == null) return false;
        String due = firstNonBlank(item, "vencimento_original", "vencimento", "due_date", "data_vencimento");
        double value = parseMoney(firstNonBlank(item, "valor", "amount", "valor_total"));
        boolean sameDue = !invoice.dueDate.isEmpty() && invoice.dueDate.equalsIgnoreCase(due);
        boolean sameValue = Math.abs(invoice.amount - value) < 0.01;
        return sameDue || sameValue;
    }

    private boolean isLikelyPixPayload(String value) {
        String payload = value == null ? "" : value.trim();
        return payload.startsWith("000201");
    }

    private void openBoleto(View view) {
        InvoiceItem current = currentInvoice();
        if (current == null) {
            Snackbar.make(view, "Nenhuma fatura disponivel.", Snackbar.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(current.boletoUrl)) {
            Snackbar.make(view, "Boleto indisponivel para esta fatura.", Snackbar.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(current.boletoUrl));
        startActivity(intent);
    }

    private void restartEquipment() {
        restartEquipment(findViewById(android.R.id.content));
    }

    private void restartEquipment(View anchorView) {
        equipmentOnline = false;
        pppoeStatusKnown = true;
        renderNetwork();
        Snackbar.make(anchorView, "Reiniciando roteador/ONU...", Snackbar.LENGTH_SHORT).show();

        anchorView.postDelayed(() -> {
            equipmentOnline = true;
            pppoeStatusKnown = true;
            renderNetwork();
            Snackbar.make(anchorView, "Equipamento online novamente.", Snackbar.LENGTH_SHORT).show();
        }, 3500);
    }

    private void showWifiPasswordChangeDialog() {
        if (wifiPasswordChangeInProgress) {
            showToast("Ja existe uma solicitacao de troca em andamento.");
            return;
        }

        if (isWifiChangeCardLocked()) {
            showToast("Solicitacao ja encaminhada ao suporte. Aguarde a conclusao para solicitar novamente.");
            return;
        }

        if (selectedContrato == null || selectedContrato.trim().isEmpty()) {
            showToast("Selecione um contrato antes de alterar a senha.");
            return;
        }

        String baseSsid = routerWifiSsid24 == null ? "" : routerWifiSsid24.trim();
        if (baseSsid.isEmpty()) {
            baseSsid = extractCurrentSsidLabel();
        }
        if (baseSsid.isEmpty()) baseSsid = "VMAXNET";
        String baseSsid5 = routerWifiSsid5 == null ? "" : routerWifiSsid5.trim();
        if (baseSsid5.isEmpty()) baseSsid5 = baseSsid + "_5G";
        String currentMode = detectCurrentWifiMode(baseSsid, baseSsid5, routerWifiPassword24, routerWifiPassword5);
        if (routerWifiModeCurrent != null && !routerWifiModeCurrent.trim().isEmpty()) {
            currentMode = normalizeWifiMode(routerWifiModeCurrent);
        }

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);

        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setBackgroundResource(R.drawable.bg_biometric_dialog_card);
        container.setPadding(dp(16), dp(16), dp(16), dp(12));
        scrollView.addView(container);

        LinearLayout headerCard = new LinearLayout(this);
        headerCard.setOrientation(LinearLayout.VERTICAL);
        headerCard.setPadding(0, 0, 0, 0);
        container.addView(headerCard);

        LinearLayout headerTop = new LinearLayout(this);
        headerTop.setOrientation(LinearLayout.HORIZONTAL);
        headerTop.setGravity(Gravity.CENTER_VERTICAL);
        headerCard.addView(headerTop);

        ImageView iconBadge = new ImageView(this);
        iconBadge.setBackgroundResource(R.drawable.bg_biometric_dialog_icon);
        iconBadge.setImageResource(R.drawable.ic_fa_wifi);
        iconBadge.setImageTintList(ColorStateList.valueOf(getColor(android.R.color.white)));
        iconBadge.setScaleType(ImageView.ScaleType.FIT_CENTER);
        iconBadge.setPadding(dp(10), dp(10), dp(10), dp(10));
        LinearLayout.LayoutParams iconBadgeParams = new LinearLayout.LayoutParams(dp(42), dp(42));
        iconBadge.setLayoutParams(iconBadgeParams);
        headerTop.addView(iconBadge);

        LinearLayout headerTitleBox = new LinearLayout(this);
        headerTitleBox.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams titleBoxParams = new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
        );
        titleBoxParams.leftMargin = dp(10);
        headerTitleBox.setLayoutParams(titleBoxParams);
        headerTop.addView(headerTitleBox);

        TextView headerTitle = new TextView(this);
        headerTitle.setText("Central Wi-Fi");
        headerTitle.setTextColor(getColor(R.color.vmx_text_primary));
        headerTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        headerTitle.setTypeface(headerTitle.getTypeface(), Typeface.BOLD);
        headerTitleBox.addView(headerTitle);

        TextView headerSubtitle = new TextView(this);
        headerSubtitle.setText("Contrato " + selectedContrato + "  •  A alteracao sera aplicada no equipamento.");
        headerSubtitle.setTextColor(getColor(R.color.vmx_text_secondary));
        headerSubtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        LinearLayout.LayoutParams headerSubtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        headerSubtitleParams.topMargin = dp(4);
        headerSubtitle.setLayoutParams(headerSubtitleParams);
        headerTitleBox.addView(headerSubtitle);

        TextView modeDetected = new TextView(this);
        modeDetected.setText("Modo atual detectado: " + wifiModeLabel(currentMode));
        modeDetected.setBackgroundResource(R.drawable.bg_biometric_dialog_hint);
        modeDetected.setPadding(dp(10), dp(8), dp(10), dp(8));
        modeDetected.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_circle_info, 0, 0, 0);
        modeDetected.setCompoundDrawablePadding(dp(8));
        modeDetected.setTextColor(getColor(R.color.vmx_text_secondary));
        modeDetected.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tintCompoundStart(modeDetected, R.color.vmx_primary);
        LinearLayout.LayoutParams modeDetectedParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        modeDetectedParams.topMargin = dp(12);
        modeDetected.setLayoutParams(modeDetectedParams);
        headerCard.addView(modeDetected);

        TextView modeLabel = new TextView(this);
        modeLabel.setText("Modo de configuracao");
        modeLabel.setTextColor(getColor(R.color.vmx_text_primary));
        modeLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        modeLabel.setTypeface(modeLabel.getTypeface(), Typeface.BOLD);
        LinearLayout.LayoutParams modeLabelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        modeLabelParams.topMargin = dp(10);
        modeLabel.setLayoutParams(modeLabelParams);
        headerCard.addView(modeLabel);

        RadioGroup rgMode = new RadioGroup(this);
        rgMode.setOrientation(RadioGroup.VERTICAL);
        rgMode.setBackgroundResource(R.drawable.bg_biometric_dialog_hint);
        rgMode.setPadding(dp(10), dp(8), dp(10), dp(8));
        LinearLayout.LayoutParams rgParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        rgParams.topMargin = dp(8);
        rgMode.setLayoutParams(rgParams);

        RadioButton rbSingle = new RadioButton(this);
        rbSingle.setText("Nome e senha unicos (2.4G e 5G)");
        rbSingle.setTextColor(getColor(R.color.vmx_text_primary));
        rbSingle.setButtonTintList(ColorStateList.valueOf(getColor(R.color.vmx_primary)));
        rbSingle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        rbSingle.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_lock, 0, 0, 0);
        rbSingle.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(rbSingle, R.color.vmx_primary);
        rbSingle.setId(View.generateViewId());
        rgMode.addView(rbSingle);

        RadioButton rbIndividual = new RadioButton(this);
        rbIndividual.setText("Configurar 2.4G e 5G separadamente");
        rbIndividual.setTextColor(getColor(R.color.vmx_text_primary));
        rbIndividual.setButtonTintList(ColorStateList.valueOf(getColor(R.color.vmx_primary)));
        rbIndividual.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        rbIndividual.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_wifi, 0, 0, 0);
        rbIndividual.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(rbIndividual, R.color.vmx_primary);
        rbIndividual.setId(View.generateViewId());
        rgMode.addView(rbIndividual);

        boolean defaultIndividual = "individual".equals(currentMode);
        rbSingle.setChecked(!defaultIndividual);
        rbIndividual.setChecked(defaultIndividual);
        headerCard.addView(rgMode);

        LinearLayout singleSection = new LinearLayout(this);
        singleSection.setOrientation(LinearLayout.VERTICAL);
        singleSection.setBackgroundResource(R.drawable.bg_biometric_dialog_hint);
        singleSection.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams singleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singleParams.topMargin = dp(12);
        singleSection.setLayoutParams(singleParams);
        container.addView(singleSection);

        TextView singleTitle = new TextView(this);
        singleTitle.setText("Configuracao unica");
        singleTitle.setTextColor(getColor(R.color.vmx_text_primary));
        singleTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        singleTitle.setTypeface(singleTitle.getTypeface(), Typeface.BOLD);
        singleTitle.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_lock, 0, 0, 0);
        singleTitle.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(singleTitle, R.color.vmx_primary);
        singleSection.addView(singleTitle);

        TextView singleSubtitle = new TextView(this);
        singleSubtitle.setText("Ideal para manter uma unica rede e facilitar conexao automatica dos dispositivos.");
        singleSubtitle.setTextColor(getColor(R.color.vmx_text_secondary));
        singleSubtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        LinearLayout.LayoutParams singleSubtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singleSubtitleParams.topMargin = dp(4);
        singleSubtitle.setLayoutParams(singleSubtitleParams);
        singleSection.addView(singleSubtitle);

        EditText etSingleSsid = new EditText(this);
        etSingleSsid.setHint("Nome da rede Wi-Fi");
        etSingleSsid.setText(baseSsid);
        etSingleSsid.setSingleLine(true);
        styleWifiDialogInput(etSingleSsid, R.drawable.ic_fa_wifi);
        LinearLayout.LayoutParams singleSsidParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singleSsidParams.topMargin = dp(10);
        etSingleSsid.setLayoutParams(singleSsidParams);
        singleSection.addView(etSingleSsid);

        EditText etSinglePassword = new EditText(this);
        etSinglePassword.setHint("Nova senha");
        etSinglePassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etSinglePassword.setSingleLine(true);
        styleWifiDialogInput(etSinglePassword, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams singlePassParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singlePassParams.topMargin = dp(10);
        etSinglePassword.setLayoutParams(singlePassParams);
        singleSection.addView(etSinglePassword);

        EditText etSingleConfirm = new EditText(this);
        etSingleConfirm.setHint("Confirmar nova senha");
        etSingleConfirm.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etSingleConfirm.setSingleLine(true);
        styleWifiDialogInput(etSingleConfirm, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams singleConfirmParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singleConfirmParams.topMargin = dp(10);
        etSingleConfirm.setLayoutParams(singleConfirmParams);
        singleSection.addView(etSingleConfirm);

        TextView singleStrength = new TextView(this);
        singleStrength.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        singleStrength.setTextColor(getColor(R.color.vmx_text_secondary));
        singleStrength.setCompoundDrawablePadding(dp(8));
        LinearLayout.LayoutParams singleStrengthParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        singleStrengthParams.topMargin = dp(8);
        singleStrength.setLayoutParams(singleStrengthParams);
        singleSection.addView(singleStrength);

        LinearLayout individualSection = new LinearLayout(this);
        individualSection.setOrientation(LinearLayout.VERTICAL);
        individualSection.setBackgroundResource(R.drawable.bg_biometric_dialog_hint);
        individualSection.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams individualParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        individualParams.topMargin = dp(12);
        individualSection.setLayoutParams(individualParams);
        individualSection.setVisibility(defaultIndividual ? View.VISIBLE : View.GONE);
        container.addView(individualSection);

        TextView individualTitle = new TextView(this);
        individualTitle.setText("Configuracao separada");
        individualTitle.setTextColor(getColor(R.color.vmx_text_primary));
        individualTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        individualTitle.setTypeface(individualTitle.getTypeface(), Typeface.BOLD);
        individualTitle.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_wifi, 0, 0, 0);
        individualTitle.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(individualTitle, R.color.vmx_primary);
        individualSection.addView(individualTitle);

        TextView individualSubtitle = new TextView(this);
        individualSubtitle.setText("Use nomes/senhas diferentes para separar 2.4G e 5G.");
        individualSubtitle.setTextColor(getColor(R.color.vmx_text_secondary));
        individualSubtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        LinearLayout.LayoutParams individualSubtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        individualSubtitleParams.topMargin = dp(4);
        individualSubtitle.setLayoutParams(individualSubtitleParams);
        individualSection.addView(individualSubtitle);

        TextView individualTitle24 = new TextView(this);
        individualTitle24.setText("Rede 2.4G");
        individualTitle24.setTextColor(getColor(R.color.vmx_text_primary));
        individualTitle24.setTypeface(individualTitle24.getTypeface(), Typeface.BOLD);
        LinearLayout.LayoutParams pTitle24 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pTitle24.topMargin = dp(10);
        individualTitle24.setLayoutParams(pTitle24);
        individualSection.addView(individualTitle24);

        EditText etSsid24 = new EditText(this);
        etSsid24.setHint("Nome da rede 2.4G");
        etSsid24.setText(baseSsid);
        etSsid24.setSingleLine(true);
        styleWifiDialogInput(etSsid24, R.drawable.ic_fa_wifi);
        LinearLayout.LayoutParams pSsid24 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pSsid24.topMargin = dp(8);
        etSsid24.setLayoutParams(pSsid24);
        individualSection.addView(etSsid24);

        EditText etPass24 = new EditText(this);
        etPass24.setHint("Senha 2.4G");
        etPass24.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etPass24.setSingleLine(true);
        styleWifiDialogInput(etPass24, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams pPass24 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pPass24.topMargin = dp(10);
        etPass24.setLayoutParams(pPass24);
        individualSection.addView(etPass24);

        EditText etConfirm24 = new EditText(this);
        etConfirm24.setHint("Confirmar senha 2.4G");
        etConfirm24.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etConfirm24.setSingleLine(true);
        styleWifiDialogInput(etConfirm24, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams pConfirm24 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pConfirm24.topMargin = dp(10);
        etConfirm24.setLayoutParams(pConfirm24);
        individualSection.addView(etConfirm24);

        TextView strength24 = new TextView(this);
        strength24.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        strength24.setTextColor(getColor(R.color.vmx_text_secondary));
        strength24.setCompoundDrawablePadding(dp(8));
        LinearLayout.LayoutParams strength24Params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        strength24Params.topMargin = dp(8);
        strength24.setLayoutParams(strength24Params);
        individualSection.addView(strength24);

        TextView individualTitle5 = new TextView(this);
        individualTitle5.setText("Rede 5G");
        individualTitle5.setTextColor(getColor(R.color.vmx_text_primary));
        individualTitle5.setTypeface(individualTitle5.getTypeface(), Typeface.BOLD);
        LinearLayout.LayoutParams title5Params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        title5Params.topMargin = dp(14);
        individualTitle5.setLayoutParams(title5Params);
        individualSection.addView(individualTitle5);

        EditText etSsid5 = new EditText(this);
        etSsid5.setHint("Nome da rede 5G");
        etSsid5.setText(baseSsid5);
        etSsid5.setSingleLine(true);
        styleWifiDialogInput(etSsid5, R.drawable.ic_fa_wifi);
        LinearLayout.LayoutParams pSsid5 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pSsid5.topMargin = dp(8);
        etSsid5.setLayoutParams(pSsid5);
        individualSection.addView(etSsid5);

        EditText etPass5 = new EditText(this);
        etPass5.setHint("Senha 5G");
        etPass5.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etPass5.setSingleLine(true);
        styleWifiDialogInput(etPass5, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams pPass5 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pPass5.topMargin = dp(10);
        etPass5.setLayoutParams(pPass5);
        individualSection.addView(etPass5);

        EditText etConfirm5 = new EditText(this);
        etConfirm5.setHint("Confirmar senha 5G");
        etConfirm5.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etConfirm5.setSingleLine(true);
        styleWifiDialogInput(etConfirm5, R.drawable.ic_fa_lock);
        LinearLayout.LayoutParams pConfirm5 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        pConfirm5.topMargin = dp(10);
        etConfirm5.setLayoutParams(pConfirm5);
        individualSection.addView(etConfirm5);

        TextView strength5 = new TextView(this);
        strength5.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        strength5.setTextColor(getColor(R.color.vmx_text_secondary));
        strength5.setCompoundDrawablePadding(dp(8));
        LinearLayout.LayoutParams strength5Params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        strength5Params.topMargin = dp(8);
        strength5.setLayoutParams(strength5Params);
        individualSection.addView(strength5);

        updatePasswordStrengthIndicator(singleStrength, "");
        updatePasswordStrengthIndicator(strength24, "");
        updatePasswordStrengthIndicator(strength5, "");
        setupPasswordStrengthWatcher(etSinglePassword, singleStrength);
        setupPasswordStrengthWatcher(etPass24, strength24);
        setupPasswordStrengthWatcher(etPass5, strength5);

        LinearLayout previewCard = new LinearLayout(this);
        previewCard.setOrientation(LinearLayout.VERTICAL);
        previewCard.setBackgroundResource(R.drawable.bg_biometric_dialog_hint);
        previewCard.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams previewCardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        previewCardParams.topMargin = dp(12);
        previewCard.setLayoutParams(previewCardParams);
        container.addView(previewCard);

        TextView previewTitle = new TextView(this);
        previewTitle.setText("Resumo da alteracao");
        previewTitle.setTextColor(getColor(R.color.vmx_text_primary));
        previewTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        previewTitle.setTypeface(previewTitle.getTypeface(), Typeface.BOLD);
        previewTitle.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_circle_check, 0, 0, 0);
        previewTitle.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(previewTitle, R.color.vmx_success);
        previewCard.addView(previewTitle);

        TextView previewBody = new TextView(this);
        previewBody.setTextColor(getColor(R.color.vmx_text_secondary));
        previewBody.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        LinearLayout.LayoutParams previewBodyParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        previewBodyParams.topMargin = dp(8);
        previewBody.setLayoutParams(previewBodyParams);
        previewCard.addView(previewBody);

        Runnable updatePreview = () -> {
            boolean singleMode = rbSingle.isChecked();
            String summary;
            if (singleMode) {
                String name = etSingleSsid.getText() == null ? "" : etSingleSsid.getText().toString().trim();
                String pass = etSinglePassword.getText() == null ? "" : etSinglePassword.getText().toString().trim();
                int score = evaluatePasswordStrength(pass);
                summary = "Modo: Unico\n2.4G e 5G: " + (name.isEmpty() ? "(sem nome)" : name)
                        + "\nForca da senha: " + passwordStrengthLabel(score);
            } else {
                String name24 = etSsid24.getText() == null ? "" : etSsid24.getText().toString().trim();
                String name5 = etSsid5.getText() == null ? "" : etSsid5.getText().toString().trim();
                String pass24 = etPass24.getText() == null ? "" : etPass24.getText().toString().trim();
                String pass5 = etPass5.getText() == null ? "" : etPass5.getText().toString().trim();
                summary = "Modo: Separado\n2.4G: " + (name24.isEmpty() ? "(sem nome)" : name24)
                        + "\n5G: " + (name5.isEmpty() ? "(sem nome)" : name5)
                        + "\nForca 2.4G: " + passwordStrengthLabel(evaluatePasswordStrength(pass24))
                        + " • Forca 5G: " + passwordStrengthLabel(evaluatePasswordStrength(pass5));
            }
            previewBody.setText(summary);
        };

        TextWatcher updatePreviewWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                updatePreview.run();
            }
        };

        etSingleSsid.addTextChangedListener(updatePreviewWatcher);
        etSinglePassword.addTextChangedListener(updatePreviewWatcher);
        etSsid24.addTextChangedListener(updatePreviewWatcher);
        etSsid5.addTextChangedListener(updatePreviewWatcher);
        etPass24.addTextChangedListener(updatePreviewWatcher);
        etPass5.addTextChangedListener(updatePreviewWatcher);

        rgMode.setOnCheckedChangeListener((group, checkedId) -> {
            boolean single = checkedId == rbSingle.getId();
            singleSection.setVisibility(single ? View.VISIBLE : View.GONE);
            individualSection.setVisibility(single ? View.GONE : View.VISIBLE);
            updatePreview.run();
        });

        singleSection.setVisibility(defaultIndividual ? View.GONE : View.VISIBLE);

        TextView hint = new TextView(this);
        hint.setText("Regras: use de 8 a 63 caracteres, misture letras maiusculas, numeros e simbolos para mais seguranca.");
        hint.setTextColor(getColor(R.color.vmx_text_secondary));
        hint.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        hint.setBackgroundResource(R.drawable.bg_surface_chip);
        hint.setPadding(dp(10), dp(8), dp(10), dp(8));
        hint.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_fa_circle_info, 0, 0, 0);
        hint.setCompoundDrawablePadding(dp(8));
        tintCompoundStart(hint, R.color.vmx_primary);
        LinearLayout.LayoutParams hintParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        hintParams.topMargin = dp(10);
        hint.setLayoutParams(hintParams);
        container.addView(hint);
        updatePreview.run();

        MaterialButton btnApplyWifi = new MaterialButton(this);
        btnApplyWifi.setText("Aplicar");
        btnApplyWifi.setAllCaps(false);
        btnApplyWifi.setTextColor(getColor(android.R.color.white));
        btnApplyWifi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        btnApplyWifi.setTypeface(btnApplyWifi.getTypeface(), Typeface.BOLD);
        btnApplyWifi.setIconResource(R.drawable.ic_fa_circle_check);
        btnApplyWifi.setIconTint(ColorStateList.valueOf(getColor(android.R.color.white)));
        btnApplyWifi.setIconPadding(dp(8));
        btnApplyWifi.setBackgroundResource(R.drawable.bg_button_primary);
        LinearLayout.LayoutParams btnApplyParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(46)
        );
        btnApplyParams.topMargin = dp(16);
        btnApplyWifi.setLayoutParams(btnApplyParams);
        container.addView(btnApplyWifi);

        MaterialButton btnCancelWifi = new MaterialButton(this);
        btnCancelWifi.setText("Cancelar");
        btnCancelWifi.setAllCaps(false);
        btnCancelWifi.setTextColor(getColor(R.color.vmx_text_primary));
        btnCancelWifi.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        btnCancelWifi.setIconResource(R.drawable.ic_fa_clock);
        btnCancelWifi.setIconTint(ColorStateList.valueOf(getColor(R.color.vmx_text_secondary)));
        btnCancelWifi.setIconPadding(dp(8));
        btnCancelWifi.setBackgroundResource(R.drawable.bg_biometric_dialog_secondary_button);
        LinearLayout.LayoutParams btnCancelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(44)
        );
        btnCancelParams.topMargin = dp(10);
        btnCancelWifi.setLayoutParams(btnCancelParams);
        container.addView(btnCancelWifi);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(scrollView)
                .setCancelable(true)
                .create();

        dialog.setOnShowListener(d -> {
            if (dialog.getWindow() == null) return;
            scrollView.setAlpha(0f);
            scrollView.setScaleX(0.94f);
            scrollView.setScaleY(0.94f);
            scrollView.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(200)
                    .start();
        });

        btnCancelWifi.setOnClickListener(v -> dialog.dismiss());

        btnApplyWifi.setOnClickListener(v -> {
                boolean singleMode = rbSingle.isChecked();
                WifiChangeRequestPayload payload = new WifiChangeRequestPayload();
                payload.mode = singleMode ? "single" : "individual";

                if (singleMode) {
                    String ssid = etSingleSsid.getText() == null ? "" : etSingleSsid.getText().toString().trim();
                    String senha = etSinglePassword.getText() == null ? "" : etSinglePassword.getText().toString().trim();
                    String confirm = etSingleConfirm.getText() == null ? "" : etSingleConfirm.getText().toString().trim();

                    if (ssid.isEmpty()) {
                        showToast("Informe o nome da rede.");
                        return;
                    }
                    if (senha.length() < 8 || senha.length() > 63) {
                        showToast("A senha deve ter entre 8 e 63 caracteres.");
                        return;
                    }
                    if (!senha.equals(confirm)) {
                        showToast("A confirmacao da senha nao confere.");
                        return;
                    }

                    payload.ssid = ssid;
                    payload.novaSenha = senha;
                } else {
                    String vSsid24 = etSsid24.getText() == null ? "" : etSsid24.getText().toString().trim();
                    String vSsid5 = etSsid5.getText() == null ? "" : etSsid5.getText().toString().trim();
                    String vPass24 = etPass24.getText() == null ? "" : etPass24.getText().toString().trim();
                    String vConfirm24 = etConfirm24.getText() == null ? "" : etConfirm24.getText().toString().trim();
                    String vPass5 = etPass5.getText() == null ? "" : etPass5.getText().toString().trim();
                    String vConfirm5 = etConfirm5.getText() == null ? "" : etConfirm5.getText().toString().trim();

                    if (vSsid24.isEmpty()) {
                        showToast("Informe o nome da rede 2.4G.");
                        return;
                    }
                    if (vSsid5.isEmpty()) {
                        showToast("Informe o nome da rede 5G.");
                        return;
                    }
                    if (vPass24.length() < 8 || vPass24.length() > 63) {
                        showToast("Senha 2.4G deve ter entre 8 e 63 caracteres.");
                        return;
                    }
                    if (!vPass24.equals(vConfirm24)) {
                        showToast("Confirmacao da senha 2.4G nao confere.");
                        return;
                    }
                    if (vPass5.length() < 8 || vPass5.length() > 63) {
                        showToast("Senha 5G deve ter entre 8 e 63 caracteres.");
                        return;
                    }
                    if (!vPass5.equals(vConfirm5)) {
                        showToast("Confirmacao da senha 5G nao confere.");
                        return;
                    }

                    payload.ssid24 = vSsid24;
                    payload.ssid5 = vSsid5;
                    payload.novaSenha24 = vPass24;
                    payload.novaSenha5 = vPass5;
                }

                final WifiChangeRequestPayload finalPayload = payload;
                requestSensitiveAccess("alterar a senha do Wi-Fi", () -> {
                    dialog.dismiss();
                    requestWifiPasswordChange(finalPayload);
                });
        });
        dialog.show();
    }

    private void setupPasswordStrengthWatcher(EditText passwordField, TextView indicator) {
        if (passwordField == null || indicator == null) return;
        passwordField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                updatePasswordStrengthIndicator(indicator, s == null ? "" : s.toString());
            }
        });
    }

    private void updatePasswordStrengthIndicator(TextView indicator, String password) {
        if (indicator == null) return;
        int score = evaluatePasswordStrength(password);
        String label = passwordStrengthLabel(score);
        int colorRes = passwordStrengthColorRes(score);
        int iconRes = score >= 4 ? R.drawable.ic_fa_circle_check
                : (score >= 2 ? R.drawable.ic_fa_circle_info : R.drawable.ic_fa_triangle_exclamation);

        indicator.setText("Forca da senha: " + label);
        indicator.setTextColor(getColor(colorRes));
        indicator.setCompoundDrawablesRelativeWithIntrinsicBounds(iconRes, 0, 0, 0);
        TextViewCompat.setCompoundDrawableTintList(indicator, ColorStateList.valueOf(getColor(colorRes)));
    }

    private int evaluatePasswordStrength(String password) {
        String value = password == null ? "" : password.trim();
        if (value.isEmpty()) return 0;

        int score = 0;
        if (value.length() >= 8) score++;
        if (value.length() >= 12) score++;
        if (value.matches(".*[A-Z].*")) score++;
        if (value.matches(".*\\d.*")) score++;
        if (value.matches(".*[^A-Za-z0-9].*")) score++;
        return Math.min(score, 5);
    }

    private String passwordStrengthLabel(int score) {
        if (score <= 1) return "Fraca";
        if (score == 2) return "Regular";
        if (score == 3) return "Boa";
        if (score == 4) return "Forte";
        return "Muito forte";
    }

    private int passwordStrengthColorRes(int score) {
        if (score <= 1) return R.color.vmx_danger;
        if (score == 2) return R.color.vmx_warning;
        if (score == 3) return R.color.vmx_secondary;
        return R.color.vmx_success;
    }

    private void requestSensitiveAccess(String actionLabel, Runnable onAuthorized) {
        if (onAuthorized == null) return;

        if (BiometricAuthHelper.canAuthenticate(this)) {
            String subtitle = "Confirme sua identidade para " + actionLabel + ".";
            BiometricAuthHelper.authenticate(
                    this,
                    "Confirmacao de seguranca",
                    subtitle,
                    onAuthorized,
                    () -> showToast("Autenticacao cancelada.")
            );
            return;
        }

        showCredentialsFallbackDialog(actionLabel, onAuthorized);
    }

    private void showCredentialsFallbackDialog(String actionLabel, Runnable onAuthorized) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(12), dp(8), dp(12), 0);

        TextView hint = new TextView(this);
        hint.setText("Seu aparelho nao possui biometria/senha de tela ativa.\nConfirme CPF e senha para continuar.");
        hint.setTextColor(getColor(R.color.vmx_text_secondary));
        hint.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        container.addView(hint);

        EditText etCpf = new EditText(this);
        etCpf.setHint("CPF/CNPJ");
        etCpf.setSingleLine(true);
        etCpf.setText(AppPrefs.getCpfCnpj(this));
        etCpf.setBackgroundResource(R.drawable.bg_surface_chip);
        etCpf.setTextColor(getColor(R.color.vmx_text_primary));
        etCpf.setHintTextColor(getColor(R.color.vmx_text_secondary));
        etCpf.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams cpfParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cpfParams.topMargin = dp(10);
        etCpf.setLayoutParams(cpfParams);
        container.addView(etCpf);

        EditText etSenha = new EditText(this);
        etSenha.setHint("Senha da central");
        etSenha.setSingleLine(true);
        etSenha.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etSenha.setBackgroundResource(R.drawable.bg_surface_chip);
        etSenha.setTextColor(getColor(R.color.vmx_text_primary));
        etSenha.setHintTextColor(getColor(R.color.vmx_text_secondary));
        etSenha.setPadding(dp(12), dp(12), dp(12), dp(12));
        LinearLayout.LayoutParams senhaParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        senhaParams.topMargin = dp(8);
        etSenha.setLayoutParams(senhaParams);
        container.addView(etSenha);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle("Autenticacao necessaria")
                .setMessage("Para " + actionLabel + ", valide suas credenciais.")
                .setView(container)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Validar", null)
                .create();

        dialog.setOnShowListener(d -> {
            Button btnConfirm = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            if (btnConfirm == null) return;

            btnConfirm.setOnClickListener(v -> {
                String cpf = etCpf.getText() == null ? "" : etCpf.getText().toString().trim();
                String senha = etSenha.getText() == null ? "" : etSenha.getText().toString().trim();

                if (cpf.isEmpty()) {
                    etCpf.setError("Informe seu CPF/CNPJ.");
                    etCpf.requestFocus();
                    return;
                }

                if (senha.length() < 4) {
                    etSenha.setError("Informe sua senha.");
                    etSenha.requestFocus();
                    return;
                }

                btnConfirm.setEnabled(false);
                btnConfirm.setText("Validando...");

                new Thread(() -> {
                    try {
                        ApiClient.ApiResponse response = ApiClient.login(cpf, senha);
                        boolean ok = response.isSuccessful() && !firstNonBlank(response.json, "token").isEmpty();
                        if (!ok) {
                            runOnUiThread(() -> {
                                btnConfirm.setEnabled(true);
                                btnConfirm.setText("Validar");
                                etSenha.setError("CPF/CNPJ ou senha invalidos.");
                            });
                            return;
                        }

                        String tempToken = firstNonBlank(response.json, "token");
                        if (!tempToken.isEmpty()) {
                            try {
                                ApiClient.logout(tempToken);
                            } catch (Exception ignored) {
                            }
                        }

                        runOnUiThread(() -> {
                            dialog.dismiss();
                            onAuthorized.run();
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnConfirm.setEnabled(true);
                            btnConfirm.setText("Validar");
                            showToast("Falha de conexao ao validar credenciais.");
                        });
                    }
                }).start();
            });
        });

        dialog.show();
    }

    private String extractCurrentSsidLabel() {
        String raw = wifiInfo == null ? "" : wifiInfo.trim();
        if (raw.isEmpty()) return "";
        String marker = "SSID:";
        int idx = raw.indexOf(marker);
        if (idx < 0) return "";
        String after = raw.substring(idx + marker.length()).trim();
        int pipeIdx = after.indexOf('|');
        if (pipeIdx >= 0) after = after.substring(0, pipeIdx).trim();
        int slashIdx = after.indexOf('/');
        if (slashIdx >= 0) after = after.substring(0, slashIdx).trim();
        if (after.equalsIgnoreCase("N/D") || after.equalsIgnoreCase("N-A")) return "";
        return after;
    }

    private static class WifiChangeRequestPayload {
        String mode;
        String ssid;
        String novaSenha;
        String ssid24;
        String ssid5;
        String novaSenha24;
        String novaSenha5;
    }

    private void requestWifiPasswordChange(WifiChangeRequestPayload payload) {
        if (wifiPasswordChangeInProgress) return;
        wifiPasswordChangeInProgress = true;
        showLoadingOverlay("Solicitando alteracao de Wi-Fi...");

        final String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        final WifiChangeRequestPayload safePayload = payload == null ? new WifiChangeRequestPayload() : payload;

        new Thread(() -> {
            try {
                ApiClient.ApiResponse requestResp = ApiClient.solicitarTrocaSenhaWifi(
                        authToken,
                        contrato,
                        safePayload.mode,
                        safePayload.ssid,
                        safePayload.novaSenha,
                        safePayload.ssid24,
                        safePayload.novaSenha24,
                        safePayload.ssid5,
                        safePayload.novaSenha5
                );

                if (requestResp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                JSONObject root = requestResp.json == null ? new JSONObject() : requestResp.json;
                String requestId = firstNonBlank(root, "request_id", "requestId", "id");
                String message = firstNonBlank(root, "message", "msg", "detail", "error");

                if (!requestResp.isSuccessful() || requestId.isEmpty()) {
                    final String failMessage = message.isEmpty()
                            ? "Nao foi possivel solicitar a troca da senha agora."
                            : message;
                    runOnUiThread(() -> new MaterialAlertDialogBuilder(this)
                            .setTitle("Troca nao realizada")
                            .setMessage(failMessage)
                            .setPositiveButton("OK", null)
                            .show());
                    return;
                }

                final String queuedMessage = message.isEmpty()
                        ? "Solicitacao enviada com sucesso. Ela entrou na fila de processamento."
                        : message;
                wifiChangeRequestId = requestId;
                wifiChangePending = true;
                wifiChangeSupportEscalated = false;
                wifiChangeStatus = "queued";
                wifiChangeMessage = queuedMessage;
                runOnUiThread(() -> new MaterialAlertDialogBuilder(this)
                        .setTitle("Alterando senha do Wi-Fi")
                        .setMessage("Sua solicitacao foi recebida e esta sendo processada. Aguarde alguns instantes.")
                        .setPositiveButton("OK", null)
                        .show());
                runOnUiThread(() -> {
                    renderNetwork();
                    syncWifiChangeBackgroundWatcher();
                });

                new Thread(() -> waitWifiPasswordChangeResult(requestId, true)).start();
            } catch (Exception e) {
                runOnUiThread(() -> showToast("Falha ao solicitar alteracao do Wi-Fi."));
            } finally {
                runOnUiThread(() -> {
                    hideLoadingOverlay();
                    wifiPasswordChangeInProgress = false;
                });
            }
        }).start();
    }

    private void waitWifiPasswordChangeResult(String requestId, boolean silentIfPending) {
        String finalStatus = "queued";
        String finalMessage = "Solicitacao recebida e em processamento.";

        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                ApiClient.ApiResponse statusResp = ApiClient.statusTrocaSenhaWifi(authToken, requestId);
                if (statusResp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                JSONObject json = statusResp.json == null ? new JSONObject() : statusResp.json;
                String status = firstNonBlank(json, "status");
                String message = firstNonBlank(json, "message", "detail", "error");
                boolean supportEscalated = json.optBoolean("support_escalated", false);
                if (!status.isEmpty()) finalStatus = status;
                if (!message.isEmpty()) finalMessage = message;

                final String loopStatus = finalStatus;
                final String loopMessage = finalMessage;
                final boolean loopSupportEscalated = supportEscalated;
                runOnUiThread(() -> {
                    wifiChangeRequestId = requestId;
                    wifiChangeStatus = loopStatus;
                    wifiChangeMessage = loopMessage;
                    wifiChangePending = !(loopStatus.equalsIgnoreCase("succeeded")
                            || loopStatus.equalsIgnoreCase("failed")
                            || loopStatus.equalsIgnoreCase("rejected"));
                    wifiChangeSupportEscalated = isSupportEscalation(loopStatus, loopMessage, loopSupportEscalated);
                    renderNetwork();
                    syncWifiChangeBackgroundWatcher();
                });

                if (status.equalsIgnoreCase("succeeded")
                        || status.equalsIgnoreCase("failed")
                        || status.equalsIgnoreCase("rejected")) {
                    break;
                }

                Thread.sleep(2500);
            } catch (Exception ignored) {
                break;
            }
        }

        final String statusLabel = finalStatus;
        final String messageLabel = finalMessage;
        runOnUiThread(() -> {
            boolean success = statusLabel.equalsIgnoreCase("succeeded");
            boolean failed = statusLabel.equalsIgnoreCase("failed") || statusLabel.equalsIgnoreCase("rejected");
            boolean pending = !success && !failed;
            wifiChangeRequestId = requestId;
            wifiChangeStatus = statusLabel;
            wifiChangeMessage = messageLabel;
            wifiChangePending = pending;
            wifiChangeSupportEscalated = isSupportEscalation(statusLabel, messageLabel, wifiChangeSupportEscalated);
            renderNetwork();
            syncWifiChangeBackgroundWatcher();
            if (success) {
                ensureWifiProfileLoaded(true);
            }
            if (pending && silentIfPending) {
                return;
            }
            String title = success ? "Senha alterada" : (failed ? "Falha na alteracao" : "Solicitacao registrada");
            String body;
            if (success) {
                body = messageLabel.isEmpty()
                        ? "A nova senha do Wi-Fi foi aplicada com sucesso."
                        : messageLabel;
            } else if (failed) {
                body = messageLabel.isEmpty()
                        ? "Nao foi possivel aplicar a nova senha no equipamento."
                        : messageLabel;
            } else {
                body = messageLabel.isEmpty()
                        ? "Sua solicitacao foi registrada. Aguarde alguns instantes e tente reconectar no Wi-Fi."
                        : messageLabel;
            }

            new MaterialAlertDialogBuilder(this)
                    .setTitle(title)
                    .setMessage(body)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void clearWifiChangeState() {
        wifiChangePending = false;
        wifiChangeSupportEscalated = false;
        wifiChangeRequestId = "";
        wifiChangeStatus = "";
        wifiChangeMessage = "";
        AppPrefs.clearWifiChangeWatchState(this);
        WifiChangeStatusWorker.cancelAll(this);
    }

    private void refreshWifiChangeStatusForSelectedContract(boolean silent) {
        final String contrato = selectedContrato == null ? "" : selectedContrato.trim();
        if (contrato.isEmpty() || authToken == null || authToken.trim().isEmpty()) {
            clearWifiChangeState();
            renderNetwork();
            syncWifiChangeBackgroundWatcher();
            return;
        }

        new Thread(() -> {
            try {
                ApiClient.ApiResponse resp = ApiClient.statusAtualTrocaSenhaWifi(authToken, contrato);
                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }
                if (!resp.isSuccessful()) return;

                JSONObject json = resp.json == null ? new JSONObject() : resp.json;
                boolean hasRequest = json.optBoolean("has_request", false);
                boolean pending = json.optBoolean("pending", false);
                String requestId = firstNonBlank(json, "request_id", "requestId", "id");
                String status = firstNonBlank(json, "status");
                String message = firstNonBlank(json, "message", "detail", "error");
                boolean supportEscalated = json.optBoolean("support_escalated", false);

                runOnUiThread(() -> {
                    if (!hasRequest) {
                        clearWifiChangeState();
                    } else {
                        wifiChangePending = pending;
                        wifiChangeRequestId = requestId;
                        wifiChangeStatus = status;
                        wifiChangeMessage = message;
                        wifiChangeSupportEscalated = isSupportEscalation(status, message, supportEscalated);
                    }
                    renderNetwork();
                    syncWifiChangeBackgroundWatcher();
                });

                if (!silent && pending && !message.isEmpty()) {
                    runOnUiThread(() -> showToast("Troca de Wi-Fi em andamento: " + message));
                }
            } catch (Exception ignored) {
            }
        }).start();
    }

    private void openSupportWhatsapp() {
        openSupportWhatsapp("solicitar suporte tecnico");
    }

    private void openSupportWhatsapp(String requestText) {
        String nome = clientProfile.nome == null || clientProfile.nome.trim().isEmpty()
                ? "Cliente"
                : clientProfile.nome.trim();
        String contrato = selectedContrato == null || selectedContrato.trim().isEmpty()
                ? ""
                : selectedContrato.trim();
        String request = requestText == null || requestText.trim().isEmpty()
                ? "solicitar suporte tecnico"
                : requestText.trim();

        StringBuilder message = new StringBuilder();
        message.append("Ola! Gostaria de ").append(request).append(".");
        message.append(" Meu nome e ").append(nome).append(".");
        if (!contrato.isEmpty()) {
            message.append(" Contrato: ").append(contrato).append(".");
        }
        message.append(" Podem me ajudar, por favor?");

        String url = "https://wa.me/" + SUPPORT_WHATSAPP_E164 + "?text=" + Uri.encode(message.toString());
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.setPackage("com.whatsapp");
        try {
            startActivity(intent);
        } catch (Exception ignored) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } catch (Exception ignored2) {
                showToast("Nao foi possivel abrir o WhatsApp.");
            }
        }
    }

    private void sendSupportChatMessage() {
        if (selectedContrato == null || selectedContrato.trim().isEmpty()) {
            showToast("Selecione um contrato antes de enviar.");
            return;
        }
        if (etSupportChatMessage == null) return;

        String message = etSupportChatMessage.getText() == null ? "" : etSupportChatMessage.getText().toString().trim();
        if (message.isEmpty()) {
            showToast("Digite sua mensagem.");
            return;
        }

        if (currentTabId == R.id.menu_suporte && supportSection == SupportSection.CHAT && !supportChatFullscreen) {
            enterSupportChatFullscreen();
        }

        if (btnSupportChatSend != null) {
            btnSupportChatSend.setEnabled(false);
        }

        new Thread(() -> {
            try {
                ApiClient.ApiResponse resp = ApiClient.chatSend(
                        authToken,
                        selectedContrato,
                        message,
                        clientProfile.nome
                );

                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }

                if (!resp.isSuccessful()) {
                    runOnUiThread(() -> showToast("Nao foi possivel enviar a mensagem."));
                    return;
                }

                JSONObject root = resp.json == null ? new JSONObject() : resp.json;
                updateSupportChatFromJson(root, false);

                runOnUiThread(() -> {
                    if (etSupportChatMessage != null) {
                        etSupportChatMessage.setText("");
                    }
                    renderSupport();
                });

                ApiClient.chatMarkRead(authToken, selectedContrato);
            } catch (Exception e) {
                runOnUiThread(() -> showToast("Falha ao enviar mensagem."));
            } finally {
                runOnUiThread(() -> {
                    if (btnSupportChatSend != null) {
                        btnSupportChatSend.setEnabled(true);
                    }
                });
            }
        }).start();
    }

    private void pollSupportChatUpdates() {
        if (supportSection != SupportSection.CHAT) return;
        if (currentTabId != R.id.menu_suporte) return;
        if (authToken == null || authToken.trim().isEmpty()) return;
        if (selectedContrato == null || selectedContrato.trim().isEmpty()) return;

        final long afterId = supportChatLastMessageId;
        new Thread(() -> {
            try {
                ApiClient.ApiResponse resp = ApiClient.chatMessages(authToken, selectedContrato, afterId, 80);
                if (resp.statusCode == 401) {
                    handleSessionExpiredFromWorker();
                    return;
                }
                if (!resp.isSuccessful()) return;

                updateSupportChatFromJson(resp.json, false);
                runOnUiThread(this::renderSupport);
                ApiClient.chatMarkRead(authToken, selectedContrato);
            } catch (Exception ignored) {
            }
        }).start();
    }

    private void startSupportChatPollingIfNeeded() {
        if (supportSection != SupportSection.CHAT || currentTabId != R.id.menu_suporte) return;
        supportChatHandler.removeCallbacks(supportChatPollRunnable);
        supportChatHandler.post(supportChatPollRunnable);
    }

    private void stopSupportChatPolling() {
        supportChatHandler.removeCallbacks(supportChatPollRunnable);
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
                .setPositiveButton("Enviar", (dialog, which) -> {
                    String category = categoryInput.getText().toString().trim();
                    String subject = subjectInput.getText().toString().trim();

                    if (category.isEmpty() || subject.isEmpty()) {
                        showToast("Preencha categoria e descricao.");
                        return;
                    }

                    showToast("Abertura de chamado ainda nao disponivel na API.");
                })
                .show();
    }

    private void logout() {
        btnLogout.setEnabled(false);

        new Thread(() -> {
            try {
                PushRegistrationHelper.unregisterBestEffort(this, authToken);
                ApiClient.logout(authToken);
            } catch (Exception ignored) {
            }

            runOnUiThread(() -> {
                WifiChangeStatusWorker.cancelAll(this);
                AppPrefs.clearSession(this);
                SessionMemory.clear();
                goToLogin();
            });
        }).start();
    }

    private void goToLogin() {
        stopSupportChatPolling();
        WifiChangeStatusWorker.cancelAll(this);
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void handleLaunchIntent(Intent intent) {
        if (intent == null) return;
        if (!intent.getBooleanExtra(EXTRA_OPEN_SUPPORT_CHAT, false)) return;

        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.menu_suporte);
        } else {
            renderTab(R.id.menu_suporte);
        }
        setSupportSection(SupportSection.CHAT);
        intent.removeExtra(EXTRA_OPEN_SUPPORT_CHAT);
    }

    private void renderTab(int itemId) {
        if (itemId != R.id.menu_suporte && supportChatFullscreen) {
            exitSupportChatFullscreen();
        }

        View previous = tabViewById(currentTabId);
        View target = tabViewById(itemId);
        currentTabId = itemId;

        if (previous != null && previous != target && previous.getVisibility() == View.VISIBLE) {
            previous.animate()
                    .alpha(0f)
                    .translationY(dp(10))
                    .setDuration(140)
                    .withEndAction(() -> previous.setVisibility(View.GONE))
                    .start();
        }

        if (target != null) {
            target.setVisibility(View.VISIBLE);
            target.setAlpha(0f);
            target.setTranslationY(dp(10));
            target.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(220)
                    .start();
        }

        if (homeTab != target && homeTab != previous) homeTab.setVisibility(View.GONE);
        if (financeTab != target && financeTab != previous) financeTab.setVisibility(View.GONE);
        if (internetTab != target && internetTab != previous) internetTab.setVisibility(View.GONE);
        if (supportTab != target && supportTab != previous) supportTab.setVisibility(View.GONE);
        if (profileTab != target && profileTab != previous) profileTab.setVisibility(View.GONE);

        if (itemId == R.id.menu_financeiro) {
            markFinanceOpenSignatureAsSeen();
        } else {
            updateFinanceBadgeState();
        }

        if (itemId == R.id.menu_suporte && supportSection == SupportSection.CHAT) {
            startSupportChatPollingIfNeeded();
        } else {
            stopSupportChatPolling();
        }

        if (itemId == R.id.menu_internet) {
            refreshWifiChangeStatusForSelectedContract(true);
            if (internetSection == InternetSection.WIFI) {
                boolean missingWifiProfile = (routerWifiSsid24 == null || routerWifiSsid24.trim().isEmpty())
                        && (routerWifiSsid5 == null || routerWifiSsid5.trim().isEmpty());
                ensureWifiProfileLoaded(missingWifiProfile);
                loadRouterConnectedDevices(routerConnectedDevices.isEmpty());
            }
        }
    }

    private View tabViewById(int itemId) {
        if (itemId == R.id.menu_inicio) return homeTab;
        if (itemId == R.id.menu_financeiro) return financeTab;
        if (itemId == R.id.menu_internet) return internetTab;
        if (itemId == R.id.menu_suporte) return supportTab;
        if (itemId == R.id.menu_perfil) return profileTab;
        return null;
    }

    private void markFinanceOpenSignatureAsSeen() {
        String currentSignature = buildOpenInvoicesSignature();
        AppPrefs.setFinanceOpenSignatureSeen(this, currentSignature);
        clearFinanceBadge();
    }

    private void updateFinanceBadgeState() {
        if (bottomNavigation == null) return;

        String currentSignature = buildOpenInvoicesSignature();
        String seenSignature = AppPrefs.getFinanceOpenSignatureSeen(this);

        if (currentTabId == R.id.menu_financeiro) {
            AppPrefs.setFinanceOpenSignatureSeen(this, currentSignature);
            clearFinanceBadge();
            return;
        }

        if (seenSignature.isEmpty()) {
            AppPrefs.setFinanceOpenSignatureSeen(this, currentSignature);
            clearFinanceBadge();
            return;
        }

        boolean hasNewOpenInvoice = !currentSignature.isEmpty() && !currentSignature.equals(seenSignature);
        if (hasNewOpenInvoice) {
            bottomNavigation.getOrCreateBadge(R.id.menu_financeiro).setVisible(true);
        } else {
            clearFinanceBadge();
        }
    }

    private void clearFinanceBadge() {
        if (bottomNavigation == null) return;
        bottomNavigation.removeBadge(R.id.menu_financeiro);
    }

    private String buildOpenInvoicesSignature() {
        List<String> tokens = new ArrayList<>();
        synchronized (invoices) {
            for (InvoiceItem invoice : invoices) {
                if (isInvoicePaid(invoice)) continue;

                String id = invoice.invoiceId == null ? "" : invoice.invoiceId.trim();
                if (id.isEmpty()) {
                    id = (invoice.month == null ? "" : invoice.month)
                            + "|" + (invoice.dueDate == null ? "" : invoice.dueDate)
                            + "|" + String.format(Locale.US, "%.2f", invoice.amount);
                }

                tokens.add(id);
            }
        }

        if (tokens.isEmpty()) return "";
        Collections.sort(tokens);
        return TextUtils.join(";", tokens);
    }

    private InvoiceItem currentInvoice() {
        synchronized (invoices) {
            for (InvoiceItem invoice : invoices) {
                if (!isInvoicePaid(invoice)) {
                    return invoice;
                }
            }
            return invoices.isEmpty() ? null : invoices.get(0);
        }
    }

    private JSONArray extractArray(JSONObject root, String... keys) {
        if (root == null) return null;

        for (String key : keys) {
            JSONArray arr = root.optJSONArray(key);
            if (arr != null) return arr;
        }

        JSONObject data = root.optJSONObject("data");
        if (data != null) {
            for (String key : keys) {
                JSONArray arr = data.optJSONArray(key);
                if (arr != null) return arr;
            }
        }

        return null;
    }

    private String firstNonBlank(JSONObject obj, String... keys) {
        if (obj == null) return "";
        for (String key : keys) {
            String value = obj.optString(key, "").trim();
            if (!value.isEmpty() && !"null".equalsIgnoreCase(value)) return value;
        }
        return "";
    }

    private JSONObject firstObject(JSONObject obj, String... keys) {
        if (obj == null) return null;
        for (String key : keys) {
            JSONObject nested = obj.optJSONObject(key);
            if (nested != null) return nested;
        }
        return null;
    }

    private String normalizeSupportSearch(String raw) {
        if (raw == null) return "";
        String normalized = Normalizer.normalize(raw, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase(Locale.ROOT)
                .trim();
        return normalized;
    }

    private boolean faqMatchesQuery(String pergunta, String resposta, String categoria, String normalizedQuery) {
        if (normalizedQuery == null || normalizedQuery.isEmpty()) return true;
        String haystack = (pergunta + " " + resposta + " " + categoria);
        return normalizeSupportSearch(haystack).contains(normalizedQuery);
    }

    private String normalizeInvoiceStatus(String raw, String dueDate) {
        return normalizeInvoiceStatus(raw, dueDate, "");
    }

    private String normalizeInvoiceStatus(String raw, String dueDate, String paidHint) {
        String joinedRaw = ((raw == null ? "" : raw) + " " + (paidHint == null ? "" : paidHint)).trim();
        String normalized = Normalizer.normalize(joinedRaw, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        String lower = normalized.toLowerCase(Locale.ROOT);

        if (lower.contains("nao pago")
                || lower.contains("não pago")
                || lower.contains("pendente")) {
            return isPastDue(dueDate) ? "Vencida" : "Aberta";
        }

        if ("1".equals(lower)
                || "true".equals(lower)
                || "sim".equals(lower)
                || lower.contains("paga")
                || lower.contains("pago")
                || lower.contains("paid")
                || lower.contains("quitad")
                || lower.contains("liquid")
                || lower.contains("baixad")
                || lower.contains("recebid")
                || lower.contains("compensad")) {
            return "Paga";
        }

        if (lower.contains("venc")) return "Vencida";
        if ("0".equals(lower)
                || "false".equals(lower)
                || "nao".equals(lower)
                || "não".equals(lower)
                || lower.contains("abert")
                || lower.contains("gerad")
                || lower.contains("a vencer")
                || lower.contains("em dia")) {
            return isPastDue(dueDate) ? "Vencida" : "Aberta";
        }

        if (isPastDue(dueDate)) return "Vencida";
        return "Aberta";
    }

    private void enterSupportChatFullscreen() {
        if (supportChatFullscreen) return;
        if (supportChatContent == null || supportChatFullscreenHost == null || supportChatFullscreenOverlay == null) return;
        if (currentTabId != R.id.menu_suporte || supportSection != SupportSection.CHAT) return;

        ViewParent parent = supportChatContent.getParent();
        if (!(parent instanceof ViewGroup)) return;

        supportChatOriginalParent = (ViewGroup) parent;
        supportChatOriginalIndex = supportChatOriginalParent.indexOfChild(supportChatContent);
        supportChatOriginalLayoutParams = supportChatContent.getLayoutParams();
        supportChatOriginalParent.removeView(supportChatContent);

        applySupportChatFullscreenUi(true);

        supportChatFullscreenHost.removeAllViews();
        supportChatFullscreenHost.addView(
                supportChatContent,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                )
        );

        supportChatFullscreenOverlay.setAlpha(0f);
        supportChatFullscreenOverlay.setVisibility(View.VISIBLE);
        ViewCompat.requestApplyInsets(supportChatFullscreenOverlay);
        supportChatFullscreenOverlay.animate().alpha(1f).setDuration(160L).start();
        if (bottomNavigation != null) {
            bottomNavigation.setVisibility(View.GONE);
        }

        supportChatFullscreen = true;
        scrollSupportChatToBottom();
    }

    private void exitSupportChatFullscreen() {
        if (!supportChatFullscreen) return;
        if (supportChatContent == null) return;

        ViewParent parent = supportChatContent.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(supportChatContent);
        }

        applySupportChatFullscreenUi(false);

        if (supportChatOriginalParent != null) {
            ViewGroup.LayoutParams lp = supportChatOriginalLayoutParams;
            if (lp == null) {
                lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
            }
            int insertAt = supportChatOriginalIndex;
            if (insertAt >= 0 && insertAt <= supportChatOriginalParent.getChildCount()) {
                supportChatOriginalParent.addView(supportChatContent, insertAt, lp);
            } else {
                supportChatOriginalParent.addView(supportChatContent, lp);
            }
        }

        if (supportChatFullscreenHost != null) {
            supportChatFullscreenHost.removeAllViews();
        }
        if (supportChatFullscreenOverlay != null) {
            supportChatFullscreenOverlay.setVisibility(View.GONE);
        }
        if (bottomNavigation != null) {
            bottomNavigation.setVisibility(View.VISIBLE);
        }

        supportChatFullscreen = false;
        supportChatOriginalParent = null;
        supportChatOriginalLayoutParams = null;
        supportChatOriginalIndex = -1;
    }

    private void applySupportChatFullscreenUi(boolean fullscreen) {
        if (tvSupportChatInlineTitle != null) {
            tvSupportChatInlineTitle.setVisibility(fullscreen ? View.GONE : View.VISIBLE);
        }
        if (supportChatCard != null) {
            ViewGroup.LayoutParams rawCard = supportChatCard.getLayoutParams();
            if (rawCard instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams cardParams = (LinearLayout.LayoutParams) rawCard;
                cardParams.height = fullscreen ? 0 : LinearLayout.LayoutParams.WRAP_CONTENT;
                cardParams.weight = fullscreen ? 1f : 0f;
                cardParams.topMargin = fullscreen ? 0 : dp(12);
                supportChatCard.setLayoutParams(cardParams);
            }
        }
        if (supportChatMessagesScroll != null) {
            ViewGroup.LayoutParams rawScroll = supportChatMessagesScroll.getLayoutParams();
            if (rawScroll instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams scrollParams = (LinearLayout.LayoutParams) rawScroll;
                scrollParams.height = fullscreen ? 0 : dp(520);
                scrollParams.weight = fullscreen ? 1f : 0f;
                scrollParams.topMargin = dp(10);
                supportChatMessagesScroll.setLayoutParams(scrollParams);
            } else if (rawScroll != null) {
                rawScroll.height = fullscreen ? ViewGroup.LayoutParams.MATCH_PARENT : dp(520);
                supportChatMessagesScroll.setLayoutParams(rawScroll);
            }
        }
    }

    private void setSupportSection(SupportSection section) {
        if (section == null) return;
        supportSection = section;
        updateSupportSectionUI();
        renderSupport();
        if (supportSection == SupportSection.CHAT && currentTabId == R.id.menu_suporte) {
            enterSupportChatFullscreen();
            startSupportChatPollingIfNeeded();
        } else {
            exitSupportChatFullscreen();
            stopSupportChatPolling();
        }
    }

    private void updateSupportSectionUI() {
        if (chipSupportTickets == null || chipSupportFaq == null || chipSupportChat == null) return;

        applySupportChipStyle(chipSupportTickets, supportSection == SupportSection.TICKETS);
        applySupportChipStyle(chipSupportFaq, supportSection == SupportSection.FAQ);
        applySupportChipStyle(chipSupportChat, supportSection == SupportSection.CHAT);

        if (supportTicketsContent != null) {
            supportTicketsContent.setVisibility(supportSection == SupportSection.TICKETS ? View.VISIBLE : View.GONE);
        }
        if (supportFaqContent != null) {
            supportFaqContent.setVisibility(supportSection == SupportSection.FAQ ? View.VISIBLE : View.GONE);
        }
        if (supportChatContent != null) {
            supportChatContent.setVisibility(supportSection == SupportSection.CHAT ? View.VISIBLE : View.GONE);
        }
        if (etSupportFaqSearch != null) {
            String currentText = etSupportFaqSearch.getText() == null ? "" : etSupportFaqSearch.getText().toString();
            if (!currentText.equals(supportFaqQuery)) {
                etSupportFaqSearch.setText(supportFaqQuery);
                etSupportFaqSearch.setSelection(etSupportFaqSearch.getText().length());
            }
        }

        if (tvSupportSectionTitle != null) {
            if (supportSection == SupportSection.TICKETS) {
                tvSupportSectionTitle.setText("Acompanhe seus chamados de suporte.");
            } else if (supportSection == SupportSection.FAQ) {
                tvSupportSectionTitle.setText("Encontre respostas rapidas para o app.");
            } else {
                tvSupportSectionTitle.setText("Converse com nossa equipe sem sair do app.");
            }
        }
    }

    private void applySupportChipStyle(TextView chip, boolean active) {
        chip.setBackgroundResource(active ? R.drawable.bg_button_primary : R.drawable.bg_surface_chip);
        int textColor = getColor(active ? android.R.color.white : R.color.vmx_text_secondary);
        chip.setTextColor(textColor);
        TextViewCompat.setCompoundDrawableTintList(chip, ColorStateList.valueOf(textColor));
    }

    private void setFinanceFilter(FinanceFilter filter) {
        financeFilter = filter;
        renderFinance();
    }

    private void updateFinanceFilterChips() {
        applyFinanceChipStyle(chipFinanceAll, financeFilter == FinanceFilter.ALL);
        applyFinanceChipStyle(chipFinanceOpen, financeFilter == FinanceFilter.OPEN);
        applyFinanceChipStyle(chipFinancePaid, financeFilter == FinanceFilter.PAID);
        applyFinanceChipStyle(chipFinanceOverdue, financeFilter == FinanceFilter.OVERDUE);
    }

    private void updateFinanceChipDots() {
        applyFinanceChipDot(chipFinanceAll, hasFinanceFilterUpdates(FinanceFilter.ALL));
        applyFinanceChipDot(chipFinanceOpen, hasFinanceFilterUpdates(FinanceFilter.OPEN));
        applyFinanceChipDot(chipFinancePaid, hasFinanceFilterUpdates(FinanceFilter.PAID));
        applyFinanceChipDot(chipFinanceOverdue, hasFinanceFilterUpdates(FinanceFilter.OVERDUE));
    }

    private void applyFinanceChipDot(TextView chip, boolean showDot) {
        int dotDrawable = showDot ? R.drawable.ic_dot_badge : 0;
        chip.setCompoundDrawablePadding(dp(4));
        int startDrawable = financeChipStartIcon(chip);
        chip.setCompoundDrawablesRelativeWithIntrinsicBounds(startDrawable, 0, dotDrawable, 0);
    }

    private void applyFinanceChipIcons() {
        setChipStartIcon(chipFinanceAll, R.drawable.ic_fa_list);
        setChipStartIcon(chipFinanceOpen, R.drawable.ic_fa_clock);
        setChipStartIcon(chipFinancePaid, R.drawable.ic_fa_circle_check);
        setChipStartIcon(chipFinanceOverdue, R.drawable.ic_fa_triangle_exclamation);
    }

    private void setChipStartIcon(TextView chip, int iconRes) {
        if (chip == null) return;
        chip.setCompoundDrawablePadding(dp(4));
        chip.setCompoundDrawablesRelativeWithIntrinsicBounds(iconRes, 0, 0, 0);
    }

    private int financeChipStartIcon(TextView chip) {
        if (chip == chipFinanceAll) return R.drawable.ic_fa_list;
        if (chip == chipFinanceOpen) return R.drawable.ic_fa_clock;
        if (chip == chipFinancePaid) return R.drawable.ic_fa_circle_check;
        if (chip == chipFinanceOverdue) return R.drawable.ic_fa_triangle_exclamation;
        return 0;
    }

    private boolean hasFinanceFilterUpdates(FinanceFilter filter) {
        String tabKey = financeFilterKey(filter);
        String currentSignature = buildFinanceFilterSignature(filter);
        String seenSignature = AppPrefs.getFinanceTabSignatureSeen(this, tabKey);
        boolean isCurrentVisibleFilter = currentTabId == R.id.menu_financeiro && financeFilter == filter;

        if (isCurrentVisibleFilter) {
            AppPrefs.setFinanceTabSignatureSeen(this, tabKey, currentSignature);
            return false;
        }

        if (seenSignature.isEmpty()) {
            AppPrefs.setFinanceTabSignatureSeen(this, tabKey, currentSignature);
            return false;
        }

        return !currentSignature.isEmpty() && !currentSignature.equals(seenSignature);
    }

    private String buildFinanceFilterSignature(FinanceFilter filter) {
        List<String> tokens = new ArrayList<>();
        synchronized (invoices) {
            for (InvoiceItem invoice : invoices) {
                if (!matchesFilterForSignature(invoice, filter)) continue;
                tokens.add(invoiceSignatureToken(invoice));
            }
        }

        if (tokens.isEmpty()) return "";
        Collections.sort(tokens);
        return TextUtils.join(";", tokens);
    }

    private boolean matchesFilterForSignature(InvoiceItem invoice, FinanceFilter filter) {
        switch (filter) {
            case OPEN:
                return !isInvoicePaid(invoice);
            case PAID:
                return isInvoicePaid(invoice);
            case OVERDUE:
                return isInvoiceOverdue(invoice);
            case ALL:
            default:
                return true;
        }
    }

    private String invoiceSignatureToken(InvoiceItem invoice) {
        String id = invoice.invoiceId == null ? "" : invoice.invoiceId.trim();
        if (id.isEmpty()) {
            id = (invoice.month == null ? "" : invoice.month)
                    + "|" + (invoice.dueDate == null ? "" : invoice.dueDate)
                    + "|" + String.format(Locale.US, "%.2f", invoice.amount);
        }
        String status = invoice.status == null ? "" : invoice.status.trim();
        return id + "|" + status;
    }

    private String financeFilterKey(FinanceFilter filter) {
        switch (filter) {
            case OPEN:
                return "open";
            case PAID:
                return "paid";
            case OVERDUE:
                return "overdue";
            case ALL:
            default:
                return "all";
        }
    }

    private void applyFinanceChipStyle(TextView chip, boolean active) {
        chip.setBackgroundResource(active ? R.drawable.bg_button_primary : R.drawable.bg_surface_chip);
        chip.setTextColor(getColor(active ? android.R.color.white : R.color.vmx_text_secondary));
    }

    private boolean matchesFinanceFilter(InvoiceItem invoice) {
        switch (financeFilter) {
            case OPEN:
                return !isInvoicePaid(invoice);
            case PAID:
                return isInvoicePaid(invoice);
            case OVERDUE:
                return isInvoiceOverdue(invoice);
            case ALL:
            default:
                return true;
        }
    }

    private boolean isInvoicePaid(InvoiceItem invoice) {
        if (invoice == null || invoice.status == null) return false;
        String normalized = Normalizer.normalize(invoice.status, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase(Locale.ROOT)
                .trim();
        return normalized.contains("paga")
                || normalized.contains("pago")
                || normalized.contains("quitad")
                || normalized.contains("liquid")
                || normalized.contains("baix")
                || normalized.equals("1")
                || normalized.equals("true")
                || normalized.equals("sim");
    }

    private boolean isInvoiceOverdue(InvoiceItem invoice) {
        if (invoice == null || isInvoicePaid(invoice)) return false;
        if (invoice.status != null && invoice.status.toLowerCase(Locale.ROOT).contains("venc")) return true;
        return isPastDue(invoice.dueDate);
    }

    private boolean isPastDue(String dueDate) {
        Date date = parseDate(dueDate);
        if (date == null) return false;

        Calendar due = Calendar.getInstance();
        due.setTime(date);
        due.set(Calendar.HOUR_OF_DAY, 0);
        due.set(Calendar.MINUTE, 0);
        due.set(Calendar.SECOND, 0);
        due.set(Calendar.MILLISECOND, 0);

        Calendar today = Calendar.getInstance();
        today.set(Calendar.HOUR_OF_DAY, 0);
        today.set(Calendar.MINUTE, 0);
        today.set(Calendar.SECOND, 0);
        today.set(Calendar.MILLISECOND, 0);

        return due.before(today);
    }

    private Date parseDate(String value) {
        if (value == null || value.trim().isEmpty()) return null;

        String[] patterns = {"yyyy-MM-dd", "dd/MM/yyyy"};
        for (String pattern : patterns) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.US);
                sdf.setLenient(false);
                return sdf.parse(value.trim());
            } catch (ParseException ignored) {
            }
        }
        return null;
    }

    private long invoiceSortTimestamp(InvoiceItem invoice) {
        if (invoice == null) return Long.MIN_VALUE;
        Date date = parseDate(invoice.dueDate);
        if (date == null) return Long.MIN_VALUE;
        return date.getTime();
    }

    private int invoicePriority(InvoiceItem invoice) {
        if (isInvoicePaid(invoice)) return 1;
        return 0;
    }

    private String formatDisplayDate(String rawDate) {
        if (rawDate == null || rawDate.trim().isEmpty()) return "--/--/----";
        Date parsed = parseDate(rawDate);
        if (parsed == null) return rawDate;
        SimpleDateFormat out = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        return out.format(parsed);
    }

    private String formatClientSince(String rawValue) {
        if (rawValue == null || rawValue.trim().isEmpty()) return "Nao informado";
        String raw = rawValue.trim();

        String[] patterns = {
                "dd/MM/yyyy HH:mm:ss",
                "dd/MM/yyyy",
                "yyyy-MM-dd'T'HH:mm:ss",
                "yyyy-MM-dd"
        };
        for (String pattern : patterns) {
            try {
                SimpleDateFormat in = new SimpleDateFormat(pattern, Locale.US);
                in.setLenient(false);
                Date parsed = in.parse(raw);
                if (parsed != null) {
                    return new SimpleDateFormat("dd/MM/yyyy", Locale.US).format(parsed);
                }
            } catch (Exception ignored) {
            }
        }
        return raw;
    }

    private long parseLongSafe(String raw) {
        if (raw == null) return 0L;
        String clean = raw.trim();
        if (clean.isEmpty()) return 0L;
        try {
            return Long.parseLong(clean);
        } catch (Exception ignored) {
            return 0L;
        }
    }

    private boolean safeEquals(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }

    private String formatSupportChatTimestamp(long timestamp) {
        if (timestamp <= 0L) return "";
        try {
            Date date = new Date(timestamp);
            return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
        } catch (Exception ignored) {
            return "";
        }
    }

    private String buildInvoiceTitle(InvoiceItem invoice) {
        if (invoice == null) return "Fatura";
        String number = invoice.faturaId == null ? "" : invoice.faturaId.trim();
        if (number.isEmpty()) {
            number = invoice.invoiceId == null ? "" : invoice.invoiceId.trim();
        }
        if (!number.isEmpty()) {
            return "Fatura nº " + number;
        }
        String month = invoice.month == null ? "" : invoice.month.trim();
        return month.isEmpty() ? "Fatura" : month;
    }

    private String buildFinanceListTitle(InvoiceItem invoice) {
        String month = invoice == null || invoice.month == null ? "" : invoice.month.trim();
        if (!month.isEmpty() && !"Fatura".equalsIgnoreCase(month)) {
            return month;
        }

        Date parsed = parseDate(invoice == null ? "" : invoice.dueDate);
        if (parsed == null) return buildInvoiceTitle(invoice);

        SimpleDateFormat out = new SimpleDateFormat("MMMM yyyy", new Locale("pt", "BR"));
        String value = out.format(parsed);
        if (value.isEmpty()) return buildInvoiceTitle(invoice);
        return value.substring(0, 1).toUpperCase(new Locale("pt", "BR")) + value.substring(1);
    }

    private String prettyStatusLabel(InvoiceItem invoice) {
        if (invoice == null || invoice.status == null || invoice.status.trim().isEmpty()) return "Aberta";
        if (isInvoicePaid(invoice)) return "Paga";
        if (isInvoiceOverdue(invoice)) return "Vencida";
        return "Aberta";
    }

    private String supportStatusLabel(String rawStatus) {
        String value = rawStatus == null ? "" : rawStatus.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) return "Aberto";
        if (value.contains("resol") || value.contains("fech") || value.contains("finaliz") || value.contains("conclu")) {
            return "Resolvido";
        }
        if (value.contains("andamento") || value.contains("analis") || value.contains("pend")) {
            return "Em andamento";
        }
        if (value.contains("abert") || value.contains("novo")) return "Aberto";
        return titleCaseWords(rawStatus);
    }

    private int supportStatusColor(String label) {
        String value = label == null ? "" : label.trim().toLowerCase(Locale.ROOT);
        if (value.contains("resol")) return R.color.vmx_success;
        if (value.contains("andamento")) return R.color.vmx_warning;
        if (value.contains("abert")) return R.color.vmx_primary;
        return R.color.vmx_text_secondary;
    }

    private int statusChipBackground(InvoiceItem invoice) {
        if (isInvoicePaid(invoice)) return R.drawable.bg_status_paid;
        if (isInvoiceOverdue(invoice)) return R.drawable.bg_status_overdue;
        return R.drawable.bg_status_open;
    }

    private double parseMoney(String raw) {
        if (raw == null || raw.trim().isEmpty()) return 0.0;

        String normalized = raw
                .replace("R$", "")
                .replaceAll("\\s+", "")
                .replaceAll("[^0-9,.-]", "");

        int lastComma = normalized.lastIndexOf(',');
        int lastDot = normalized.lastIndexOf('.');

        if (lastComma >= 0 && lastDot >= 0) {
            if (lastComma > lastDot) {
                normalized = normalized.replace(".", "");
                normalized = normalized.replace(',', '.');
            } else {
                normalized = normalized.replace(",", "");
            }
        } else if (lastComma >= 0) {
            normalized = normalized.replace(',', '.');
        } else if (lastDot >= 0) {
            int firstDot = normalized.indexOf('.');
            if (firstDot != lastDot) {
                normalized = normalized.replace(".", "");
            }
        }

        try {
            return Double.parseDouble(normalized);
        } catch (Exception ignored) {
            return 0.0;
        }
    }

    private int parseIntOrDefault(String raw, int fallback) {
        if (raw == null || raw.trim().isEmpty()) return fallback;
        String digits = raw.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return fallback;
        try {
            return Integer.parseInt(digits);
        } catch (Exception ignored) {
            return fallback;
        }
    }

    private String firstName(String fullName) {
        if (fullName == null) return "Cliente";
        String trimmed = fullName.trim();
        if (trimmed.isEmpty()) return "Cliente";
        String[] parts = trimmed.split("\\s+");
        return parts.length > 0 ? parts[0] : trimmed;
    }

    private String initialLetter(String text) {
        if (text == null) return "C";
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return "C";
        return trimmed.substring(0, 1).toUpperCase(Locale.ROOT);
    }

    private String greetingByHour() {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        if (hour < 12) return "Bom dia,";
        if (hour < 18) return "Boa tarde,";
        return "Boa noite,";
    }

    private String formatCurrency(double value) {
        return String.format(Locale.US, "R$ %.2f", value).replace('.', ',');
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

    private String readApiMessage(ApiClient.ApiResponse response, String fallback) {
        if (response == null || response.json == null) return fallback;
        String message = response.json.optString("message", "").trim();
        if (!message.isEmpty()) return message;
        String error = response.json.optString("error", "").trim();
        if (!error.isEmpty()) return error.replace('_', ' ');
        return fallback;
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(STATE_DATA_LOADED, hasLoadedData);
        outState.putInt(STATE_SELECTED_TAB, currentTabId);
        outState.putString(STATE_FINANCE_FILTER, financeFilter.name());
        outState.putString(STATE_SUPPORT_SECTION, supportSection.name());
        outState.putString(STATE_SUPPORT_FAQ_QUERY, supportFaqQuery);
        outState.putString(STATE_SELECTED_CONTRATO, selectedContrato);
        outState.putBoolean(STATE_CONTRATO_CHOSEN_SESSION, hasChosenContratoThisSession);
        outState.putString(STATE_CURRENT_PIX, currentPixCode);
        outState.putString(STATE_CURRENT_BOLETO, currentBoletoUrl);
        outState.putString(STATE_HOME_CONTRACT_STATUS, homeContractStatus);
        outState.putString(STATE_HOME_CONTRACT_STATUS_DISPLAY, homeContractStatusDisplayRaw);
        outState.putString(STATE_HOME_CONTRACT_STATUS_CODE, homeContractStatusCode);
        outState.putString(STATE_HOME_CONTRACT_STATUS_REASON, homeContractStatusReason);
        outState.putBoolean(STATE_HOME_USAGE_AVAILABLE, homeUsageAvailable);
        outState.putDouble(STATE_HOME_USAGE_TOTAL_GB, homeUsageTotalGb);
        outState.putDouble(STATE_HOME_USAGE_DOWNLOAD_GB, homeUsageDownloadGb);
        outState.putDouble(STATE_HOME_USAGE_UPLOAD_GB, homeUsageUploadGb);
        outState.putDouble(STATE_HOME_USAGE_QUOTA_GB, homeUsageQuotaGb);
        outState.putInt(STATE_HOME_USAGE_PERCENT, homeUsagePercent);
        outState.putString(STATE_HOME_USAGE_PERIOD, homeUsagePeriod);
        outState.putString(STATE_HOME_USAGE_UPDATED_AT, homeUsageUpdatedAt);
        outState.putInt(STATE_PROMESSA_PAGAMENTO_MES, promessaPagamentoMesCount);
        outState.putString(STATE_PLAN_NAME, internetPlanName);
        outState.putString(STATE_INTERNET_ADDRESS, internetAddress);
        outState.putString(STATE_INTERNET_DIAGNOSTIC_SUMMARY, internetDiagnosticSummary);
        outState.putString(STATE_INTERNET_DIAGNOSTIC_CODE, internetDiagnosticCode);
        outState.putInt(STATE_INTERNET_DEVICES_ESTIMATE, internetDevicesEstimate);
        outState.putLong(STATE_INTERNET_DEVICES_SCAN_AT, internetDevicesLastScanAt);
        outState.putInt(STATE_SPEED, speedMbps);
        outState.putInt(STATE_SPEED_UP, uploadMbps);
        outState.putInt(STATE_LATENCY, latencyMs);
        outState.putString(STATE_QUALITY, quality);
        outState.putString(STATE_INTERNET_SECTION, internetSection.name());
        outState.putString(STATE_WIFI, wifiInfo);
        outState.putString(STATE_WIFI_SSID_24, routerWifiSsid24);
        outState.putString(STATE_WIFI_SSID_5, routerWifiSsid5);
        outState.putString(STATE_WIFI_MODE_CURRENT, routerWifiModeCurrent);
        outState.putString(STATE_WIFI_CONNECTED_DEVICES_JSON, serializeRouterConnectedDevices(routerConnectedDevices));
        outState.putString(STATE_WIFI_CONNECTED_DEVICES_UPDATED_AT, routerConnectedDevicesUpdatedAt);
        outState.putString(STATE_WIFI_CONNECTED_DEVICES_LOADED_CONTRATO, routerConnectedDevicesLoadedContrato);
        outState.putString(STATE_WIFI_PROFILE_LOADED_CONTRATO, wifiProfileLoadedContrato);
        outState.putString(STATE_WIFI_CHANGE_REQUEST_ID, wifiChangeRequestId);
        outState.putBoolean(STATE_WIFI_CHANGE_PENDING, wifiChangePending);
        outState.putBoolean(STATE_WIFI_CHANGE_SUPPORT_ESCALATED, wifiChangeSupportEscalated);
        outState.putString(STATE_WIFI_CHANGE_STATUS, wifiChangeStatus);
        outState.putString(STATE_WIFI_CHANGE_MESSAGE, wifiChangeMessage);
        outState.putBoolean(STATE_EQUIPMENT_ONLINE, equipmentOnline);
        outState.putBoolean(STATE_PPPOE_STATUS_KNOWN, pppoeStatusKnown);
        outState.putString(STATE_INVOICES_JSON, serializeInvoices());
        outState.putString(STATE_TICKETS_JSON, serializeTickets());
        outState.putString(STATE_FAQS_JSON, serializeFaqs());
        outState.putString(STATE_HOME_NOTICES_JSON, serializeHomeNotices());
        outState.putString(STATE_SUPPORT_CHAT_JSON, serializeSupportChatMessages());
        outState.putLong(STATE_SUPPORT_CHAT_LAST_ID, supportChatLastMessageId);
        outState.putBoolean(STATE_SUPPORT_CHAT_SESSION_ACTIVE, supportChatSessionActive);
        outState.putString(STATE_SUPPORT_CHAT_PROTOCOL, supportChatProtocol);
        outState.putString(STATE_PROFILE_NOME, clientProfile.nome);
        outState.putString(STATE_PROFILE_CPF, clientProfile.cpfCnpj);
        outState.putString(STATE_PROFILE_EMAIL, clientProfile.email);
        outState.putString(STATE_PROFILE_TELEFONE, clientProfile.telefone);
        outState.putString(STATE_PROFILE_ENDERECO, clientProfile.endereco);
        outState.putString(STATE_PROFILE_SINCE, clientProfile.since);
    }

    private boolean restoreUiState(Bundle state) {
        if (state == null || !state.getBoolean(STATE_DATA_LOADED, false)) {
            return false;
        }

        hasLoadedData = true;
        currentTabId = state.getInt(STATE_SELECTED_TAB, R.id.menu_inicio);

        String filter = state.getString(STATE_FINANCE_FILTER, FinanceFilter.ALL.name());
        try {
            financeFilter = FinanceFilter.valueOf(filter);
        } catch (Exception ignored) {
            financeFilter = FinanceFilter.ALL;
        }

        String supportFilter = state.getString(STATE_SUPPORT_SECTION, SupportSection.TICKETS.name());
        try {
            supportSection = SupportSection.valueOf(supportFilter);
        } catch (Exception ignored) {
            supportSection = SupportSection.TICKETS;
        }
        supportFaqQuery = state.getString(STATE_SUPPORT_FAQ_QUERY, "");

        selectedContrato = state.getString(STATE_SELECTED_CONTRATO, "");
        hasChosenContratoThisSession = state.getBoolean(STATE_CONTRATO_CHOSEN_SESSION, false);
        currentPixCode = state.getString(STATE_CURRENT_PIX, "");
        currentBoletoUrl = state.getString(STATE_CURRENT_BOLETO, "");
        homeContractStatus = state.getString(STATE_HOME_CONTRACT_STATUS, "Indisponivel");
        homeContractStatusDisplayRaw = state.getString(STATE_HOME_CONTRACT_STATUS_DISPLAY, "");
        homeContractStatusCode = state.getString(STATE_HOME_CONTRACT_STATUS_CODE, "");
        homeContractStatusReason = state.getString(STATE_HOME_CONTRACT_STATUS_REASON, "");
        homeUsageAvailable = state.getBoolean(STATE_HOME_USAGE_AVAILABLE, false);
        homeUsageTotalGb = state.getDouble(STATE_HOME_USAGE_TOTAL_GB, 0.0);
        homeUsageDownloadGb = state.getDouble(STATE_HOME_USAGE_DOWNLOAD_GB, 0.0);
        homeUsageUploadGb = state.getDouble(STATE_HOME_USAGE_UPLOAD_GB, 0.0);
        homeUsageQuotaGb = state.getDouble(STATE_HOME_USAGE_QUOTA_GB, 0.0);
        homeUsagePercent = state.getInt(STATE_HOME_USAGE_PERCENT, -1);
        homeUsagePeriod = state.getString(STATE_HOME_USAGE_PERIOD, "");
        homeUsageUpdatedAt = state.getString(STATE_HOME_USAGE_UPDATED_AT, "");
        promessaPagamentoMesCount = Math.max(0, state.getInt(STATE_PROMESSA_PAGAMENTO_MES, 0));
        internetPlanName = state.getString(STATE_PLAN_NAME, "Plano nao informado");
        internetAddress = state.getString(STATE_INTERNET_ADDRESS, "-");
        internetDiagnosticSummary = state.getString(STATE_INTERNET_DIAGNOSTIC_SUMMARY, "");
        internetDiagnosticCode = state.getString(STATE_INTERNET_DIAGNOSTIC_CODE, "");
        internetDevicesEstimate = state.getInt(STATE_INTERNET_DEVICES_ESTIMATE, -1);
        internetDevicesLastScanAt = state.getLong(STATE_INTERNET_DEVICES_SCAN_AT, 0L);
        speedMbps = state.getInt(STATE_SPEED, 0);
        uploadMbps = state.getInt(STATE_SPEED_UP, 0);
        latencyMs = state.getInt(STATE_LATENCY, 0);
        quality = state.getString(STATE_QUALITY, "N/D");
        try {
            internetSection = InternetSection.valueOf(state.getString(STATE_INTERNET_SECTION, InternetSection.OVERVIEW.name()));
        } catch (Exception ignored) {
            internetSection = InternetSection.OVERVIEW;
        }
        wifiInfo = state.getString(STATE_WIFI, "SSID: N/D | Canal: N/D");
        routerWifiSsid24 = state.getString(STATE_WIFI_SSID_24, "");
        routerWifiSsid5 = state.getString(STATE_WIFI_SSID_5, "");
        routerWifiModeCurrent = state.getString(STATE_WIFI_MODE_CURRENT, "single");
        restoreRouterConnectedDevices(state.getString(STATE_WIFI_CONNECTED_DEVICES_JSON, "[]"));
        routerConnectedDevicesUpdatedAt = state.getString(STATE_WIFI_CONNECTED_DEVICES_UPDATED_AT, "");
        routerConnectedDevicesLoadedContrato = state.getString(STATE_WIFI_CONNECTED_DEVICES_LOADED_CONTRATO, "");
        // Forca nova consulta de perfil Wi-Fi apos restaurar a Activity.
        wifiProfileLoadedContrato = "";
        routerWifiPassword24 = "";
        routerWifiPassword5 = "";
        wifiChangeRequestId = state.getString(STATE_WIFI_CHANGE_REQUEST_ID, "");
        wifiChangePending = state.getBoolean(STATE_WIFI_CHANGE_PENDING, false);
        wifiChangeSupportEscalated = state.getBoolean(STATE_WIFI_CHANGE_SUPPORT_ESCALATED, false);
        wifiChangeStatus = state.getString(STATE_WIFI_CHANGE_STATUS, "");
        wifiChangeMessage = state.getString(STATE_WIFI_CHANGE_MESSAGE, "");
        equipmentOnline = state.getBoolean(STATE_EQUIPMENT_ONLINE, true);
        pppoeStatusKnown = state.getBoolean(STATE_PPPOE_STATUS_KNOWN, false);

        clientProfile.nome = state.getString(STATE_PROFILE_NOME, "Cliente");
        clientProfile.cpfCnpj = state.getString(STATE_PROFILE_CPF, "");
        clientProfile.email = state.getString(STATE_PROFILE_EMAIL, "");
        clientProfile.telefone = state.getString(STATE_PROFILE_TELEFONE, "");
        clientProfile.endereco = state.getString(STATE_PROFILE_ENDERECO, "");
        clientProfile.since = state.getString(STATE_PROFILE_SINCE, "");

        restoreInvoices(state.getString(STATE_INVOICES_JSON, "[]"));
        restoreTickets(state.getString(STATE_TICKETS_JSON, "[]"));
        restoreFaqs(state.getString(STATE_FAQS_JSON, "[]"));
        restoreHomeNotices(state.getString(STATE_HOME_NOTICES_JSON, "[]"));
        restoreSupportChatMessages(state.getString(STATE_SUPPORT_CHAT_JSON, "[]"));
        supportChatLastMessageId = state.getLong(STATE_SUPPORT_CHAT_LAST_ID, supportChatLastMessageId);
        supportChatSessionActive = state.getBoolean(STATE_SUPPORT_CHAT_SESSION_ACTIVE, true);
        supportChatProtocol = state.getString(STATE_SUPPORT_CHAT_PROTOCOL, "");
        return true;
    }

    private boolean isWifiChangeCardLocked() {
        if (wifiChangePending) return true;
        return shouldLockBySupport(wifiChangeStatus, wifiChangeMessage, wifiChangeSupportEscalated);
    }

    private boolean shouldLockBySupport(String statusRaw, String messageRaw, boolean supportEscalatedFlag) {
        String status = statusRaw == null ? "" : statusRaw.trim().toLowerCase(Locale.ROOT);
        if ("succeeded".equals(status) || "rejected".equals(status)) return false;
        if ("queued".equals(status) || "running".equals(status)) return true;
        if ("failed".equals(status)) {
            return isSupportEscalation(statusRaw, messageRaw, supportEscalatedFlag);
        }
        return false;
    }

    private boolean isSupportEscalation(String statusRaw, String messageRaw, boolean supportEscalatedFlag) {
        if (supportEscalatedFlag) return true;
        String status = statusRaw == null ? "" : statusRaw.trim().toLowerCase(Locale.ROOT);
        if (!"failed".equals(status)) return false;
        String msg = messageRaw == null ? "" : messageRaw.trim().toLowerCase(Locale.ROOT);
        return msg.contains("suporte")
                || msg.contains("manual")
                || msg.contains("nao foi possivel realizar a alteracao automaticamente");
    }

    private String serializeInvoices() {
        JSONArray arr = new JSONArray();
        synchronized (invoices) {
            for (InvoiceItem inv : invoices) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("invoiceId", inv.invoiceId);
                    obj.put("faturaId", inv.faturaId);
                    obj.put("month", inv.month);
                    obj.put("dueDate", inv.dueDate);
                    obj.put("amount", inv.amount);
                    obj.put("status", inv.status);
                    obj.put("pixCode", inv.pixCode);
                    obj.put("barCode", inv.barCode);
                    obj.put("boletoUrl", inv.boletoUrl);
                } catch (Exception ignored) {
                }
                arr.put(obj);
            }
        }
        return arr.toString();
    }

    private void restoreInvoices(String raw) {
        List<InvoiceItem> restored = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;
                InvoiceItem inv = new InvoiceItem();
                inv.invoiceId = obj.optString("invoiceId", "");
                inv.faturaId = obj.optString("faturaId", "");
                inv.month = obj.optString("month", "Fatura");
                inv.dueDate = obj.optString("dueDate", "--/--/----");
                inv.amount = obj.optDouble("amount", 0.0);
                inv.status = obj.optString("status", "Aberta");
                inv.pixCode = obj.optString("pixCode", "");
                inv.barCode = obj.optString("barCode", "");
                inv.boletoUrl = obj.optString("boletoUrl", "");
                if (inv.faturaId.isEmpty()) inv.faturaId = inv.invoiceId;
                restored.add(inv);
            }
        } catch (Exception ignored) {
        }

        synchronized (invoices) {
            invoices.clear();
            invoices.addAll(restored);
        }
    }

    private String serializeTickets() {
        JSONArray arr = new JSONArray();
        synchronized (tickets) {
            for (TicketItem t : tickets) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("protocol", t.protocol);
                    obj.put("category", t.category);
                    obj.put("date", t.date);
                    obj.put("subject", t.subject);
                    obj.put("status", t.status);
                } catch (Exception ignored) {
                }
                arr.put(obj);
            }
        }
        return arr.toString();
    }

    private void restoreTickets(String raw) {
        List<TicketItem> restored = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;
                TicketItem t = new TicketItem();
                t.protocol = obj.optString("protocol", "-");
                t.category = obj.optString("category", "Suporte");
                t.date = obj.optString("date", "");
                t.subject = obj.optString("subject", "Chamado");
                t.status = obj.optString("status", "Aberto");
                restored.add(t);
            }
        } catch (Exception ignored) {
        }

        synchronized (tickets) {
            tickets.clear();
            tickets.addAll(restored);
        }
    }

    private String serializeFaqs() {
        JSONArray arr = new JSONArray();
        synchronized (faqs) {
            for (FaqItem faq : faqs) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("pergunta", faq.pergunta);
                    obj.put("resposta", faq.resposta);
                    obj.put("categoria", faq.categoria);
                } catch (Exception ignored) {
                }
                arr.put(obj);
            }
        }
        return arr.toString();
    }

    private void restoreFaqs(String raw) {
        List<FaqItem> restored = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;

                String pergunta = obj.optString("pergunta", "").trim();
                String resposta = obj.optString("resposta", "").trim();
                if (pergunta.isEmpty() || resposta.isEmpty()) continue;

                FaqItem faq = new FaqItem();
                faq.pergunta = pergunta;
                faq.resposta = resposta;
                faq.categoria = obj.optString("categoria", "");
                restored.add(faq);
            }
        } catch (Exception ignored) {
        }

        synchronized (faqs) {
            faqs.clear();
            faqs.addAll(restored);
        }
    }

    private String serializeHomeNotices() {
        JSONArray arr = new JSONArray();
        synchronized (homeNotices) {
            for (HomeNoticeItem item : homeNotices) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("tipo", item.tipo);
                    obj.put("titulo", item.titulo);
                    obj.put("descricao", item.descricao);
                } catch (Exception ignored) {
                }
                arr.put(obj);
            }
        }
        return arr.toString();
    }

    private void restoreHomeNotices(String raw) {
        List<HomeNoticeItem> restored = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;

                String titulo = obj.optString("titulo", "").trim();
                String descricao = obj.optString("descricao", "").trim();
                if (titulo.isEmpty() && descricao.isEmpty()) continue;

                HomeNoticeItem item = new HomeNoticeItem();
                item.tipo = obj.optString("tipo", "");
                item.titulo = titulo;
                item.descricao = descricao;
                restored.add(item);
                if (restored.size() >= 2) break;
            }
        } catch (Exception ignored) {
        }

        synchronized (homeNotices) {
            homeNotices.clear();
            homeNotices.addAll(restored);
        }
    }

    private String serializeSupportChatMessages() {
        JSONArray arr = new JSONArray();
        synchronized (supportChatMessages) {
            for (SupportChatMessageItem msg : supportChatMessages) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("id", msg.id);
                    obj.put("from", msg.from);
                    obj.put("body", msg.body);
                    obj.put("media_url", msg.mediaUrl);
                    obj.put("media_name", msg.mediaName);
                    obj.put("media_type", msg.mediaType);
                    obj.put("media_size", msg.mediaSize);
                    obj.put("timestamp", msg.timestamp);
                } catch (Exception ignored) {
                }
                arr.put(obj);
            }
        }
        return arr.toString();
    }

    private void restoreSupportChatMessages(String raw) {
        List<SupportChatMessageItem> restored = new ArrayList<>();
        long lastId = 0L;
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj == null) continue;

                String body = obj.optString("body", "").trim();
                String mediaUrl = obj.optString("media_url", "").trim();
                if (body.isEmpty() && mediaUrl.isEmpty()) continue;

                SupportChatMessageItem item = new SupportChatMessageItem();
                item.id = obj.optLong("id", 0L);
                item.from = obj.optString("from", "client");
                item.body = body;
                item.mediaUrl = mediaUrl;
                item.mediaName = obj.optString("media_name", "");
                item.mediaType = obj.optString("media_type", "");
                item.mediaSize = obj.optLong("media_size", 0L);
                item.timestamp = obj.optLong("timestamp", 0L);
                if (item.timestamp <= 0L) item.timestamp = System.currentTimeMillis();
                if (item.id > lastId) lastId = item.id;
                restored.add(item);
            }
        } catch (Exception ignored) {
        }

        synchronized (supportChatMessages) {
            supportChatMessages.clear();
            supportChatMessages.addAll(restored);
        }
        if (lastId > supportChatLastMessageId) {
            supportChatLastMessageId = lastId;
        }
    }
}
