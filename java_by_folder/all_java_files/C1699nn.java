package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1699nn {
    private _m a;
    private T<Location> b;
    private Location c;
    private long d;
    private C1741pd e;
    private Jn f;
    private C1983ym g;

    public C1699nn(_m _mVar, T<Location> t, Jn jn, C1983ym c1983ym) {
        this(_mVar, t, null, 0L, new C1741pd(), jn, c1983ym);
    }

    private void b() {
        this.f.a();
    }

    private void c(Location location) {
        this.b.a(location);
    }

    private boolean d(Location location) {
        return b(location) > this.a.b;
    }

    private boolean e(Location location) {
        return this.c == null || location.getTime() - this.c.getTime() >= 0;
    }

    private boolean f(Location location) {
        if (location == null || this.a == null) {
            return false;
        }
        if (this.c != null) {
            boolean zC = c();
            boolean zD = d(location);
            boolean zE = e(location);
            if ((!zC && !zD) || !zE) {
                return false;
            }
        }
        return true;
    }

    private void g(Location location) {
        this.c = location;
        this.d = System.currentTimeMillis();
    }

    public void a(Location location) {
        if (f(location)) {
            g(location);
            c(location);
            b();
            a();
        }
    }

    C1699nn(_m _mVar, T<Location> t, Location location, long j, C1741pd c1741pd, Jn jn, C1983ym c1983ym) {
        this.a = _mVar;
        this.b = t;
        this.c = location;
        this.d = j;
        this.e = c1741pd;
        this.f = jn;
        this.g = c1983ym;
    }

    private float b(Location location) {
        return location.distanceTo(this.c);
    }

    private boolean c() {
        return this.e.a(this.d, this.a.a, "isSavedLocationOutdated");
    }

    private void a() {
        this.g.a();
    }

    public void a(_m _mVar) {
        this.a = _mVar;
    }
}
