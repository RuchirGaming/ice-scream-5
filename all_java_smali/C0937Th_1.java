package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Th, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0937Th extends AbstractRunnableC0710Ki {
    public final /* synthetic */ C0481Av A00;
    public final /* synthetic */ K3 A01;

    public C0937Th(C0481Av c0481Av, K3 k3) {
        this.A00 = c0481Av;
        this.A01 = k3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        this.A00.A01.onError(this.A00.A00, LK.A00(this.A01));
    }
}
