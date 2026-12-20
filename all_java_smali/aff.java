package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aff {
    private static final Object a = new Object();
    private static volatile aff b;
    private boolean c = true;

    public static aff a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new aff();
                }
            }
        }
        return b;
    }

    private aff() {
    }

    public final boolean b() {
        return this.c;
    }

    public final void a(boolean z) {
        this.c = z;
    }
}
