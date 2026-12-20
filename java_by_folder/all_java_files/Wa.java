package com.yandex.metrica.impl.ob;

import android.os.Handler;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wa implements Runnable {
    private final WeakReference<Handler> a;
    private final WeakReference<AbstractC1918w> b;

    Wa(Handler handler, AbstractC1918w abstractC1918w) {
        this.a = new WeakReference<>(handler);
        this.b = new WeakReference<>(abstractC1918w);
    }

    @Override // java.lang.Runnable
    public void run() {
        Handler handler = this.a.get();
        AbstractC1918w abstractC1918w = this.b.get();
        if (handler == null || abstractC1918w == null || !abstractC1918w.e()) {
            return;
        }
        Va.a(handler, abstractC1918w, this);
    }
}
