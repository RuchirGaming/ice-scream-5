package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ow implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ow$7hjZ5dpEJxYvOWPuQryHLXChBH8
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return ow.b();
        }
    };
    private od g;
    private boolean i;
    private long j;
    private int k;
    private int l;
    private int m;
    private long n;
    private boolean o;
    private ov p;
    private oz q;
    private final yk b = new yk(4);
    private final yk c = new yk(9);
    private final yk d = new yk(11);
    private final yk e = new yk();
    private final ox f = new ox();
    private int h = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] b() {
        return new ob[]{new ow()};
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        ocVar.d(this.b.a, 0, 3);
        this.b.c(0);
        if (this.b.k() != 4607062) {
            return false;
        }
        ocVar.d(this.b.a, 0, 2);
        this.b.c(0);
        if ((this.b.h() & 250) != 0) {
            return false;
        }
        ocVar.d(this.b.a, 0, 4);
        this.b.c(0);
        int iO = this.b.o();
        ocVar.a();
        ocVar.c(iO);
        ocVar.d(this.b.a, 0, 4);
        this.b.c(0);
        return this.b.o() == 0;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.g = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.h = 1;
        this.i = false;
        this.k = 0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0004 A[SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        long j;
        boolean zB;
        boolean z;
        while (true) {
            int i = this.h;
            boolean z2 = true;
            if (i == 1) {
                if (ocVar.a(this.c.a, 0, 9, true)) {
                    this.c.c(0);
                    this.c.d(4);
                    int iG = this.c.g();
                    boolean z3 = (iG & 4) != 0;
                    boolean z4 = (iG & 1) != 0;
                    if (z3 && this.p == null) {
                        this.p = new ov(this.g.a(8));
                    }
                    if (z4 && this.q == null) {
                        this.q = new oz(this.g.a(9));
                    }
                    this.g.a();
                    this.k = (this.c.o() - 9) + 4;
                    this.h = 2;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return -1;
                }
            } else if (i == 2) {
                ocVar.b(this.k);
                this.k = 0;
                this.h = 3;
            } else if (i == 3) {
                if (ocVar.a(this.d.a, 0, 11, true)) {
                    this.d.c(0);
                    this.l = this.d.g();
                    this.m = this.d.k();
                    this.n = this.d.k();
                    this.n = (((long) (this.d.g() << 24)) | this.n) * 1000;
                    this.d.d(3);
                    this.h = 4;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return -1;
                }
            } else {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                if (this.i) {
                    j = this.j + this.n;
                } else {
                    j = this.f.a() == C.TIME_UNSET ? 0L : this.n;
                }
                if (this.l == 8 && this.p != null) {
                    a();
                    zB = this.p.b(b(ocVar), j);
                } else if (this.l == 9 && this.q != null) {
                    a();
                    zB = this.q.b(b(ocVar), j);
                } else {
                    if (this.l == 18 && !this.o) {
                        zB = this.f.b(b(ocVar), j);
                        long jA = this.f.a();
                        if (jA != C.TIME_UNSET) {
                            this.g.a(new on.b(jA));
                            this.o = true;
                        }
                    } else {
                        ocVar.b(this.m);
                        zB = false;
                        z = false;
                    }
                    if (!this.i && zB) {
                        this.i = true;
                        this.j = this.f.a() == C.TIME_UNSET ? -this.n : 0L;
                    }
                    this.k = 4;
                    this.h = 2;
                    if (z) {
                        return 0;
                    }
                }
                z = true;
                if (!this.i) {
                    this.i = true;
                    this.j = this.f.a() == C.TIME_UNSET ? -this.n : 0L;
                }
                this.k = 4;
                this.h = 2;
                if (z) {
                    return 0;
                }
            }
        }
    }

    private yk b(oc ocVar) throws InterruptedException, IOException {
        if (this.m > this.e.a.length) {
            yk ykVar = this.e;
            ykVar.a(new byte[Math.max(ykVar.a.length * 2, this.m)], 0);
        } else {
            this.e.c(0);
        }
        this.e.b(this.m);
        ocVar.b(this.e.a, 0, this.m);
        return this.e;
    }

    private void a() {
        if (this.o) {
            return;
        }
        this.g.a(new on.b(C.TIME_UNSET));
        this.o = true;
    }
}
