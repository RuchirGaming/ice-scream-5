package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum Rr {
    GPL("gpl"),
    BROADCAST("broadcast"),
    API("api");

    public final String e;

    Rr(String str) {
        this.e = str;
    }

    public static Rr a(String str) {
        for (Rr rr : values()) {
            if (rr.e.equals(str)) {
                return rr;
            }
        }
        return null;
    }
}
