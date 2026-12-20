package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC2014zr implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ Gr b;

    RunnableC2014zr(Gr gr, Activity activity) {
        this.b = gr;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().d(this.a);
    }
}
