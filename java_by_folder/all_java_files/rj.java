package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class rj {
    private boolean c;
    private boolean d;
    private boolean e;
    private final yu a = new yu(0);
    private long f = C.TIME_UNSET;
    private long g = C.TIME_UNSET;
    private long h = C.TIME_UNSET;
    private final yk b = new yk();

    rj() {
    }

    public final boolean a() {
        return this.c;
    }

    public final int a(oc ocVar, om omVar, int i) throws InterruptedException, IOException {
        if (i <= 0) {
            return a(ocVar);
        }
        boolean z = this.e;
        long j = C.TIME_UNSET;
        if (!z) {
            long jD = ocVar.d();
            int iMin = (int) Math.min(112800L, jD);
            long j2 = jD - ((long) iMin);
            if (ocVar.c() != j2) {
                omVar.a = j2;
                return 1;
            }
            this.b.a(iMin);
            ocVar.a();
            ocVar.d(this.b.a, 0, iMin);
            yk ykVar = this.b;
            int iD = ykVar.d();
            for (int iC = ykVar.c() - 1; iC >= iD; iC--) {
                if (ykVar.a[iC] == 71) {
                    long jA = rm.a(ykVar, iC, i);
                    if (jA != C.TIME_UNSET) {
                        j = jA;
                        break;
                    }
                }
            }
            this.g = j;
            this.e = true;
            return 0;
        }
        if (this.g == C.TIME_UNSET) {
            return a(ocVar);
        }
        if (this.d) {
            long j3 = this.f;
            if (j3 == C.TIME_UNSET) {
                return a(ocVar);
            }
            this.h = this.a.b(this.g) - this.a.b(j3);
            return a(ocVar);
        }
        int iMin2 = (int) Math.min(112800L, ocVar.d());
        if (ocVar.c() != 0) {
            omVar.a = 0L;
            return 1;
        }
        this.b.a(iMin2);
        ocVar.a();
        ocVar.d(this.b.a, 0, iMin2);
        yk ykVar2 = this.b;
        int iC2 = ykVar2.c();
        for (int iD2 = ykVar2.d(); iD2 < iC2; iD2++) {
            if (ykVar2.a[iD2] == 71) {
                long jA2 = rm.a(ykVar2, iD2, i);
                if (jA2 != C.TIME_UNSET) {
                    j = jA2;
                    break;
                }
            }
        }
        this.f = j;
        this.d = true;
        return 0;
    }

    public final long b() {
        return this.h;
    }

    public final yu c() {
        return this.a;
    }

    private int a(oc ocVar) {
        this.b.a(yw.f);
        this.c = true;
        ocVar.a();
        return 0;
    }
}
