package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1513gp {
    private static Map<EnumC1919wa, Integer> a;
    private static final C1513gp b;
    private final InterfaceC1674mp c;
    private final InterfaceC1882up d;
    private final InterfaceC1406cp e;
    private final InterfaceC1540hp f;
    private final InterfaceC1647lp g;
    private final InterfaceC1701np h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gp$a */
    public static class a {
        private InterfaceC1674mp a;
        private InterfaceC1882up b;
        private InterfaceC1406cp c;
        private InterfaceC1540hp d;
        private InterfaceC1647lp e;
        private InterfaceC1701np f;

        private a(C1513gp c1513gp) {
            this.a = c1513gp.c;
            this.b = c1513gp.d;
            this.c = c1513gp.e;
            this.d = c1513gp.f;
            this.e = c1513gp.g;
            this.f = c1513gp.h;
        }

        public a a(InterfaceC1674mp interfaceC1674mp) {
            this.a = interfaceC1674mp;
            return this;
        }

        public a a(InterfaceC1882up interfaceC1882up) {
            this.b = interfaceC1882up;
            return this;
        }

        public a a(InterfaceC1406cp interfaceC1406cp) {
            this.c = interfaceC1406cp;
            return this;
        }

        public a a(InterfaceC1540hp interfaceC1540hp) {
            this.d = interfaceC1540hp;
            return this;
        }

        public a a(InterfaceC1647lp interfaceC1647lp) {
            this.e = interfaceC1647lp;
            return this;
        }

        public a a(InterfaceC1701np interfaceC1701np) {
            this.f = interfaceC1701np;
            return this;
        }

        public C1513gp a() {
            return new C1513gp(this);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(EnumC1919wa.FIRST_OCCURRENCE, 1);
        map.put(EnumC1919wa.NON_FIRST_OCCURENCE, 0);
        map.put(EnumC1919wa.UNKNOWN, -1);
        a = Collections.unmodifiableMap(map);
        b = new C1513gp(new C1804rp(), new C1830sp(), new C1727op(), new C1779qp(), new C1566ip(), new C1593jp());
    }

    private C1513gp(a aVar) {
        this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f);
    }

    public static C1513gp b() {
        return b;
    }

    public C1353aq.e.a a(C1459ep c1459ep, C1650ls c1650ls) {
        C1353aq.e.a aVar = new C1353aq.e.a();
        C1353aq.e.a.b bVarA = this.h.a(c1459ep.o, c1459ep.p, c1459ep.i, c1459ep.h, c1459ep.q);
        C1353aq.b bVarA2 = this.g.a(c1459ep.g);
        C1353aq.e.a.C0187a c0187aA = a(c1459ep.m);
        if (bVarA != null) {
            aVar.i = bVarA;
        }
        if (bVarA2 != null) {
            aVar.h = bVarA2;
        }
        String strA = this.c.a(c1459ep.a);
        if (strA != null) {
            aVar.f = strA;
        }
        aVar.g = this.d.a(c1459ep, c1650ls);
        String str = c1459ep.l;
        if (str != null) {
            aVar.j = str;
        }
        if (c0187aA != null) {
            aVar.k = c0187aA;
        }
        Integer numA = this.f.a(c1459ep);
        if (numA != null) {
            aVar.e = numA.intValue();
        }
        Integer num = c1459ep.c;
        if (num != null) {
            aVar.c = num.intValue();
        }
        Integer num2 = c1459ep.d;
        if (num2 != null) {
            aVar.q = num2.intValue();
        }
        Integer num3 = c1459ep.e;
        if (num3 != null) {
            aVar.r = num3.intValue();
        }
        Long l = c1459ep.f;
        if (l != null) {
            aVar.d = l.longValue();
        }
        Integer num4 = c1459ep.n;
        if (num4 != null) {
            aVar.l = num4.intValue();
        }
        aVar.m = this.e.a(c1459ep.s);
        aVar.n = b(c1459ep.g);
        String str2 = c1459ep.r;
        if (str2 != null) {
            aVar.o = str2.getBytes();
        }
        EnumC1919wa enumC1919wa = c1459ep.t;
        Integer num5 = enumC1919wa != null ? a.get(enumC1919wa) : null;
        if (num5 != null) {
            aVar.p = num5.intValue();
        }
        C1996z.a.EnumC0200a enumC0200a = c1459ep.u;
        if (enumC0200a != null) {
            aVar.s = C1947xc.a(enumC0200a);
        }
        C1377bn.a aVar2 = c1459ep.v;
        int iA = aVar2 != null ? C1947xc.a(aVar2) : 3;
        Integer num6 = c1459ep.w;
        if (num6 != null) {
            aVar.u = num6.intValue();
        }
        aVar.t = iA;
        Integer num7 = c1459ep.x;
        aVar.v = num7 == null ? 0 : num7.intValue();
        return aVar;
    }

    int b(String str) {
        if (str == null) {
            return -1;
        }
        try {
            Lx.a aVar = new Lx.a(str);
            return new C1927wi().a(Boolean.valueOf(aVar.getBoolean("enabled"))).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    private C1513gp(InterfaceC1674mp interfaceC1674mp, InterfaceC1882up interfaceC1882up, InterfaceC1406cp interfaceC1406cp, InterfaceC1540hp interfaceC1540hp, InterfaceC1647lp interfaceC1647lp, InterfaceC1701np interfaceC1701np) {
        this.c = interfaceC1674mp;
        this.d = interfaceC1882up;
        this.e = interfaceC1406cp;
        this.f = interfaceC1540hp;
        this.g = interfaceC1647lp;
        this.h = interfaceC1701np;
    }

    public static a a() {
        return new a();
    }

    C1353aq.e.a.C0187a a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            com.yandex.metrica.s sVarA = C1522gy.a(str);
            C1353aq.e.a.C0187a c0187a = new C1353aq.e.a.C0187a();
            if (!TextUtils.isEmpty(sVarA.c())) {
                c0187a.b = sVarA.c();
            }
            if (!TextUtils.isEmpty(sVarA.b())) {
                c0187a.c = sVarA.b();
            }
            if (!C1818sd.c(sVarA.a())) {
                c0187a.d = Lx.b(sVarA.a());
            }
            return c0187a;
        } catch (Throwable unused) {
            return null;
        }
    }
}
