package com.fyber.inneractive.sdk.player.c.d.c;

import com.fyber.inneractive.sdk.player.c.k.t;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class d implements b.a {
    private final long a;
    private final long b;
    private final long c;
    private final long[] d;
    private final long e;
    private final int f;

    d(long j, long j2, long j3) {
        this(j, j2, j3, null, 0L, 0);
    }

    d(long j, long j2, long j3, long[] jArr, long j4, int i) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = jArr;
        this.e = j4;
        this.f = i;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final boolean d_() {
        return this.d != null;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final long a(long j) {
        if (!d_()) {
            return this.a;
        }
        float f = (j * 100.0f) / this.b;
        float f2 = 256.0f;
        if (f <= 0.0f) {
            f2 = 0.0f;
        } else if (f < 100.0f) {
            int i = (int) f;
            float f3 = i != 0 ? this.d[i - 1] : 0.0f;
            f2 = (((i < 99 ? this.d[i] : 256.0f) - f3) * (f - i)) + f3;
        }
        double d = f2;
        Double.isNaN(d);
        double d2 = this.e;
        Double.isNaN(d2);
        long jRound = Math.round(d * 0.00390625d * d2);
        long j2 = this.a;
        long j3 = jRound + j2;
        long j4 = this.c;
        return Math.min(j3, j4 != -1 ? j4 - 1 : ((j2 - ((long) this.f)) + this.e) - 1);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.c.b.a
    public final long b(long j) {
        long j2 = 0;
        if (d_()) {
            long j3 = this.a;
            if (j >= j3) {
                double d = j - j3;
                Double.isNaN(d);
                double d2 = this.e;
                Double.isNaN(d2);
                double d3 = (d * 256.0d) / d2;
                int iA = t.a(this.d, (long) d3, false) + 1;
                long jA = a(iA);
                long j4 = iA == 0 ? 0L : this.d[iA - 1];
                long j5 = iA == 99 ? 256L : this.d[iA];
                long jA2 = a(iA + 1);
                if (j5 != j4) {
                    double d4 = jA2 - jA;
                    double d5 = j4;
                    Double.isNaN(d5);
                    Double.isNaN(d4);
                    double d6 = d4 * (d3 - d5);
                    double d7 = j5 - j4;
                    Double.isNaN(d7);
                    j2 = (long) (d6 / d7);
                }
                return jA + j2;
            }
        }
        return 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final long b() {
        return this.b;
    }

    private long a(int i) {
        return (this.b * ((long) i)) / 100;
    }
}
