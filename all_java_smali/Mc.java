package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Mc implements Uc.c {
    final /* synthetic */ Map a;
    final /* synthetic */ Ic b;
    final /* synthetic */ Rc c;

    Mc(Rc rc, Map map, Ic ic) {
        this.c = rc;
        this.a = map;
        this.b = ic;
    }

    @Override // com.yandex.metrica.impl.ob.Uc.c
    public W a(W w) {
        return this.c.b(w.e(Lx.b(this.a)), this.b);
    }
}
