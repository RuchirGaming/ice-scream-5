package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1669mk implements InterfaceC1774qk<Hm, C1702nq.g.a.b.C0196a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.a.b.C0196a a(Hm hm) {
        C1702nq.g.a.b.C0196a c0196a = new C1702nq.g.a.b.C0196a();
        c0196a.b = hm.b;
        c0196a.c = hm.c;
        c0196a.d = a(hm.a);
        return c0196a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Hm b(C1702nq.g.a.b.C0196a c0196a) {
        return new Hm(a(c0196a.d), c0196a.b, c0196a.c);
    }

    private int a(com.yandex.metrica.gpllibrary.b.EnumC0180b enumC0180b) {
        int i = C1642lk.a[enumC0180b.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    private com.yandex.metrica.gpllibrary.b.EnumC0180b a(int i) {
        if (i == 1) {
            return com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_LOW_POWER;
        }
        if (i == 2) {
            return com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_BALANCED_POWER_ACCURACY;
        }
        if (i != 3) {
            return com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_NO_POWER;
        }
        return com.yandex.metrica.gpllibrary.b.EnumC0180b.PRIORITY_HIGH_ACCURACY;
    }
}
