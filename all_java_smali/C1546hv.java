package com.yandex.metrica.impl.ob;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1546hv implements Iv<Vu> {
    private static final SparseArray<String> a = new Zu();
    private final C1888uv b;
    private final InterfaceC1752po c;
    private final InterfaceC1752po d;

    public C1546hv(C1888uv c1888uv, C1726oo c1726oo) {
        this.b = c1888uv;
        if (C1818sd.a(29)) {
            this.c = new _u(this, c1726oo);
            this.d = new C1358av(this, c1726oo);
        } else {
            this.c = new C1385bv(this, c1726oo);
            this.d = new C1412cv(this);
        }
    }

    private String e() {
        return (String) C1818sd.a(new Yu(this), this.b.i(), "getting network operator name", "TelephonyManager");
    }

    private String f() {
        return (String) C1818sd.a(new Xu(this), this.b.i(), "getting networkType", "TelephonyManager", "unknown");
    }

    private Integer g() {
        return (Integer) C1818sd.a(new C1438dv(this), this.b.i(), "getting phoneMcc", "TelephonyManager");
    }

    private Integer h() {
        return (Integer) C1818sd.a(new C1465ev(this), this.b.i(), "getting phoneMnc", "TelephonyManager");
    }

    Integer d() {
        return (Integer) C1818sd.a(new C1519gv(this), this.b.i(), "getting phoneLac", "TelephonyManager");
    }

    Integer c() {
        return (Integer) C1818sd.a(new C1492fv(this), this.b.i(), "getting phoneCellId", "TelephonyManager");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yandex.metrica.impl.ob.Iv
    public Vu a() {
        if (this.b.d()) {
            return Vu.r().c(d()).i(g()).j(h()).b(c()).b(e()).a(f()).a(0).a();
        }
        return null;
    }
}
