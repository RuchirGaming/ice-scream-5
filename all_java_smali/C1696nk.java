package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1696nk implements InterfaceC1774qk<Jm, C1702nq.g.a.b> {
    private final C1669mk a;

    public C1696nk() {
        this(new C1669mk());
    }

    C1696nk(C1669mk c1669mk) {
        this.a = c1669mk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.a.b a(Jm jm) {
        C1702nq.g.a.b bVar = new C1702nq.g.a.b();
        Gn gn = jm.a;
        bVar.b = gn.a;
        bVar.c = gn.b;
        Hm hm = jm.b;
        if (hm != null) {
            bVar.d = this.a.a(hm);
        }
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Jm b(C1702nq.g.a.b bVar) {
        C1702nq.g.a.b.C0196a c0196a = bVar.d;
        return new Jm(new Gn(bVar.b, bVar.c), c0196a != null ? this.a.b(c0196a) : null);
    }
}
