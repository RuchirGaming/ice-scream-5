package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FC extends AbstractC1256cW {
    public final /* synthetic */ FB A00;
    public final /* synthetic */ AbstractC1274co A01;
    public final /* synthetic */ C1265cf A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FC(FB fb, boolean z, boolean z2, C1265cf c1265cf, AbstractC1274co abstractC1274co) {
        super(z);
        this.A00 = fb;
        this.A03 = z2;
        this.A02 = c1265cf;
        this.A01 = abstractC1274co;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1256cW
    public final void A00() {
        this.A00.A01.AC0(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1256cW
    public final void A01(boolean z) {
        if (!JD.A1A(this.A00.A04) || !this.A03) {
            this.A00.A0D.set(true);
            this.A00.A01.ABx(this.A01);
        } else {
            FB fb = this.A00;
            fb.A07 = C0814Oo.A01(fb.A04, this.A02, 0, new C1281cv(this));
        }
    }
}
