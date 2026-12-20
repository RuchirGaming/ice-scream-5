package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Df extends AbstractC1794rf {
    Df(Context context, Cif cif) {
        super(context, cif);
    }

    void a(boolean z) {
        c().a(z);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1794rf
    protected void b(W w, Ge ge) {
        a(((Boolean) C1549hy.a((boolean) ge.b.e, true)).booleanValue());
        b().a(w, ge);
    }
}
