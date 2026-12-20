package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class D6 implements W9 {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public D6(long j, long j2, CV cv) {
        this.A04 = j2;
        this.A01 = cv.A02;
        this.A00 = cv.A00;
        if (j == -1) {
            this.A02 = -1L;
            this.A03 = C.TIME_UNSET;
        } else {
            this.A02 = j - j2;
            this.A03 = A7X(j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final long A6O() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final CX A7I(long positionOffset) {
        long j = this.A02;
        if (j == -1) {
            return new CX(new CZ(0L, this.A04));
        }
        long j2 = (((long) this.A00) * positionOffset) / 8000000;
        int i = this.A01;
        long jA0E = C0664Il.A0E((j2 / ((long) i)) * ((long) i), 0L, j - ((long) i));
        long j3 = this.A04 + jA0E;
        long jA7X = A7X(j3);
        CZ seekPoint = new CZ(jA7X, j3);
        if (jA7X < positionOffset) {
            long j4 = this.A02;
            int i2 = this.A01;
            if (jA0E != j4 - ((long) i2)) {
                long j5 = ((long) i2) + j3;
                return new CX(seekPoint, new CZ(A7X(j5), j5));
            }
        }
        return new CX(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.W9
    public final long A7X(long j) {
        return ((Math.max(0L, j - this.A04) * 1000000) * 8) / ((long) this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final boolean A8Y() {
        return this.A02 != -1;
    }
}
