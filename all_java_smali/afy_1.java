package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afy {
    private final Object a = new Object();
    private boolean b;

    public final void a(Runnable runnable) {
        synchronized (this.a) {
            if (this.b) {
                return;
            }
            this.b = true;
            runnable.run();
        }
    }
}
