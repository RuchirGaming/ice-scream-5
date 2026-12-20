package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class BN extends AbstractC0967Ul {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public final float A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final HM A0A;
    public final I9 A0B;

    public BN(TrackGroup trackGroup, int[] iArr, HM hm, long j, long j2, long j3, float f, float f2, long j4, I9 i9) {
        super(trackGroup, iArr);
        this.A0A = hm;
        this.A07 = j * 1000;
        this.A06 = j2 * 1000;
        this.A08 = 1000 * j3;
        this.A04 = f;
        this.A05 = f2;
        this.A09 = j4;
        this.A0B = i9;
        this.A00 = 1.0f;
        this.A01 = 1;
        this.A03 = C.TIME_UNSET;
        this.A02 = A00(Long.MIN_VALUE);
    }

    private int A00(long j) {
        long jA5k = (long) (this.A0A.A5k() * this.A04);
        int i = 0;
        for (int i2 = 0; i2 < i; i2++) {
            if (j == Long.MIN_VALUE || !A00(i2, j)) {
                int i3 = A6d(i2).A04;
                if (Math.round(i3 * this.A00) <= jA5k) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0967Ul, com.facebook.ads.redexgen.X.HD
    public final void A56() {
        this.A03 = C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.X.HD
    public final int A7K() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0967Ul, com.facebook.ads.redexgen.X.HD
    public final void ABa(float f) {
        this.A00 = f;
    }
}
