package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1175b4 extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C1172b1 A00;
    public final /* synthetic */ K3 A01;

    public C1175b4(C1172b1 c1172b1, K3 k3) {
        this.A00 = c1172b1;
        this.A01 = k3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        if (this.A00.A00.A02() != null) {
            this.A00.A00.A02().onAdError(LK.A00(this.A01));
        }
    }
}
