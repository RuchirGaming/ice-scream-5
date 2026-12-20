package com.yandex.metrica.impl.ob;

import com.yandex.metrica.Revenue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Jq implements Runnable {
    final /* synthetic */ Revenue a;
    final /* synthetic */ Sq b;

    Jq(Sq sq, Revenue revenue) {
        this.b = sq;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().reportRevenue(this.a);
    }
}
