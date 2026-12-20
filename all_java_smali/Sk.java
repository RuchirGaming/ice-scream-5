package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sk implements InterfaceC1774qk<At.a.b, C1702nq.a.C0192a.b> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.C0192a.b a(At.a.b bVar) {
        C1702nq.a.C0192a.b bVar2 = new C1702nq.a.C0192a.b();
        bVar2.b = bVar.a.toString();
        byte[] bArr = bVar.b;
        if (bArr != null) {
            bVar2.c = bArr;
        }
        byte[] bArr2 = bVar.c;
        if (bArr2 != null) {
            bVar2.d = bArr2;
        }
        return bVar2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At.a.b b(C1702nq.a.C0192a.b bVar) {
        return new At.a.b(bVar.b, C1818sd.a(bVar.c) ? null : bVar.c, C1818sd.a(bVar.d) ? null : bVar.d);
    }
}
