package com.example.vmaxnet;

public final class SessionMemory {
    private static String authToken = "";
    private static String cpfCnpj = "";
    private static boolean biometricUnlocked = false;

    private SessionMemory() {
    }

    public static synchronized void setAuthToken(String token) {
        authToken = token == null ? "" : token;
    }

    public static synchronized String getAuthToken() {
        return authToken;
    }

    public static synchronized void setCpfCnpj(String value) {
        cpfCnpj = value == null ? "" : value;
    }

    public static synchronized String getCpfCnpj() {
        return cpfCnpj;
    }

    public static synchronized boolean isBiometricUnlocked() {
        return biometricUnlocked;
    }

    public static synchronized void setBiometricUnlocked(boolean unlocked) {
        biometricUnlocked = unlocked;
    }

    public static synchronized void clear() {
        authToken = "";
        cpfCnpj = "";
        biometricUnlocked = false;
    }
}
