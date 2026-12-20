package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Kq implements Runnable {
    final /* synthetic */ ECommerceEvent a;
    final /* synthetic */ Sq b;

    Kq(Sq sq, ECommerceEvent eCommerceEvent) {
        this.b = sq;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().reportECommerce(this.a);
    }
}
