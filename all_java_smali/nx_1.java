package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class nx implements on {
    private final long a;
    private final long b;
    private final int c;
    private final long d;
    private final int e;
    private final long f;

    public nx(long j, long j2, int i, int i2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j == -1) {
            this.d = -1L;
            this.f = C.TIME_UNSET;
        } else {
            this.d = j - j2;
            this.f = a(j, j2, i);
        }
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return this.d != -1;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        long j2 = this.d;
        if (j2 == -1) {
            return new on.a(new oo(0L, this.b));
        }
        long j3 = (((long) this.e) * j) / 8000000;
        int i = this.c;
        long jA = this.b + yw.a((j3 / ((long) i)) * ((long) i), 0L, j2 - ((long) i));
        long jB = b(jA);
        oo ooVar = new oo(jB, jA);
        if (jB < j) {
            int i2 = this.c;
            if (((long) i2) + jA < this.a) {
                long j4 = jA + ((long) i2);
                return new on.a(ooVar, new oo(b(j4), j4));
            }
        }
        return new on.a(ooVar);
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.f;
    }

    public final long b(long j) {
        return a(j, this.b, this.e);
    }

    private static long a(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / ((long) i);
    }
}
