package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceEvent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1858tr implements Runnable {
    final /* synthetic */ ECommerceEvent a;
    final /* synthetic */ Gr b;

    RunnableC1858tr(Gr gr, ECommerceEvent eCommerceEvent) {
        this.b = gr;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().reportECommerce(this.a);
    }
}
