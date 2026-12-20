package com.yandex.metrica.impl.ob;

import java.util.Collection;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Tm implements Wu {
    final /* synthetic */ Zm a;
    final /* synthetic */ Um b;

    Tm(Um um, Zm zm) {
        this.b = um;
        this.a = zm;
    }

    @Override // com.yandex.metrica.impl.ob.Wu
    public void a(Collection<Vu> collection) {
        this.a.a(Lx.a(collection));
    }
}
