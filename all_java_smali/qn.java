package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qn implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$qn$GVyGw8kViVDU-7Bx7rAtCusmNXg
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return qn.a();
        }
    };
    private final int b;
    private final qo c;
    private final yk d;
    private final yk e;
    private final yj f;
    private od g;
    private long h;
    private long i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new qn()};
    }

    public qn() {
        this(0);
    }

    public qn(int i) {
        this.b = i;
        this.c = new qo();
        this.d = new yk(2048);
        this.j = -1;
        this.i = -1L;
        yk ykVar = new yk(10);
        this.e = ykVar;
        this.f = new yj(ykVar.a);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        int iB = b(ocVar);
        int i = iB;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ocVar.d(this.e.a, 0, 2);
                this.e.c(0);
                if (!qo.a(this.e.h())) {
                    break;
                }
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ocVar.d(this.e.a, 0, 4);
                this.f.a(14);
                int iC = this.f.c(13);
                if (iC <= 6) {
                    return false;
                }
                ocVar.c(iC - 6);
                i3 += iC;
            }
            ocVar.a();
            i++;
            if (i - iB >= 8192) {
                return false;
            }
            ocVar.c(i);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.g = odVar;
        this.c.a(odVar, new rl.d(0, 1));
        odVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.l = false;
        this.c.a();
        this.h = j2;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        long jD = ocVar.d();
        boolean z = ((this.b & 1) == 0 || jD == -1) ? false : true;
        if (z && !this.k) {
            this.j = -1;
            ocVar.a();
            long j = 0;
            if (ocVar.c() == 0) {
                b(ocVar);
            }
            int i = 0;
            while (ocVar.b(this.e.a, 0, 2, true)) {
                try {
                    this.e.c(0);
                    if (!qo.a(this.e.h())) {
                        i = 0;
                        break;
                    }
                    if (!ocVar.b(this.e.a, 0, 4, true)) {
                        break;
                    }
                    this.f.a(14);
                    int iC = this.f.c(13);
                    if (iC <= 6) {
                        this.k = true;
                        throw new lk("Malformed ADTS stream");
                    }
                    j += (long) iC;
                    i++;
                    if (i == 1000 || !ocVar.a(iC - 6, true)) {
                        break;
                        break;
                    }
                } catch (EOFException unused) {
                }
            }
            ocVar.a();
            if (i > 0) {
                this.j = (int) (j / ((long) i));
            } else {
                this.j = -1;
            }
            this.k = true;
        }
        int iA = ocVar.a(this.d.a, 0, 2048);
        boolean z2 = iA == -1;
        if (!this.m) {
            boolean z3 = z && this.j > 0;
            if (!z3 || this.c.c() != C.TIME_UNSET || z2) {
                od odVar = (od) xu.b(this.g);
                if (z3 && this.c.c() != C.TIME_UNSET) {
                    odVar.a(new nx(jD, this.i, (int) ((((long) (this.j * 8)) * 1000000) / this.c.c()), this.j));
                } else {
                    odVar.a(new on.b(C.TIME_UNSET));
                }
                this.m = true;
            }
        }
        if (z2) {
            return -1;
        }
        this.d.c(0);
        this.d.b(iA);
        if (!this.l) {
            this.c.a(this.h, 4);
            this.l = true;
        }
        this.c.a(this.d);
        return 0;
    }

    private int b(oc ocVar) throws InterruptedException, IOException {
        int i = 0;
        while (true) {
            ocVar.d(this.e.a, 0, 10);
            this.e.c(0);
            if (this.e.k() != 4801587) {
                break;
            }
            this.e.d(3);
            int iT = this.e.t();
            i += iT + 10;
            ocVar.c(iT);
        }
        ocVar.a();
        ocVar.c(i);
        if (this.i == -1) {
            this.i = i;
        }
        return i;
    }
}
