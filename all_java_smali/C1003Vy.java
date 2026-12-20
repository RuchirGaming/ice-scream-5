package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1003Vy implements CY {
    public final /* synthetic */ C1002Vx A00;

    public C1003Vy(C1002Vx c1002Vx) {
        this.A00 = c1002Vx;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final long A6O() {
        return this.A00.A0B.A03(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final CX A7I(long granule) {
        if (granule != 0) {
            long jA04 = this.A00.A0B.A04(granule);
            C1002Vx c1002Vx = this.A00;
            return new CX(new CZ(granule, c1002Vx.A00(c1002Vx.A09, jA04, 30000L)));
        }
        return new CX(new CZ(0L, this.A00.A09));
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final boolean A8Y() {
        return true;
    }
}
