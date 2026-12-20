package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum Na {
    OK("OK"),
    IDENTIFIER_PROVIDER_UNAVAILABLE("IDENTIFIER_PROVIDER_UNAVAILABLE"),
    INVALID_ADV_ID("INVALID_ADV_ID"),
    NO_STARTUP("NO_STARTUP"),
    FEATURE_DISABLED("FEATURE_DISABLED"),
    UNKNOWN("UNKNOWN");

    private final String h;

    Na(String str) {
        this.h = str;
    }

    public String a() {
        return this.h;
    }

    public static Na a(String str) {
        for (Na na : values()) {
            if (na.h.equals(str)) {
                return na;
            }
        }
        return UNKNOWN;
    }
}
