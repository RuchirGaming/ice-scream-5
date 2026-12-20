package com.yandex.metrica.impl.ob;

import com.yandex.metrica.Revenue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Zs implements Hs {
    final /* synthetic */ Revenue a;
    final /* synthetic */ C1463et b;

    Zs(C1463et c1463et, Revenue revenue) {
        this.b = c1463et;
        this.a = revenue;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportRevenue(this.a);
    }
}
