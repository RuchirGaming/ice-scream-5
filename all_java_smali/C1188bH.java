package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1188bH extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C1186bF A00;

    public C1188bH(C1186bF c1186bF) {
        this.A00 = c1186bF;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onAdClicked(this.A00.A01.A07());
        }
    }
}
