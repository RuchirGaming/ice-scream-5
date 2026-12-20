package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1187bG extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C1186bF A00;

    public C1187bG(C1186bF c1186bF) {
        this.A00 = c1186bF;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
