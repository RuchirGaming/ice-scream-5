package com.yandex.mobile.ads.impl;

import android.util.Pair;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ph implements pj {
    private final long[] a;
    private final long[] b;
    private final long c;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c() {
        return -1L;
    }

    public static ph a(long j, su suVar) {
        int length = suVar.d.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (suVar.b + suVar.d[i3]);
            j2 += (long) (suVar.c + suVar.e[i3]);
            jArr[i2] = j;
            jArr2[i2] = j2;
        }
        return new ph(jArr, jArr2);
    }

    private ph(long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = kv.b(jArr2[jArr2.length - 1]);
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        Pair<Long, Long> pairA = a(kv.a(yw.a(j, 0L, this.c)), this.b, this.a);
        return new on.a(new oo(kv.b(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue()));
    }

    @Override // com.yandex.mobile.ads.impl.pj
    public final long c(long j) {
        return kv.b(((Long) a(j, this.a, this.b).second).longValue());
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.c;
    }

    private static Pair<Long, Long> a(long j, long[] jArr, long[] jArr2) {
        double d;
        int iA = yw.a(jArr, j, true);
        long j2 = jArr[iA];
        long j3 = jArr2[iA];
        int i = iA + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        long j5 = jArr2[i];
        if (j4 == j2) {
            d = 0.0d;
        } else {
            double d2 = j;
            double d3 = j2;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = j4 - j2;
            Double.isNaN(d4);
            d = (d2 - d3) / d4;
        }
        double d5 = j5 - j3;
        Double.isNaN(d5);
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d * d5)) + j3));
    }
}
