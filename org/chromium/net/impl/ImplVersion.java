package org.chromium.net.impl;

public class ImplVersion {
    private static final int API_LEVEL = 24;
    private static final String CRONET_VERSION = "113.0.5672.61";
    private static final String LAST_CHANGE = "565e0525ff2f7bc0e5e29d04579ded84718ab14f-refs/branch-heads/5672@{#909}";

    public static int getApiLevel() {
        return 24;
    }

    public static String getCronetVersion() [...] // Inlined contents

    public static String getCronetVersionWithLastChange() [...] // Inlined contents

    public static String getLastChange() {
        return "565e0525ff2f7bc0e5e29d04579ded84718ab14f-refs/branch-heads/5672@{#909}";
    }
}

