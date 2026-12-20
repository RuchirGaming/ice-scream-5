package com.yandex.metrica.impl.ob;

import android.util.Base64;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Nc implements Uc.c {
    final /* synthetic */ C1487fq a;
    final /* synthetic */ Rc b;

    Nc(Rc rc, C1487fq c1487fq) {
        this.b = rc;
        this.a = c1487fq;
    }

    @Override // com.yandex.metrica.impl.ob.Uc.c
    public W a(W w) {
        return w.e(new String(Base64.encode(AbstractC1443e.a(this.a), 0)));
    }
}
