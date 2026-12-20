package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gk implements InterfaceC1481fk<Xc, C1648lq> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1648lq a(Xc xc) {
        C1648lq c1648lq = new C1648lq();
        c1648lq.b = a(xc.a);
        c1648lq.c = xc.b;
        return c1648lq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Xc b(C1648lq c1648lq) {
        return new Xc(a(c1648lq.b), c1648lq.c);
    }

    private C1648lq.a a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        C1648lq.a aVar = new C1648lq.a();
        aVar.b = new C1648lq.a.C0191a[map.size()];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            C1648lq.a.C0191a c0191a = new C1648lq.a.C0191a();
            c0191a.c = entry.getKey();
            c0191a.d = entry.getValue();
            aVar.b[i] = c0191a;
            i++;
        }
        return aVar;
    }

    private Map<String, String> a(C1648lq.a aVar) {
        if (aVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (C1648lq.a.C0191a c0191a : aVar.b) {
            map.put(c0191a.c, c0191a.d);
        }
        return map;
    }
}
