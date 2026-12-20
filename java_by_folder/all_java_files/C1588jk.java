package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1588jk implements InterfaceC1774qk<Dm, C1702nq.g.a.C0194a.C0195a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.a.C0194a.C0195a a(Dm dm) {
        C1702nq.g.a.C0194a.C0195a c0195a = new C1702nq.g.a.C0194a.C0195a();
        c0195a.b = dm.a;
        c0195a.c = dm.b;
        return c0195a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Dm b(C1702nq.g.a.C0194a.C0195a c0195a) {
        return new Dm(c0195a.b, c0195a.c);
    }
}
