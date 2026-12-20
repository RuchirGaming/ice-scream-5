package com.yandex.metrica.impl.ob;

import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class nz implements Comparator<Vu> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Vu vu, Vu vu2) {
        if (vu == vu2) {
            return 0;
        }
        if (((vu2 == null) ^ (vu == null)) || vu.q() != vu2.q() || vu.c() != vu2.c()) {
            return 10;
        }
        if (vu.k() == null ? vu2.k() != null : !vu.k().equals(vu2.k())) {
            return 10;
        }
        if (vu.l() == null ? vu2.l() != null : !vu.l().equals(vu2.l())) {
            return 10;
        }
        if (vu.e() == null ? vu2.e() != null : !vu.e().equals(vu2.e())) {
            return 10;
        }
        if (vu.b() == null ? vu2.b() != null : !vu.b().equals(vu2.b())) {
            return 10;
        }
        if (vu.n() == null ? vu2.n() != null : !vu.n().equals(vu2.n())) {
            return 10;
        }
        if (vu.m() == null ? vu2.m() == null : vu.m().equals(vu2.m())) {
            return (vu.o() == null ? vu2.o() != null : !vu.o().equals(vu2.o())) ? 10 : 0;
        }
        return 10;
    }
}
