package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abf {
    private static volatile abf a;
    private static final Object b = new Object();

    public static abf a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new abf();
                }
            }
        }
        return a;
    }

    private abf() {
    }

    public static abe a(boolean z) {
        if (z) {
            return new abg();
        }
        return new abd();
    }
}
