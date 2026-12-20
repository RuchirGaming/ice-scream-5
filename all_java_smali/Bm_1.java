package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Bm<T> implements InterfaceC1957xm<T> {
    private Gy a;
    private volatile Runnable b;

    public Bm(Gy gy) {
        this.a = gy;
    }

    void a(Runnable runnable, long j) {
        this.a.a(runnable, j, TimeUnit.SECONDS);
        this.b = runnable;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1957xm
    public void a() {
        Runnable runnable = this.b;
        if (runnable != null) {
            this.a.a(runnable);
            this.b = null;
        }
    }
}
