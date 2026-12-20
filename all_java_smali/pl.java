package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pl implements pj {
    private final long a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final long[] f;

    public static pl a(long j, long j2, ol olVar, yk ykVar) {
        int iU;
        int i = olVar.g;
        int i2 = olVar.d;
        int iO = ykVar.o();
        if ((iO & 1) != 1 || (iU = ykVar.u()) == 0) {
            return null;
        }
        long jB = yw.b(iU, ((long) i) * 1000000, i2);
        if ((iO & 6) != 6) {
            return new pl(j2, olVar.c, jB);
        }
        long jM = ykVar.m();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = ykVar.g();
        }
        if (j != -1) {
            long j3 = j2 + jM;
            if (j != j3) {
                ye.c("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new pl(j2, olVar.c, jB, jM, jArr);
    }

    private pl(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private pl(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return this.f != null;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        if (!a()) {
            return new on.a(new oo(0L, this.a + ((long) this.b)));
        }
        long jA = yw.a(j, 0L, this.c);
        double d = jA;
        Double.isNaN(d);
        double d2 = this.c;
        Double.isNaN(d2);
        double d3 = (d * 100.0d) / d2;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i = (int) d3;
                long[] jArr = (long[]) xu.b(this.f);
                double d5 = jArr[i];
                double d6 = i == 99 ? 256.0d : jArr[i + 1];
                double d7 = i;
                Double.isNaN(d7);
                Double.isNaN(d5);
                Double.isNaN(d5);
                d4 = d5 + ((d3 - d7) * (d6 - d5));
            }
        }
        double d8 = this.d;
        Double.isNaN(d8);
        return new on.a(new oo(jA, this.a + yw.a(Math.round((d4 / 256.0d) * d8), this.b, this.d - 1)));
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c(long j) {
        double d;
        long j2 = j - this.a;
        if (!a() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) xu.b(this.f);
        double d2 = j2;
        Double.isNaN(d2);
        double d3 = this.d;
        Double.isNaN(d3);
        double d4 = (d2 * 256.0d) / d3;
        int iA = yw.a(jArr, (long) d4, true);
        long jA = a(iA);
        long j3 = jArr[iA];
        int i = iA + 1;
        long jA2 = a(i);
        long j4 = iA == 99 ? 256L : jArr[i];
        if (j3 == j4) {
            d = 0.0d;
        } else {
            double d5 = j3;
            Double.isNaN(d5);
            double d6 = j4 - j3;
            Double.isNaN(d6);
            d = (d4 - d5) / d6;
        }
        double d7 = jA2 - jA;
        Double.isNaN(d7);
        return jA + Math.round(d * d7);
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.c;
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c() {
        return this.e;
    }

    private long a(int i) {
        return (this.c * ((long) i)) / 100;
    }
}
