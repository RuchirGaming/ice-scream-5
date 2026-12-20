package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1535hk implements InterfaceC1774qk<C1826sl, C1702nq.d> {
    private final C1508gk a;

    public C1535hk() {
        this(new C1508gk());
    }

    C1535hk(C1508gk c1508gk) {
        this.a = c1508gk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.d a(C1826sl c1826sl) {
        C1702nq.d dVar = new C1702nq.d();
        dVar.b = a(c1826sl.a);
        dVar.c = a(c1826sl.b);
        dVar.d = a(c1826sl.c);
        return dVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1826sl b(C1702nq.d dVar) {
        return new C1826sl(a(dVar.b), a(dVar.c), a(dVar.d));
    }

    private C1702nq.c a(C1800rl c1800rl) {
        if (c1800rl == null) {
            return null;
        }
        return this.a.a(c1800rl);
    }

    private C1800rl a(C1702nq.c cVar) {
        if (cVar == null) {
            return null;
        }
        return this.a.b(cVar);
    }
}
