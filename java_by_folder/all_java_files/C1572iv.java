package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1572iv {
    public Vu a(Vu vu) {
        Vu.a aVarR = Vu.r();
        aVarR.a(vu.c());
        if (a(vu.p())) {
            aVarR.l(vu.p());
        }
        if (a(vu.k())) {
            aVarR.i(vu.k());
        }
        if (a(vu.l())) {
            aVarR.j(vu.l());
        }
        if (a(vu.e())) {
            aVarR.c(vu.e());
        }
        if (a(vu.b())) {
            aVarR.b(vu.b());
        }
        if (!TextUtils.isEmpty(vu.n())) {
            aVarR.b(vu.n());
        }
        if (!TextUtils.isEmpty(vu.m())) {
            aVarR.a(vu.m());
        }
        aVarR.a(vu.q());
        if (a(vu.o())) {
            aVarR.k(vu.o());
        }
        aVarR.a(vu.d());
        if (a(vu.h())) {
            aVarR.f(vu.h());
        }
        if (a(vu.j())) {
            aVarR.h(vu.j());
        }
        if (a(vu.a())) {
            aVarR.a(vu.a());
        }
        if (a(vu.i())) {
            aVarR.g(vu.i());
        }
        if (a(vu.f())) {
            aVarR.d(vu.f());
        }
        if (a(vu.g())) {
            aVarR.e(vu.g());
        }
        return aVarR.a();
    }

    private boolean a(Integer num) {
        return (num == null || num.intValue() == Integer.MAX_VALUE) ? false : true;
    }
}
