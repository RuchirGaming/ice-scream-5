package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Dg extends AbstractC1744pg {
    public Dg(Qe qe) {
        super(qe);
    }

    private boolean c(com.yandex.metrica.s sVar, com.yandex.metrica.s sVar2) {
        return (TextUtils.isEmpty(sVar.c()) || sVar.c().equals(sVar2.c())) ? false : true;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        b(w);
        return true;
    }

    void b(W w) {
        String strM = w.m();
        com.yandex.metrica.s sVarA = C1522gy.a(strM);
        String strK = a().k();
        com.yandex.metrica.s sVarA2 = C1522gy.a(strK);
        if (sVarA.equals(sVarA2)) {
            return;
        }
        if (b(sVarA, sVarA2)) {
            w.d(strK);
            a(w, C1522gy.a.LOGOUT);
        } else if (a(sVarA, sVarA2)) {
            a(w, C1522gy.a.LOGIN);
        } else if (c(sVarA, sVarA2)) {
            a(w, C1522gy.a.SWITCH);
        } else {
            a(w, C1522gy.a.UPDATE);
        }
        a().a(strM);
    }

    private void a(W w, C1522gy.a aVar) {
        w.e(C1522gy.a(aVar));
        a().u().b(w);
    }

    private boolean a(com.yandex.metrica.s sVar, com.yandex.metrica.s sVar2) {
        return !TextUtils.isEmpty(sVar.c()) && TextUtils.isEmpty(sVar2.c());
    }

    private boolean b(com.yandex.metrica.s sVar, com.yandex.metrica.s sVar2) {
        return TextUtils.isEmpty(sVar.c()) && !TextUtils.isEmpty(sVar2.c());
    }
}
