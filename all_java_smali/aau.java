package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class aau extends ae<String> implements gj {
    private final eo j;

    protected abstract void a(String str, aa<String> aaVar, ar arVar);

    protected abstract boolean a(ar arVar);

    @Override // com.yandex.mobile.ads.impl.gj
    public final void b(boolean z) {
    }

    aau(Context context, com.yandex.mobile.ads.b bVar, ei eiVar) {
        super(context, bVar, eiVar);
        this.j = new eo(context, this.e);
    }

    public void b(aa<String> aaVar) {
        b("Yandex");
        this.f.a(eh.ADAPTER_LOADING);
        ar arVarB = this.e.b();
        if (arVarB == null) {
            a(y.d);
            return;
        }
        if (!a(aaVar.e(), arVarB)) {
            a(y.c);
            return;
        }
        String strS = aaVar.s();
        if (!TextUtils.isEmpty(strS)) {
            a(strS, aaVar, arVarB);
        } else {
            a(y.e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final cf<String> a(String str, String str2) {
        return new abn(this.b, this.e, str, str2, this);
    }

    protected final synchronized void c(String str) {
        if (this.i != null) {
            this.j.a(str, this.i, new ep(this.b, this.e.g(), this.d));
        }
    }

    protected final boolean a(ar arVar, ar arVar2) {
        return a(arVar) && abx.a(this.b, arVar, arVar2);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public final void c(fb fbVar) {
        a(this.e.c(), fbVar);
    }
}
