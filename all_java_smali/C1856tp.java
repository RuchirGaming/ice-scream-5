package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1856tp implements InterfaceC1882up {
    private final C1969xy a;

    public C1856tp() {
        this(new C1969xy());
    }

    C1856tp(C1969xy c1969xy) {
        this.a = c1969xy;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        byte[] bArrB = new byte[0];
        try {
            bArrB = Ia.b(c1459ep.b);
        } catch (Throwable unused) {
        }
        byte[] bArrA = this.a.a(c1459ep.s).a(bArrB);
        return bArrA == null ? new byte[0] : bArrA;
    }
}
