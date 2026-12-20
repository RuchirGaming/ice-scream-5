package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class WN implements CY {
    public final long A00;
    public final CX A01;

    public WN(long j) {
        this(j, 0L);
    }

    public WN(long j, long j2) {
        this.A00 = j;
        this.A01 = new CX(j2 == 0 ? CZ.A04 : new CZ(0L, j2));
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final long A6O() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final CX A7I(long j) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final boolean A8Y() {
        return false;
    }
}
