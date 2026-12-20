package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class El {
    El() {
    }

    int a(Xp xp) {
        int iA = xp.b != new Xp().b ? 0 + C1363b.a(1, xp.b) : 0;
        Xp.q qVar = xp.c;
        if (qVar != null) {
            iA += C1363b.a(2, qVar);
        }
        Xp.o oVar = xp.d;
        if (oVar != null) {
            iA += C1363b.a(3, oVar);
        }
        Xp.p pVar = xp.e;
        if (pVar != null) {
            iA += C1363b.a(4, pVar);
        }
        Xp.b bVar = xp.f;
        if (bVar != null) {
            iA += C1363b.a(5, bVar);
        }
        Xp.h hVar = xp.g;
        return hVar != null ? iA + C1363b.a(6, hVar) : iA;
    }

    int a(Xp.g gVar) {
        int iD = C1363b.d(4);
        int iA = C1363b.a(gVar);
        return iD + iA + ((iA & (-128)) == 0 ? 0 : C1363b.b(iA));
    }
}
