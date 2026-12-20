package com.yandex.metrica.impl.ob;

import com.yandex.metrica.DeferredDeeplinkListener;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1910vr implements Runnable {
    final /* synthetic */ DeferredDeeplinkListener a;
    final /* synthetic */ Gr b;

    RunnableC1910vr(Gr gr, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.b = gr;
        this.a = deferredDeeplinkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().d().a(this.a);
    }
}
