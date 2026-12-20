package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vq extends vr {
    private final a d;
    private final long e;
    private final long f;
    private final long g;
    private final float h;
    private final long i;
    private final xw j;
    private float k;
    private int l;
    private int m;
    private long n;

    private interface a {
    }

    /* synthetic */ vq(tu tuVar, int[] iArr, a aVar, long j, long j2, long j3, float f, long j4, xw xwVar, byte b2) {
        this(tuVar, iArr, aVar, j, j2, j3, f, j4, xwVar);
    }

    public static class c implements vv.b {
        private final wd a;
        private final int b;
        private final int c;
        private final int d;
        private final float e;
        private final float f;
        private final long g;
        private final xw h;

        public c() {
            this(xw.a);
        }

        private c(xw xwVar) {
            this(xwVar, (byte) 0);
        }

        @Deprecated
        private c(xw xwVar, byte b) {
            this.a = null;
            this.b = 10000;
            this.c = 25000;
            this.d = 25000;
            this.e = 0.7f;
            this.f = 0.75f;
            this.g = 2000L;
            this.h = xwVar;
        }

        @Override // com.yandex.mobile.ads.impl.vv.b
        public final vv[] a(vv.a[] aVarArr, wd wdVar) {
            int i;
            ArrayList arrayList;
            vv.a[] aVarArr2 = aVarArr;
            wd wdVar2 = this.a;
            if (wdVar2 == null) {
                wdVar2 = wdVar;
            }
            vv[] vvVarArr = new vv[aVarArr2.length];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = 1;
                if (i2 >= aVarArr2.length) {
                    break;
                }
                vv.a aVar = aVarArr2[i2];
                if (aVar != null && aVar.b.length == 1) {
                    vvVarArr[i2] = new vt(aVar.a, aVar.b[0], aVar.c, aVar.d);
                    int i4 = aVar.a.a(aVar.b[0]).e;
                    if (i4 != -1) {
                        i3 += i4;
                    }
                }
                i2++;
            }
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (i5 < aVarArr2.length) {
                vv.a aVar2 = aVarArr2[i5];
                if (aVar2 == null || aVar2.b.length <= i) {
                    arrayList = arrayList2;
                } else {
                    vq vqVar = new vq(aVar2.a, aVar2.b, new b(wdVar2, this.e, i3), this.b, this.c, this.d, this.f, this.g, this.h, (byte) 0);
                    arrayList = arrayList2;
                    arrayList.add(vqVar);
                    vvVarArr[i5] = vqVar;
                }
                i5++;
                arrayList2 = arrayList;
                wdVar2 = wdVar2;
                i3 = i3;
                i = 1;
                aVarArr2 = aVarArr;
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.size() > 1) {
                long[][] jArr = new long[arrayList3.size()][];
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    vq vqVar2 = (vq) arrayList3.get(i6);
                    jArr[i6] = new long[vqVar2.d()];
                    for (int i7 = 0; i7 < vqVar2.d(); i7++) {
                        jArr[i6][i7] = vqVar2.a((vqVar2.d() - i7) - 1).e;
                    }
                }
                long[][][] jArrB = vq.b(jArr);
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    ((vq) arrayList3.get(i8)).a(jArrB[i8]);
                }
            }
            return vvVarArr;
        }
    }

    private vq(tu tuVar, int[] iArr, a aVar, long j, long j2, long j3, float f, long j4, xw xwVar) {
        super(tuVar, iArr);
        this.d = aVar;
        this.e = j * 1000;
        this.f = j2 * 1000;
        this.g = j3 * 1000;
        this.h = f;
        this.i = j4;
        this.j = xwVar;
        this.k = 1.0f;
        this.m = 0;
        this.n = C.TIME_UNSET;
    }

    public final void a(long[][] jArr) {
        ((b) this.d).a(jArr);
    }

    @Override // com.yandex.mobile.ads.impl.vr, com.yandex.mobile.ads.impl.vv
    public final void a() {
        this.n = C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.vr, com.yandex.mobile.ads.impl.vv
    public final void a(float f) {
        this.k = f;
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final int b() {
        return this.l;
    }

    private static final class b implements a {
        private final wd a;
        private final float b;
        private final long c;
        private long[][] d;

        b(wd wdVar, float f, long j) {
            this.a = wdVar;
            this.b = f;
            this.c = j;
        }

        final void a(long[][] jArr) {
            xu.a(jArr.length >= 2);
            this.d = jArr;
        }
    }

    private static void a(long[][][] jArr, int i, long[][] jArr2, int[] iArr) {
        long j = 0;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            jArr[i2][i][1] = jArr2[i2][iArr[i2]];
            j += jArr[i2][i][1];
        }
        for (long[][] jArr3 : jArr) {
            jArr3[i][0] = j;
        }
    }

    static /* synthetic */ long[][][] b(long[][] jArr) {
        int i;
        int length = jArr.length;
        double[][] dArr = new double[length][];
        for (int i2 = 0; i2 < jArr.length; i2++) {
            dArr[i2] = new double[jArr[i2].length];
            for (int i3 = 0; i3 < jArr[i2].length; i3++) {
                dArr[i2][i3] = jArr[i2][i3] == -1 ? 0.0d : Math.log(jArr[i2][i3]);
            }
        }
        double[][] dArr2 = new double[length][];
        for (int i4 = 0; i4 < length; i4++) {
            dArr2[i4] = new double[dArr[i4].length - 1];
            if (dArr2[i4].length != 0) {
                double d = dArr[i4][dArr[i4].length - 1] - dArr[i4][0];
                int i5 = 0;
                while (i5 < dArr[i4].length - 1) {
                    int i6 = i5 + 1;
                    dArr2[i4][i5] = d == 0.0d ? 1.0d : (((dArr[i4][i5] + dArr[i4][i6]) * 0.5d) - dArr[i4][0]) / d;
                    i5 = i6;
                }
            }
        }
        int length2 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            length2 += dArr2[i7].length;
        }
        int i8 = length2 + 3;
        long[][][] jArr2 = (long[][][]) Array.newInstance((Class<?>) long.class, length, i8, 2);
        int[] iArr = new int[length];
        a(jArr2, 1, jArr, iArr);
        int i9 = 2;
        while (true) {
            i = i8 - 1;
            if (i9 >= i) {
                break;
            }
            double d2 = Double.MAX_VALUE;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (iArr[i11] + 1 != dArr[i11].length) {
                    double d3 = dArr2[i11][iArr[i11]];
                    if (d3 < d2) {
                        i10 = i11;
                        d2 = d3;
                    }
                }
            }
            iArr[i10] = iArr[i10] + 1;
            a(jArr2, i9, jArr, iArr);
            i9++;
        }
        for (long[][] jArr3 : jArr2) {
            int i12 = i8 - 2;
            jArr3[i][0] = jArr3[i12][0] * 2;
            jArr3[i][1] = jArr3[i12][1] * 2;
        }
        return jArr2;
    }
}
