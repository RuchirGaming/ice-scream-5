package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1508gk implements InterfaceC1774qk<C1800rl, C1702nq.c> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.c a(C1800rl c1800rl) {
        C1702nq.c cVar = new C1702nq.c();
        cVar.b = c1800rl.a;
        cVar.c = c1800rl.b;
        return cVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1800rl b(C1702nq.c cVar) {
        return new C1800rl(cVar.b, cVar.c);
    }
}
