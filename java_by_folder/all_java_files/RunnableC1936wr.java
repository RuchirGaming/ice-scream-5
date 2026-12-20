package com.yandex.metrica.impl.ob;

import com.yandex.metrica.AppMetricaDeviceIDListener;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1936wr implements Runnable {
    final /* synthetic */ AppMetricaDeviceIDListener a;
    final /* synthetic */ Gr b;

    RunnableC1936wr(Gr gr, AppMetricaDeviceIDListener appMetricaDeviceIDListener) {
        this.b = gr;
        this.a = appMetricaDeviceIDListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().d().a(this.a);
    }
}
