package com.example.vmaxnet;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public final class ApiClient {
    private static final String BASE_URL = "https://vmaxchat.vmaxnetfibra.com.br/api/mobile/v1";
    private static final String PUBLIC_BASE_URL = "https://vmaxchat.vmaxnetfibra.com.br";
    private static final int CONNECT_TIMEOUT_MS = 10000;
    private static final int READ_TIMEOUT_MS = 20000;

    private ApiClient() {
    }

    public static class ApiResponse {
        public final int statusCode;
        public final JSONObject json;
        public final String rawBody;

        ApiResponse(int statusCode, JSONObject json, String rawBody) {
            this.statusCode = statusCode;
            this.json = json;
            this.rawBody = rawBody;
        }

        public boolean isSuccessful() {
            return statusCode >= 200 && statusCode < 300;
        }
    }

    public static ApiResponse login(String cpfCnpj, String senha) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("cpfcnpj", cpfCnpj);
        body.put("senha", senha);
        return request(
                "POST",
                "/auth/login",
                null,
                body
        );
    }

    public static ApiResponse logout(String token) throws IOException {
        return request("DELETE", "/auth/logout", token, null);
    }

    public static ApiResponse setupAppPassword(String token, String novaSenha, String confirmacaoSenha) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("nova_senha", novaSenha);
        body.put("confirmacao_senha", confirmacaoSenha);
        return request("POST", "/auth/app_password", token, body);
    }

    public static ApiResponse changeAppPassword(String token, String senhaAtual, String novaSenha, String confirmacaoSenha) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("senha_atual", senhaAtual);
        body.put("nova_senha", novaSenha);
        body.put("confirmacao_senha", confirmacaoSenha);
        return request("POST", "/auth/app_password/change", token, body);
    }

    public static ApiResponse passwordRecoveryLookup(String cpfCnpj) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("cpfcnpj", cpfCnpj == null ? "" : cpfCnpj.trim());
        return request("POST", "/auth/password_recovery/lookup", null, body);
    }

    public static ApiResponse passwordRecoverySend(String cpfCnpj, String channel) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("cpfcnpj", cpfCnpj == null ? "" : cpfCnpj.trim());
        body.put("channel", channel == null ? "" : channel.trim());
        return request("POST", "/auth/password_recovery/send", null, body);
    }

    public static ApiResponse supportAccessRequest(String nome, String telefone, String whatsapp, String endereco, String cpfCnpjHint) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("nome", nome);
        body.put("telefone", telefone);
        body.put("whatsapp", whatsapp);
        body.put("endereco", endereco);
        if (cpfCnpjHint != null && !cpfCnpjHint.trim().isEmpty()) {
            body.put("cpfcnpj_hint", cpfCnpjHint.trim());
        }
        return request("POST", "/support/access_request", null, body);
    }

    public static ApiResponse contratos(String token) throws IOException {
        return request("GET", "/central/contratos", token, null);
    }

    public static ApiResponse consultaCliente(String token) throws IOException {
        return consultaCliente(token, false);
    }

    public static ApiResponse consultaCliente(String token, boolean forceRefresh) throws IOException {
        String path = "/central/consulta_cliente";
        if (forceRefresh) {
            path += "?refresh=1";
        }
        return request("GET", path, token, null);
    }

    public static ApiResponse titulos(String token, String contrato) throws IOException {
        return request("GET", "/central/titulos?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse historicoFaturas(String token, String contrato) throws IOException {
        return request("GET", "/central/historico_faturas?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse chamados(String token, String contrato) throws IOException {
        return request("GET", "/central/chamados?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse verificaAcesso(String token, String contrato) throws IOException {
        return request("GET", "/central/verifica_acesso?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse diagnosticoRede(String token, String contrato) throws IOException {
        return request("GET", "/central/diagnostico?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse equipamentoIp(String token, String contrato) throws IOException {
        return request("GET", "/central/equipamento_ip?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse wifiPerfil(String token, String contrato) throws IOException {
        return wifiPerfil(token, contrato, false);
    }

    public static ApiResponse wifiPerfil(String token, String contrato, boolean refresh) throws IOException {
        String path = "/central/wifi/perfil?contrato=" + encode(contrato);
        if (refresh) {
            path += "&refresh=1";
        }
        return request("GET", path, token, null);
    }

    public static ApiResponse wifiDispositivos(String token, String contrato) throws IOException {
        return wifiDispositivos(token, contrato, true);
    }

    public static ApiResponse wifiDispositivos(String token, String contrato, boolean refresh) throws IOException {
        String path = "/central/wifi/dispositivos?contrato=" + encode(contrato);
        if (refresh) {
            path += "&refresh=1";
        }
        return request("GET", path, token, null);
    }

    public static ApiResponse solicitarTrocaSenhaWifi(String token, String contrato, String novaSenha, String ssid) throws IOException {
        return solicitarTrocaSenhaWifi(
                token,
                contrato,
                "single",
                ssid,
                novaSenha,
                null,
                null,
                null,
                null
        );
    }

    public static ApiResponse solicitarTrocaSenhaWifi(
            String token,
            String contrato,
            String modo,
            String ssid,
            String novaSenha,
            String ssid24,
            String senha24,
            String ssid5,
            String senha5
    ) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato);
        putIfPresent(body, "modo", modo);
        putIfPresent(body, "ssid", ssid);
        putIfPresent(body, "nova_senha", novaSenha);
        putIfPresent(body, "ssid_24", ssid24);
        putIfPresent(body, "nova_senha_24", senha24);
        putIfPresent(body, "ssid_5", ssid5);
        putIfPresent(body, "nova_senha_5", senha5);
        return request("POST", "/central/wifi/trocar_senha", token, body);
    }

    public static ApiResponse statusTrocaSenhaWifi(String token, String requestId) throws IOException {
        return request("GET", "/central/wifi/trocar_senha/" + encode(requestId), token, null);
    }

    public static ApiResponse statusAtualTrocaSenhaWifi(String token, String contrato) throws IOException {
        return request("GET", "/central/wifi/trocar_senha?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse promessaPagamento(String token, String contrato) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato);
        return request("POST", "/central/promessapagamento", token, body);
    }

    public static ApiResponse promessaPagamento(String token, String contrato, String dataPromessa) throws IOException {
        return promessaPagamento(token, contrato);
    }

    public static ApiResponse faqs(String token) throws IOException {
        return request("GET", "/app/faqs", token, null);
    }

    public static ApiResponse notices(String token) throws IOException {
        return request("GET", "/app/notices", token, null);
    }

    public static ApiResponse registerPushToken(
            String token,
            String contrato,
            String pushToken,
            String deviceId,
            String appVersion
    ) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato);
        body.put("push_token", pushToken);
        body.put("platform", "android");
        if (deviceId != null && !deviceId.trim().isEmpty()) body.put("device_id", deviceId.trim());
        if (appVersion != null && !appVersion.trim().isEmpty()) body.put("app_version", appVersion.trim());
        return request("POST", "/app/push/register", token, body);
    }

    public static ApiResponse unregisterPushToken(String token, String pushToken) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("push_token", pushToken);
        return request("POST", "/app/push/unregister", token, body);
    }

    public static ApiResponse chatMessages(String token, String contrato, long afterId) throws IOException {
        return chatMessages(token, contrato, afterId, 80);
    }

    public static ApiResponse chatMessages(String token, String contrato, long afterId, int limit) throws IOException {
        StringBuilder path = new StringBuilder("/chat/messages?contrato=").append(encode(contrato));
        if (afterId > 0) {
            path.append("&after_id=").append(afterId);
        }
        if (limit > 0) {
            path.append("&limit=").append(limit);
        }
        return request("GET", path.toString(), token, null);
    }

    public static ApiResponse chatSend(String token, String contrato, String message, String clientName) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato);
        body.put("message", message);
        if (clientName != null && !clientName.trim().isEmpty()) {
            body.put("client_name", clientName.trim());
        }
        return request("POST", "/chat/messages", token, body);
    }

    public static ApiResponse chatMarkRead(String token, String contrato) throws IOException {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato);
        return request("POST", "/chat/read", token, body);
    }

    public static ApiResponse fatura2Via(String token, String contrato) throws IOException {
        return request("GET", "/central/fatura2via?contrato=" + encode(contrato), token, null);
    }

    public static ApiResponse pix(String token, String contrato, String faturaId) throws IOException {
        return request(
                "GET",
                "/central/pix?contrato=" + encode(contrato) + "&fatura_id=" + encode(faturaId),
                token,
                null
        );
    }

    public static ApiResponse faturaDetalhes(String token, String contrato, String faturaId, String vencimento, double valor) throws IOException {
        StringBuilder path = new StringBuilder("/central/fatura_detalhes?contrato=").append(encode(contrato));
        if (faturaId != null && !faturaId.trim().isEmpty()) {
            path.append("&fatura_id=").append(encode(faturaId));
        }
        if (vencimento != null && !vencimento.trim().isEmpty()) {
            path.append("&vencimento=").append(encode(vencimento));
        }
        path.append("&valor=").append(encode(String.format(Locale.US, "%.2f", valor)));
        return request(
                "GET",
                path.toString(),
                token,
                null
        );
    }

    public static ApiResponse extratoUso(String token, String contrato, int ano, int mes) throws IOException {
        ApiResponse preferred = request(
                "GET",
                "/central/extrato_uso?contrato=" + encode(contrato) + "&ano=" + ano + "&mes=" + mes,
                token,
                null
        );
        if (preferred.isSuccessful() || preferred.statusCode == 401) {
            return preferred;
        }

        Map<String, String> body = new LinkedHashMap<>();
        body.put("contrato", contrato == null ? "" : contrato.trim());
        body.put("ano", String.valueOf(ano));
        body.put("mes", String.valueOf(mes));

        return request(
                "POST",
                "/central/extratouso/",
                token,
                body
        );
    }

    public static class PublicTextResponse {
        public final int statusCode;
        public final String body;

        PublicTextResponse(int statusCode, String body) {
            this.statusCode = statusCode;
            this.body = body == null ? "" : body;
        }

        public boolean isSuccessful() {
            return statusCode >= 200 && statusCode < 300;
        }
    }

    public static PublicTextResponse fetchPublicText(String pathOrUrl) throws IOException {
        String target = pathOrUrl == null ? "" : pathOrUrl.trim();
        if (target.isEmpty()) return new PublicTextResponse(400, "");
        if (!target.startsWith("http://") && !target.startsWith("https://")) {
            if (!target.startsWith("/")) target = "/" + target;
            target = PUBLIC_BASE_URL + target;
        }

        URL url = new URL(target);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(CONNECT_TIMEOUT_MS);
        connection.setReadTimeout(READ_TIMEOUT_MS);
        connection.setRequestProperty("Accept", "text/plain, application/json;q=0.9, */*;q=0.8");

        int status = connection.getResponseCode();
        InputStream stream = (status >= 200 && status < 400) ? connection.getInputStream() : connection.getErrorStream();
        String raw = readAll(stream);
        return new PublicTextResponse(status, raw);
    }

    private static ApiResponse request(String method, String path, String bearerToken, Map<String, String> formData) throws IOException {
        URL url = new URL(BASE_URL + path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        connection.setConnectTimeout(CONNECT_TIMEOUT_MS);
        connection.setReadTimeout(READ_TIMEOUT_MS);
        connection.setRequestProperty("Accept", "application/json");

        if (bearerToken != null && !bearerToken.trim().isEmpty()) {
            connection.setRequestProperty("Authorization", "Bearer " + bearerToken.trim());
        }

        if (formData != null && !formData.isEmpty()) {
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            String body = buildForm(formData);
            try (OutputStream os = connection.getOutputStream();
                 BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, StandardCharsets.UTF_8))) {
                writer.write(body);
            }
        }

        int status = connection.getResponseCode();
        InputStream stream = (status >= 200 && status < 400) ? connection.getInputStream() : connection.getErrorStream();
        String raw = readAll(stream);
        JSONObject json = tryJson(raw);
        return new ApiResponse(status, json, raw);
    }

    private static String readAll(InputStream stream) throws IOException {
        if (stream == null) return "";
        StringBuilder result = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
        }
        return result.toString();
    }

    private static JSONObject tryJson(String raw) {
        if (raw == null || raw.trim().isEmpty()) return new JSONObject();
        try {
            return new JSONObject(raw);
        } catch (JSONException ignored) {
            JSONObject fallback = new JSONObject();
            try {
                fallback.put("raw", raw);
            } catch (JSONException ignored2) {
            }
            return fallback;
        }
    }

    private static String buildForm(Map<String, String> formData) throws IOException {
        StringBuilder body = new StringBuilder();
        for (Map.Entry<String, String> entry : formData.entrySet()) {
            if (body.length() > 0) body.append('&');
            body.append(encode(entry.getKey()))
                    .append('=')
                    .append(encode(entry.getValue()));
        }
        return body.toString();
    }

    private static void putIfPresent(Map<String, String> map, String key, String value) {
        if (value == null) return;
        String cleaned = value.trim();
        if (cleaned.isEmpty()) return;
        map.put(key, cleaned);
    }

    private static String encode(String value) throws IOException {
        return URLEncoder.encode(value == null ? "" : value, StandardCharsets.UTF_8.name());
    }

}
