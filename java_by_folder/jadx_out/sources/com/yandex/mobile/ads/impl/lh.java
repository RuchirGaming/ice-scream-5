package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lh {
    public final tj a;
    public final Object b;
    public final tr[] c;
    public boolean d;
    public boolean e;
    public li f;
    private final boolean[] g;
    private final lq[] h;
    private final vy i;
    private final tk j;
    private lh k;
    private tv l = tv.a;
    private vz m;
    private long n;

    public lh(lq[] lqVarArr, long j, vy vyVar, wb wbVar, tk tkVar, li liVar, vz vzVar) {
        this.h = lqVarArr;
        this.n = j;
        this.i = vyVar;
        this.j = tkVar;
        this.b = liVar.a.a;
        this.f = liVar;
        this.m = vzVar;
        this.c = new tr[lqVarArr.length];
        this.g = new boolean[lqVarArr.length];
        tk.a aVar = liVar.a;
        long j2 = liVar.d;
        tj tjVarA = tkVar.a(aVar, wbVar);
        if (j2 != C.TIME_UNSET && j2 != Long.MIN_VALUE) {
            tjVarA = new tg(tjVarA, j2);
        }
        this.a = tjVarA;
    }

    public final long a() {
        return this.n;
    }

    public final void b() {
        this.n = 0L;
    }

    public final long c() {
        return this.f.b + this.n;
    }

    public final boolean d() {
        if (this.d) {
            return !this.e || this.a.d() == Long.MIN_VALUE;
        }
        return false;
    }

    public final long e() {
        if (!this.d) {
            return this.f.b;
        }
        long jD = this.e ? this.a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f.e : jD;
    }

    public final long f() {
        if (this.d) {
            return this.a.e();
        }
        return 0L;
    }

    public final void a(float f) throws kz {
        this.d = true;
        this.l = this.a.b();
        long jA = a(b(f), this.f.b);
        this.n += this.f.b - jA;
        li liVar = this.f;
        if (jA != liVar.b) {
            liVar = new li(liVar.a, jA, liVar.c, liVar.d, liVar.e, liVar.f, liVar.g);
        }
        this.f = liVar;
    }

    public final void g() {
        xu.b(m());
    }

    public final void c(long j) {
        xu.b(m());
        this.a.b(j - this.n);
    }

    public final vz b(float f) throws kz {
        vz vzVarA = this.i.a(this.h, this.l);
        for (vv vvVar : vzVarA.c.a()) {
            if (vvVar != null) {
                vvVar.a(f);
            }
        }
        return vzVarA;
    }

    public final long a(vz vzVar, long j) {
        return a(vzVar, j, false, new boolean[this.h.length]);
    }

    public final long a(vz vzVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= vzVar.a) {
                break;
            }
            boolean[] zArr2 = this.g;
            if (z || !vzVar.a(this.m, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        a(this.c);
        this.m = vzVar;
        l();
        vw vwVar = vzVar.c;
        long jA = this.a.a(vwVar.a(), this.g, this.c, zArr, j);
        b(this.c);
        this.e = false;
        int i2 = 0;
        while (true) {
            tr[] trVarArr = this.c;
            if (i2 >= trVarArr.length) {
                return jA;
            }
            if (trVarArr[i2] != null) {
                xu.b(vzVar.a(i2));
                if (this.h[i2].a() != 6) {
                    this.e = true;
                }
            } else {
                xu.b(vwVar.a(i2) == null);
            }
            i2++;
        }
    }

    public final void h() {
        long j = this.f.d;
        tk tkVar = this.j;
        tj tjVar = this.a;
        try {
            if (j != C.TIME_UNSET && j != Long.MIN_VALUE) {
                tkVar.a(((tg) tjVar).a);
            } else {
                tkVar.a(tjVar);
            }
        } catch (RuntimeException e) {
            ye.b("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final void a(lh lhVar) {
        if (lhVar == this.k) {
            return;
        }
        this.k = lhVar;
        l();
    }

    public final lh i() {
        return this.k;
    }

    public final tv j() {
        return this.l;
    }

    public final vz k() {
        return this.m;
    }

    private void l() {
        if (m()) {
            for (int i = 0; i < this.m.a; i++) {
                boolean zA = this.m.a(i);
                vv vvVarA = this.m.c.a(i);
                if (zA && vvVarA != null) {
                    vvVarA.a();
                }
            }
        }
    }

    private void a(tr[] trVarArr) {
        int i = 0;
        while (true) {
            lq[] lqVarArr = this.h;
            if (i >= lqVarArr.length) {
                return;
            }
            if (lqVarArr[i].a() == 6) {
                trVarArr[i] = null;
            }
            i++;
        }
    }

    private void b(tr[] trVarArr) {
        int i = 0;
        while (true) {
            lq[] lqVarArr = this.h;
            if (i >= lqVarArr.length) {
                return;
            }
            if (lqVarArr[i].a() == 6 && this.m.a(i)) {
                trVarArr[i] = new th();
            }
            i++;
        }
    }

    private boolean m() {
        return this.k == null;
    }

    public final long a(long j) {
        return j + this.n;
    }

    public final long b(long j) {
        return j - this.n;
    }
}
