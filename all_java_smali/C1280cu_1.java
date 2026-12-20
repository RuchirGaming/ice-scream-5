package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1280cu implements C5U {
    public final /* synthetic */ FB A00;

    public C1280cu(FB fb) {
        this.A00 = fb;
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9p() {
        this.A00.A0D.set(true);
        this.A00.A01.ABx(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9q() {
        this.A00.A01.AC0(this.A00, AdError.CACHE_ERROR);
    }
}
