package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2007zk implements InterfaceC1774qk<Lt, C1702nq.i> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.i a(Lt lt) {
        C1702nq.i iVar = new C1702nq.i();
        iVar.b = lt.a;
        iVar.c = lt.b;
        return iVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Lt b(C1702nq.i iVar) {
        return new Lt(iVar.b, iVar.c);
    }
}
