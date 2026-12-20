package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1825sk implements InterfaceC1774qk<_m, C1702nq.g.a> {
    private final C1615kk a;
    private final C1696nk b;

    public C1825sk() {
        this(new C1615kk(), new C1696nk());
    }

    C1825sk(C1615kk c1615kk, C1696nk c1696nk) {
        this.a = c1615kk;
        this.b = c1696nk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.a a(_m _mVar) {
        C1702nq.g.a aVar = new C1702nq.g.a();
        aVar.b = _mVar.a;
        aVar.c = _mVar.b;
        aVar.d = _mVar.c;
        aVar.e = _mVar.d;
        aVar.f = _mVar.e;
        aVar.g = _mVar.f;
        aVar.h = _mVar.g;
        aVar.k = _mVar.h;
        aVar.i = _mVar.i;
        aVar.j = _mVar.j;
        aVar.q = _mVar.k;
        aVar.r = _mVar.l;
        Em em = _mVar.m;
        if (em != null) {
            aVar.l = this.a.a(em);
        }
        Em em2 = _mVar.n;
        if (em2 != null) {
            aVar.m = this.a.a(em2);
        }
        Em em3 = _mVar.o;
        if (em3 != null) {
            aVar.n = this.a.a(em3);
        }
        Em em4 = _mVar.p;
        if (em4 != null) {
            aVar.o = this.a.a(em4);
        }
        Jm jm = _mVar.q;
        if (jm != null) {
            aVar.p = this.b.a(jm);
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public _m b(C1702nq.g.a aVar) {
        C1702nq.g.a.C0194a c0194a = aVar.l;
        Em emB = c0194a != null ? this.a.b(c0194a) : null;
        C1702nq.g.a.C0194a c0194a2 = aVar.m;
        Em emB2 = c0194a2 != null ? this.a.b(c0194a2) : null;
        C1702nq.g.a.C0194a c0194a3 = aVar.n;
        Em emB3 = c0194a3 != null ? this.a.b(c0194a3) : null;
        C1702nq.g.a.C0194a c0194a4 = aVar.o;
        Em emB4 = c0194a4 != null ? this.a.b(c0194a4) : null;
        C1702nq.g.a.b bVar = aVar.p;
        return new _m(aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h, aVar.k, aVar.i, aVar.j, aVar.q, aVar.r, emB, emB2, emB3, emB4, bVar != null ? this.b.b(bVar) : null);
    }
}
