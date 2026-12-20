package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1174b3 extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C1173b2 A00;

    public C1174b3(C1173b2 c1173b2) {
        this.A00 = c1173b2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        if (this.A00.A01.A00.A02() != null) {
            this.A00.A01.A00.A02().onAdsLoaded();
        }
    }
}
