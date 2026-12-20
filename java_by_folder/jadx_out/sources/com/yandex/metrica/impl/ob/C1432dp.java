package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1432dp implements InterfaceC1882up {
    private final C1969xy a;

    public C1432dp() {
        this(new C1969xy());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        String str = c1459ep.b;
        return this.a.a(c1459ep.s).a(str != null ? C1662md.c(str) : new byte[0]);
    }

    C1432dp(C1969xy c1969xy) {
        this.a = c1969xy;
    }
}
