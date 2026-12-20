package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1190bJ extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C1186bF A00;
    public final /* synthetic */ K3 A01;

    public C1190bJ(C1186bF c1186bF, K3 k3) {
        this.A00 = c1186bF;
        this.A01 = k3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), LK.A00(this.A01));
        }
    }
}
