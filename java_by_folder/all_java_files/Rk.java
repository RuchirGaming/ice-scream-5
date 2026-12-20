package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rk implements InterfaceC1774qk<At.b, C1702nq.a.b> {
    private static final Map<Integer, At.b.a> a;
    private static final Map<At.b.a, Integer> b;
    private static final Map<Integer, At.b.EnumC0185b> c;
    private static final Map<At.b.EnumC0185b, Integer> d;
    private static final Map<Integer, At.b.c> e;
    private static final Map<At.b.c, Integer> f;
    private static final Map<Integer, At.b.d> g;
    private static final Map<At.b.d, Integer> h;

    static {
        HashMap map = new HashMap();
        map.put(1, At.b.a.ALL_MATCHES);
        map.put(2, At.b.a.FIRST_MATCH);
        map.put(3, At.b.a.MATCH_LOST);
        a = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put(At.b.a.ALL_MATCHES, 1);
        map2.put(At.b.a.FIRST_MATCH, 2);
        map2.put(At.b.a.MATCH_LOST, 3);
        b = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        map3.put(1, At.b.EnumC0185b.AGGRESSIVE);
        map3.put(2, At.b.EnumC0185b.STICKY);
        c = Collections.unmodifiableMap(map3);
        HashMap map4 = new HashMap();
        map4.put(At.b.EnumC0185b.AGGRESSIVE, 1);
        map4.put(At.b.EnumC0185b.STICKY, 2);
        d = Collections.unmodifiableMap(map4);
        HashMap map5 = new HashMap();
        map5.put(1, At.b.c.ONE_AD);
        map5.put(2, At.b.c.FEW_AD);
        map5.put(3, At.b.c.MAX_AD);
        e = Collections.unmodifiableMap(map5);
        HashMap map6 = new HashMap();
        map6.put(At.b.c.ONE_AD, 1);
        map6.put(At.b.c.FEW_AD, 2);
        map6.put(At.b.c.MAX_AD, 3);
        f = Collections.unmodifiableMap(map6);
        HashMap map7 = new HashMap();
        map7.put(1, At.b.d.LOW_POWER);
        map7.put(2, At.b.d.BALANCED);
        map7.put(3, At.b.d.LOW_LATENCY);
        g = Collections.unmodifiableMap(map7);
        HashMap map8 = new HashMap();
        map8.put(At.b.d.LOW_POWER, 1);
        map8.put(At.b.d.BALANCED, 2);
        map8.put(At.b.d.LOW_LATENCY, 3);
        h = Collections.unmodifiableMap(map8);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.b a(At.b bVar) {
        C1702nq.a.b bVar2 = new C1702nq.a.b();
        bVar2.b = b.get(bVar.a).intValue();
        bVar2.c = d.get(bVar.b).intValue();
        bVar2.d = f.get(bVar.c).intValue();
        bVar2.e = h.get(bVar.d).intValue();
        bVar2.f = bVar.e;
        return bVar2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At.b b(C1702nq.a.b bVar) {
        return new At.b(a.get(Integer.valueOf(bVar.b)), c.get(Integer.valueOf(bVar.c)), e.get(Integer.valueOf(bVar.d)), g.get(Integer.valueOf(bVar.e)), bVar.f);
    }
}
