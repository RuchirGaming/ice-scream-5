package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1418da implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ C1444ea b;

    RunnableC1418da(C1444ea c1444ea, Activity activity) {
        this.b = c1444ea;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a.b(this.a);
    }
}
