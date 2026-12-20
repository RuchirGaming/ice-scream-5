package com.yandex.metrica.impl.ob;

import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1425dh implements InterfaceC1481fk<C1398ch, C1541hq> {
    C1425dh() {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1541hq a(C1398ch c1398ch) {
        C1541hq c1541hq = new C1541hq();
        c1541hq.e = new int[c1398ch.b().size()];
        Iterator<Integer> it = c1398ch.b().iterator();
        int i = 0;
        while (it.hasNext()) {
            c1541hq.e[i] = it.next().intValue();
            i++;
        }
        c1541hq.d = c1398ch.c();
        c1541hq.c = c1398ch.d();
        c1541hq.b = c1398ch.e();
        return c1541hq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1398ch b(C1541hq c1541hq) {
        return new C1398ch(c1541hq.b, c1541hq.c, c1541hq.d, c1541hq.e);
    }
}
