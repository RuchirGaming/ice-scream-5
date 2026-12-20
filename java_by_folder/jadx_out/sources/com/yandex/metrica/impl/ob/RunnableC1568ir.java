package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1568ir implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ Gr b;

    RunnableC1568ir(Gr gr, Activity activity) {
        this.b = gr;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().c(this.a);
    }
}
