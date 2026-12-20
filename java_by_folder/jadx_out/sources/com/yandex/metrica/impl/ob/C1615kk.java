package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1615kk implements InterfaceC1774qk<Em, C1702nq.g.a.C0194a> {
    private final C1588jk a;

    public C1615kk() {
        this(new C1588jk());
    }

    C1615kk(C1588jk c1588jk) {
        this.a = c1588jk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.a.C0194a a(Em em) {
        C1702nq.g.a.C0194a c0194a = new C1702nq.g.a.C0194a();
        Gn gn = em.a;
        c0194a.b = gn.a;
        c0194a.c = gn.b;
        Dm dm = em.b;
        if (dm != null) {
            c0194a.d = this.a.a(dm);
        }
        return c0194a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Em b(C1702nq.g.a.C0194a c0194a) {
        C1702nq.g.a.C0194a.C0195a c0195a = c0194a.d;
        return new Em(new Gn(c0194a.b, c0194a.c), c0195a != null ? this.a.b(c0195a) : null);
    }
}
