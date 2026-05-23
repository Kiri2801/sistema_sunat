package com.example.sunat.soap.interceptor;

public class SunatSecurityContext {
    private static final ThreadLocal<Credentials> CONTEXT = new ThreadLocal<>();

    public static void setCredentials(String username, String password) {
        CONTEXT.set(new Credentials(username, password));
    }

    public static Credentials getCredentials() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }

    public static class Credentials {
        private final String username;
        private final String password;

        public Credentials(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }
    }
}
