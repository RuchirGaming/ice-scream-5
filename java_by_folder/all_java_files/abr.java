package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abr implements Runnable {
    private gj a;

    @Override // java.lang.Runnable
    public final void run() {
        gj gjVar = this.a;
        if (gjVar != null) {
            gjVar.a(y.i);
        }
    }

    public final void a(gj gjVar) {
        this.a = gjVar;
    }
}
