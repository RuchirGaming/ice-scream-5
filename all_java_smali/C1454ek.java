package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1454ek implements InterfaceC1774qk<Bt, C1702nq.b> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.b a(Bt bt) {
        C1702nq.b bVar = new C1702nq.b();
        bVar.b = bt.a;
        bVar.c = bt.b;
        bVar.d = bt.c;
        bVar.e = bt.d;
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bt b(C1702nq.b bVar) {
        return new Bt(bVar.b, bVar.c, bVar.d, bVar.e);
    }
}
