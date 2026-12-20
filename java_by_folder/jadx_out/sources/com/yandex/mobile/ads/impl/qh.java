package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class qh {
    private final qd a = new qd();
    private op b;
    private od c;
    private qf d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private a j;
    private long k;
    private boolean l;
    private boolean m;

    protected abstract boolean a(yk ykVar, long j, a aVar) throws InterruptedException, IOException;

    protected abstract long b(yk ykVar);

    static class a {
        le a;
        qf b;

        a() {
        }
    }

    final void a(od odVar, op opVar) {
        this.c = odVar;
        this.b = opVar;
        a(true);
    }

    protected void a(boolean z) {
        if (z) {
            this.j = new a();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    final void a(long j, long j2) {
        this.a.a();
        if (j == 0) {
            a(!this.l);
        } else if (this.h != 0) {
            long jB = b(j2);
            this.e = jB;
            this.d.a(jB);
            this.h = 2;
        }
    }

    final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        int i = this.h;
        byte b2 = 0;
        if (i == 0) {
            boolean zA = true;
            while (zA) {
                if (!this.a.a(ocVar)) {
                    this.h = 3;
                    return -1;
                }
                this.k = ocVar.c() - this.f;
                zA = a(this.a.c(), this.f, this.j);
                if (zA) {
                    this.f = ocVar.c();
                }
            }
            this.i = this.j.a.w;
            if (!this.m) {
                this.b.a(this.j.a);
                this.m = true;
            }
            if (this.j.b != null) {
                this.d = this.j.b;
            } else if (ocVar.d() == -1) {
                this.d = new b(b2);
            } else {
                qe qeVarB = this.a.b();
                this.d = new qa(this, this.f, ocVar.d(), qeVarB.h + qeVarB.i, qeVarB.c, (qeVarB.b & 4) != 0);
            }
            this.j = null;
            this.h = 2;
            this.a.d();
            return 0;
        }
        if (i == 1) {
            ocVar.b((int) this.f);
            this.h = 2;
            return 0;
        }
        if (i != 2) {
            throw new IllegalStateException();
        }
        long jA = this.d.a(ocVar);
        if (jA >= 0) {
            omVar.a = jA;
            return 1;
        }
        if (jA < -1) {
            c(-(jA + 2));
        }
        if (!this.l) {
            this.c.a(this.d.a());
            this.l = true;
        }
        if (this.k > 0 || this.a.a(ocVar)) {
            this.k = 0L;
            yk ykVarC = this.a.c();
            long jB = b(ykVarC);
            if (jB >= 0) {
                long j = this.g;
                if (j + jB >= this.e) {
                    long jA2 = a(j);
                    this.b.a(ykVarC, ykVarC.c());
                    this.b.a(jA2, 1, ykVarC.c(), 0, null);
                    this.e = -1L;
                }
            }
            this.g += jB;
            return 0;
        }
        this.h = 3;
        return -1;
    }

    protected final long a(long j) {
        return (j * 1000000) / ((long) this.i);
    }

    protected final long b(long j) {
        return (((long) this.i) * j) / 1000000;
    }

    protected void c(long j) {
        this.g = j;
    }

    private static final class b implements qf {
        @Override // com.yandex.mobile.ads.impl.qf
        public final long a(oc ocVar) {
            return -1L;
        }

        @Override // com.yandex.mobile.ads.impl.qf
        public final void a(long j) {
        }

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.qf
        public final on a() {
            return new on.b(C.TIME_UNSET);
        }
    }
}
