package com.yandex.metrica.impl.ob;

import android.util.Base64;
import android.util.Pair;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Pc implements Uc.c {
    final /* synthetic */ Wc a;
    final /* synthetic */ Rc b;

    Pc(Rc rc, Wc wc) {
        this.b = rc;
        this.a = wc;
    }

    @Override // com.yandex.metrica.impl.ob.Uc.c
    public W a(W w) {
        Pair<byte[], Integer> pairA = this.a.a();
        return w.e(new String(Base64.encode((byte[]) pairA.first, 0))).a(((Integer) pairA.second).intValue());
    }
}
