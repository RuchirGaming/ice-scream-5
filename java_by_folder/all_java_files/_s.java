package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class _s implements Hs {
    final /* synthetic */ ECommerceEvent a;
    final /* synthetic */ C1463et b;

    _s(C1463et c1463et, ECommerceEvent eCommerceEvent) {
        this.b = c1463et;
        this.a = eCommerceEvent;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportECommerce(this.a);
    }
}
