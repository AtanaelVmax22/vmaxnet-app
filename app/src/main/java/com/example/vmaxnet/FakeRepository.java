package com.example.vmaxnet;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class FakeRepository {

    public static class Invoice {
        public final String month;
        public final String dueDate;
        public final double amount;
        public String status;

        public Invoice(String month, String dueDate, double amount, String status) {
            this.month = month;
            this.dueDate = dueDate;
            this.amount = amount;
            this.status = status;
        }
    }

    public static class SupportTicket {
        public final String protocol;
        public final String category;
        public final String date;
        public final String subject;
        public String status;

        public SupportTicket(String protocol, String category, String date, String subject, String status) {
            this.protocol = protocol;
            this.category = category;
            this.date = date;
            this.subject = subject;
            this.status = status;
        }
    }

    private static FakeRepository instance;

    public static FakeRepository getInstance() {
        if (instance == null) {
            instance = new FakeRepository();
        }
        return instance;
    }

    private final List<Invoice> invoices = new ArrayList<>();
    private final List<SupportTicket> tickets = new ArrayList<>();
    private final Random random = new Random();

    private final String pixCode = "00020126580014BR.GOV.BCB.PIX0136vmaxnet@pix.com5204000053039865802BR5921VMAXNET TELECOM LTDA6009SAO PAULO62070503***6304ABCD";

    private double currentInvoiceAmount = 149.90;
    private String currentInvoiceDueDate = "19/02/2026";
    private String currentInvoiceStatus = "Em dia";

    private int speedMbps = 600;
    private int latencyMs = 8;
    private String quality = "Excelente";
    private String ssid = "VMAXNET_Carlos";
    private String channel = "5GHz - Canal 36";
    private boolean equipmentOnline = true;
    private boolean regionalIncident = false;

    private boolean darkModeEnabled = true;
    private boolean notificationsEnabled = true;

    private int nextProtocol = 202600105;

    private FakeRepository() {
        invoices.add(new Invoice("Fevereiro 2026", "19/02/2026", 149.90, "Aberta"));
        invoices.add(new Invoice("Janeiro 2026", "19/01/2026", 149.90, "Paga"));
        invoices.add(new Invoice("Dezembro 2025", "19/12/2025", 149.90, "Paga"));
        invoices.add(new Invoice("Novembro 2025", "19/11/2025", 139.90, "Paga"));
        invoices.add(new Invoice("Outubro 2025", "19/10/2025", 139.90, "Paga"));

        tickets.add(new SupportTicket("2026020001", "Tecnico", "10/02/2026", "Internet lenta no periodo noturno", "Em andamento"));
        tickets.add(new SupportTicket("2026010042", "Financeiro", "05/01/2026", "Cobranca em duplicidade", "Resolvido"));
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }

    public List<SupportTicket> getTickets() {
        return tickets;
    }

    public String getPixCode() {
        return pixCode;
    }

    public double getCurrentInvoiceAmount() {
        return currentInvoiceAmount;
    }

    public String getCurrentInvoiceDueDate() {
        return currentInvoiceDueDate;
    }

    public String getCurrentInvoiceStatus() {
        return currentInvoiceStatus;
    }

    public int getSpeedMbps() {
        return speedMbps;
    }

    public int getLatencyMs() {
        return latencyMs;
    }

    public String getQuality() {
        return quality;
    }

    public String getSsid() {
        return ssid;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isEquipmentOnline() {
        return equipmentOnline;
    }

    public boolean hasRegionalIncident() {
        return regionalIncident;
    }

    public boolean isDarkModeEnabled() {
        return darkModeEnabled;
    }

    public boolean isNotificationsEnabled() {
        return notificationsEnabled;
    }

    public void setDarkModeEnabled(boolean enabled) {
        darkModeEnabled = enabled;
    }

    public void setNotificationsEnabled(boolean enabled) {
        notificationsEnabled = enabled;
    }

    public boolean payCurrentInvoice() {
        if ("Paga".equals(currentInvoiceStatus)) {
            return false;
        }

        currentInvoiceStatus = "Paga";
        if (!invoices.isEmpty()) {
            invoices.get(0).status = "Paga";
        }
        return true;
    }

    public double getOpenAmountTotal() {
        double total = 0.0;
        for (Invoice invoice : invoices) {
            if (!"Paga".equals(invoice.status)) {
                total += invoice.amount;
            }
        }
        return total;
    }

    public void runDiagnostics() {
        latencyMs = 5 + random.nextInt(35);
        regionalIncident = random.nextInt(10) < 2;

        if (latencyMs <= 12) {
            quality = "Excelente";
        } else if (latencyMs <= 22) {
            quality = "Boa";
        } else {
            quality = "Ruim";
        }
    }

    public void setEquipmentOnline(boolean online) {
        equipmentOnline = online;
    }

    public void addSupportTicket(String category, String subject) {
        String protocol = String.valueOf(nextProtocol++);
        tickets.add(0, new SupportTicket(protocol, category, "14/02/2026", subject, "Aberto"));
    }

    public String formatCurrency(double value) {
        return String.format(Locale.US, "R$ %.2f", value).replace('.', ',');
    }
}
