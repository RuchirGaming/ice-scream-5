package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ok implements InterfaceC1774qk<At.a.C0184a, C1702nq.a.C0192a.C0193a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.C0192a.C0193a a(At.a.C0184a c0184a) {
        C1702nq.a.C0192a.C0193a c0193a = new C1702nq.a.C0192a.C0193a();
        c0193a.b = c0184a.a;
        byte[] bArr = c0184a.b;
        if (bArr != null) {
            c0193a.c = bArr;
        }
        byte[] bArr2 = c0184a.c;
        if (bArr2 != null) {
            c0193a.d = bArr2;
        }
        return c0193a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At.a.C0184a b(C1702nq.a.C0192a.C0193a c0193a) {
        return new At.a.C0184a(c0193a.b, C1818sd.a(c0193a.c) ? null : c0193a.c, C1818sd.a(c0193a.d) ? null : c0193a.d);
    }
}
