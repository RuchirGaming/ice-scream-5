package com.yandex.metrica.impl.ob;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mk implements InterfaceC1481fk<C1491fu, C1702nq.n> {
    private static final EnumMap<C1491fu.b, String> a = new EnumMap<>(C1491fu.b.class);
    private static final Map<String, C1491fu.b> b = new HashMap();

    static {
        a.put(C1491fu.b.WIFI, "wifi");
        a.put(C1491fu.b.CELL, "cell");
        b.put("wifi", C1491fu.b.WIFI);
        b.put("cell", C1491fu.b.CELL);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.n a(C1491fu c1491fu) {
        C1702nq.n nVar = new C1702nq.n();
        if (c1491fu.a != null) {
            nVar.b = new C1702nq.o();
            C1702nq.o oVar = nVar.b;
            C1491fu.a aVar = c1491fu.a;
            oVar.b = aVar.a;
            oVar.c = aVar.b;
        }
        if (c1491fu.b != null) {
            nVar.c = new C1702nq.o();
            C1702nq.o oVar2 = nVar.c;
            C1491fu.a aVar2 = c1491fu.b;
            oVar2.b = aVar2.a;
            oVar2.c = aVar2.b;
        }
        return nVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1491fu b(C1702nq.n nVar) {
        C1702nq.o oVar = nVar.b;
        C1491fu.a aVar = oVar != null ? new C1491fu.a(oVar.b, oVar.c) : null;
        C1702nq.o oVar2 = nVar.c;
        return new C1491fu(aVar, oVar2 != null ? new C1491fu.a(oVar2.b, oVar2.c) : null);
    }
}
