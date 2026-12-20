package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1649lr implements Runnable {
    final /* synthetic */ Location a;
    final /* synthetic */ Gr b;

    RunnableC1649lr(Gr gr, Location location) {
        this.b = gr;
        this.a = location;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().a(this.a);
    }
}
