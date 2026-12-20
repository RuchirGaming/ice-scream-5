package com.yandex.mobile.ads.nativeads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class au {
    private static final Object a = new Object();
    private static volatile au b;
    private boolean c = true;

    public static au a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new au();
                }
            }
        }
        return b;
    }

    private au() {
    }

    public final boolean b() {
        return this.c;
    }
}
