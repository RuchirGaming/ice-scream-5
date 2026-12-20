package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1282cw implements C5U {
    public final /* synthetic */ FB A00;
    public final /* synthetic */ boolean A01;

    public C1282cw(FB fb, boolean z) {
        this.A00 = fb;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9p() {
        if (!JD.A1A(this.A00.A04) || !this.A01) {
            this.A00.A0D.set(true);
            this.A00.A01.ABx(this.A00);
        } else {
            FB fb = this.A00;
            fb.A07 = C0814Oo.A01(fb.A04, (C1265cf) this.A00.A03, 0, new C1283cx(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.C5U
    public final void A9q() {
        this.A00.A01.AC0(this.A00, AdError.CACHE_ERROR);
    }
}
