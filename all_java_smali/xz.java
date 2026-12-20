package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xz {
    private final xw a;
    private boolean b;

    public xz() {
        this(xw.a);
    }

    private xz(xw xwVar) {
        this.a = xwVar;
    }

    public final synchronized boolean a() {
        if (this.b) {
            return false;
        }
        this.b = true;
        notifyAll();
        return true;
    }

    public final synchronized boolean b() {
        boolean z;
        z = this.b;
        this.b = false;
        return z;
    }

    public final synchronized void c() throws InterruptedException {
        while (!this.b) {
            wait();
        }
    }

    public final synchronized boolean d() {
        return this.b;
    }
}
