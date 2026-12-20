package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1263cd implements C5U {
    public final /* synthetic */ C02391b A00;
    public final /* synthetic */ XT A01;
    public final /* synthetic */ boolean A02;

    public C1263cd(C02391b c02391b, XT xt, boolean z) {
        this.A00 = c02391b;
        this.A01 = xt;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9p() {
        if (!JD.A18(this.A01) || !this.A02) {
            this.A00.A04.A9j();
        } else {
            C02391b c02391b = this.A00;
            c02391b.A02 = C0814Oo.A01(this.A01, c02391b.A03, 1, new C1264ce(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9q() {
        this.A00.A04.A9i(AdError.CACHE_ERROR);
    }
}
