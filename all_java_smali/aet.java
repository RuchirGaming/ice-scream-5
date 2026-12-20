package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aet {
    private final Object a = new Object();
    private int b = aes.a;

    public final int a() {
        int i;
        synchronized (this.a) {
            i = this.b;
        }
        return i;
    }

    public final void a(int i) {
        synchronized (this.a) {
            this.b = i;
        }
    }
}
