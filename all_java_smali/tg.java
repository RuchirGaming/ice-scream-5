package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tg implements tj, tj.a {
    public final tj a;
    long c;
    private tj.a d;
    private a[] e = new a[0];
    private long f = 0;
    long b = 0;

    public tg(tj tjVar, long j) {
        this.a = tjVar;
        this.c = j;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void a(tj.a aVar, long j) {
        this.d = aVar;
        this.a.a(this, j);
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void e_() throws IOException {
        this.a.e_();
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final tv b() {
        return this.a.b();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(vv[] vvVarArr, boolean[] zArr, tr[] trVarArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.e = new a[trVarArr.length];
        tr[] trVarArr2 = new tr[trVarArr.length];
        int i = 0;
        while (true) {
            tr trVar = null;
            if (i >= trVarArr.length) {
                break;
            }
            a[] aVarArr = this.e;
            aVarArr[i] = (a) trVarArr[i];
            if (aVarArr[i] != null) {
                trVar = aVarArr[i].a;
            }
            trVarArr2[i] = trVar;
            i++;
        }
        long jA = this.a.a(vvVarArr, zArr, trVarArr2, zArr2, j);
        boolean z2 = true;
        if (g()) {
            long j3 = this.b;
            if (j != j3) {
                j2 = C.TIME_UNSET;
            } else {
                if (j3 == 0) {
                    z = false;
                    break;
                }
                int length = vvVarArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    vv vvVar = vvVarArr[i2];
                    if (vvVar != null && !yh.a(vvVar.e().i)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                if (z) {
                    j2 = jA;
                } else {
                    j2 = C.TIME_UNSET;
                }
            }
        } else {
            j2 = C.TIME_UNSET;
        }
        this.f = j2;
        if (jA != j) {
            if (jA >= this.b) {
                long j4 = this.c;
                if (j4 != Long.MIN_VALUE && jA > j4) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        xu.b(z2);
        for (int i3 = 0; i3 < trVarArr.length; i3++) {
            if (trVarArr2[i3] == null) {
                this.e[i3] = null;
            } else {
                a[] aVarArr2 = this.e;
                if (aVarArr2[i3] == null || aVarArr2[i3].a != trVarArr2[i3]) {
                    this.e[i3] = new a(trVarArr2[i3]);
                }
            }
            trVarArr[i3] = this.e[i3];
        }
        return jA;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final void a(long j, boolean z) {
        this.a.a(j, z);
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long c() {
        if (g()) {
            long j = this.f;
            this.f = C.TIME_UNSET;
            long jC = c();
            return jC != C.TIME_UNSET ? jC : j;
        }
        long jC2 = this.a.c();
        if (jC2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = true;
        xu.b(jC2 >= this.b);
        long j2 = this.c;
        if (j2 != Long.MIN_VALUE && jC2 > j2) {
            z = false;
        }
        xu.b(z);
        return jC2;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long d() {
        long jD = this.a.d();
        if (jD != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || jD < j) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(long j) {
        this.f = C.TIME_UNSET;
        boolean z = false;
        for (a aVar : this.e) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jA = this.a.a(j);
        if (jA == j) {
            z = true;
        } else if (jA >= this.b) {
            long j2 = this.c;
            if (j2 == Long.MIN_VALUE || jA <= j2) {
                z = true;
            }
        }
        xu.b(z);
        return jA;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long a(long j, lt ltVar) {
        long j2 = this.b;
        if (j == j2) {
            return j2;
        }
        long jA = yw.a(ltVar.f, 0L, j - this.b);
        long j3 = ltVar.g;
        long j4 = this.c;
        long jA2 = yw.a(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jA != ltVar.f || jA2 != ltVar.g) {
            ltVar = new lt(jA, jA2);
        }
        return this.a.a(j, ltVar);
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final long e() {
        long jE = this.a.e();
        if (jE != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || jE < j) {
                return jE;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final boolean b(long j) {
        return this.a.b(j);
    }

    @Override // com.yandex.mobile.ads.impl.tj
    public final boolean f() {
        return this.a.f();
    }

    @Override // com.yandex.mobile.ads.impl.tj.a
    public final void a(tj tjVar) {
        ((tj.a) xu.b(this.d)).a((tj) this);
    }

    final boolean g() {
        return this.f != C.TIME_UNSET;
    }

    private final class a implements tr {
        public final tr a;
        private boolean c;

        public a(tr trVar) {
            this.a = trVar;
        }

        public final void a() {
            this.c = false;
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final boolean b() {
            return !tg.this.g() && this.a.b();
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final void c() throws IOException {
            this.a.c();
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final int a(lf lfVar, ne neVar, boolean z) {
            if (tg.this.g()) {
                return -3;
            }
            if (this.c) {
                neVar.a_(4);
                return -4;
            }
            int iA = this.a.a(lfVar, neVar, z);
            if (iA == -5) {
                le leVar = (le) xu.b(lfVar.c);
                if (leVar.y != 0 || leVar.z != 0) {
                    lfVar.c = leVar.a(tg.this.b != 0 ? 0 : leVar.y, tg.this.c == Long.MIN_VALUE ? leVar.z : 0);
                }
                return -5;
            }
            if (tg.this.c == Long.MIN_VALUE || ((iA != -4 || neVar.d < tg.this.c) && !(iA == -3 && tg.this.d() == Long.MIN_VALUE && !neVar.c))) {
                return iA;
            }
            neVar.a();
            neVar.a_(4);
            this.c = true;
            return -4;
        }

        @Override // com.yandex.mobile.ads.impl.tr
        public final int a(long j) {
            if (tg.this.g()) {
                return -3;
            }
            return this.a.a(j);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ts.a
    public final /* synthetic */ void a(ts tsVar) {
        ((tj.a) xu.b(this.d)).a(this);
    }
}
