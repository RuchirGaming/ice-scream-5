package com.yandex.metrica.impl.ob;

import android.location.LocationManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1802rn {
    public final C2009zm a;
    public final C1411cu b;
    public final LocationManager c;
    public final _m d;
    public final Jn e;
    public final C1983ym f;

    C1802rn(C2009zm c2009zm, C1411cu c1411cu, _m _mVar, LocationManager locationManager, Jn jn, C1983ym c1983ym) {
        this.a = c2009zm;
        this.b = c1411cu;
        this.d = _mVar;
        this.c = locationManager;
        this.e = jn;
        this.f = c1983ym;
    }

    public static C1802rn a(Dn dn, Jn jn, C1983ym c1983ym, LocationManager locationManager) {
        return new C1802rn(dn.a, dn.b, dn.c, locationManager, jn, c1983ym);
    }
}
