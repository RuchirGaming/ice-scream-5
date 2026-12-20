package com.yandex.metrica.impl.ob;

import android.util.Pair;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1627kw {
    private final Sv a;
    private final C1466ew b;
    private final int c;

    C1627kw(AbstractC1573iw<?> abstractC1573iw, int i) {
        this(abstractC1573iw, i, new Sv(abstractC1573iw.b()));
    }

    C1628kx.c a(String str) {
        if (str == null) {
            return null;
        }
        Pair<Boolean, C1628kx.c> pairA = this.b.a(this.c, str);
        if (pairA != null) {
            return (C1628kx.c) pairA.second;
        }
        C1628kx.c cVarA = this.a.a(str);
        this.b.a(this.c, str, cVarA != null, cVarA);
        return cVarA;
    }

    C1627kw(AbstractC1573iw<?> abstractC1573iw, int i, Sv sv) {
        this.c = i;
        this.a = sv;
        this.b = abstractC1573iw.a();
    }
}
