package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum Qo {
    UNDEFINED("UNDEFINED"),
    APP("APP"),
    RETAIL("RETAIL"),
    SATELLITE("SATELLITE");

    public final String f;

    Qo(String str) {
        this.f = str;
    }

    public static Qo a(String str) {
        for (Qo qo : values()) {
            if (qo.f.equals(str)) {
                return qo;
            }
        }
        return UNDEFINED;
    }
}
