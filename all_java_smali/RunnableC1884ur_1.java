package com.yandex.metrica.impl.ob;

import com.yandex.metrica.DeferredDeeplinkParametersListener;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1884ur implements Runnable {
    final /* synthetic */ DeferredDeeplinkParametersListener a;
    final /* synthetic */ Gr b;

    RunnableC1884ur(Gr gr, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.b = gr;
        this.a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().d().a(this.a);
    }
}
