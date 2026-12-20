package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pk implements pj {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    public static pk a(long j, long j2, ol olVar, yk ykVar) {
        int iG;
        ykVar.d(10);
        int iO = ykVar.o();
        if (iO <= 0) {
            return null;
        }
        int i = olVar.d;
        long jB = yw.b(iO, 1000000 * ((long) (i >= 32000 ? 1152 : 576)), i);
        int iH = ykVar.h();
        int iH2 = ykVar.h();
        int iH3 = ykVar.h();
        ykVar.d(2);
        long j3 = j2 + ((long) olVar.c);
        long[] jArr = new long[iH];
        long[] jArr2 = new long[iH];
        int i2 = 0;
        long j4 = j2;
        while (i2 < iH) {
            int i3 = iH2;
            long j5 = j3;
            jArr[i2] = (((long) i2) * jB) / ((long) iH);
            jArr2[i2] = Math.max(j4, j5);
            if (iH3 == 1) {
                iG = ykVar.g();
            } else if (iH3 == 2) {
                iG = ykVar.h();
            } else if (iH3 == 3) {
                iG = ykVar.k();
            } else {
                if (iH3 != 4) {
                    return null;
                }
                iG = ykVar.u();
            }
            j4 += (long) (iG * i3);
            i2++;
            j3 = j5;
            iH2 = i3;
        }
        if (j != -1 && j != j4) {
            ye.c("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new pk(jArr, jArr2, jB, j4);
    }

    private pk(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        int iA = yw.a(this.a, j, true);
        oo ooVar = new oo(this.a[iA], this.b[iA]);
        if (ooVar.b < j) {
            long[] jArr = this.a;
            if (iA != jArr.length - 1) {
                int i = iA + 1;
                return new on.a(ooVar, new oo(jArr[i], this.b[i]));
            }
        }
        return new on.a(ooVar);
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c(long j) {
        return this.a[yw.a(this.b, j, true)];
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.c;
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c() {
        return this.d;
    }
}
