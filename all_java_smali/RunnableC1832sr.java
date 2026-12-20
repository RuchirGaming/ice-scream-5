package com.yandex.metrica.impl.ob;

import com.yandex.metrica.Revenue;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1832sr implements Runnable {
    final /* synthetic */ Revenue a;
    final /* synthetic */ Gr b;

    RunnableC1832sr(Gr gr, Revenue revenue) {
        this.b = gr;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().reportRevenue(this.a);
    }
}
