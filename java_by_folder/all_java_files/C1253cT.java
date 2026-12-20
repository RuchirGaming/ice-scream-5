package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1253cT extends AbstractRunnableC0722Kv {
    public final /* synthetic */ AbstractC1252cS A00;
    public final /* synthetic */ K3 A01;

    public C1253cT(AbstractC1252cS abstractC1252cS, K3 k3) {
        this.A00 = abstractC1252cS;
        this.A01 = k3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A00.A0B.A0D().A4X(this.A01.A03().getErrorCode(), this.A01.A04());
        this.A00.A06.A0G(this.A01);
    }
}
