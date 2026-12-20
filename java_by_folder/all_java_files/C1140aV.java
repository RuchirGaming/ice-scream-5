package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1140aV implements InterfaceC03766k {
    public final /* synthetic */ C1133aO A00;

    public C1140aV(C1133aO c1133aO) {
        this.A00 = c1133aO;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null) {
            C1133aO c1133aO = this.A00;
            return c1133aO.A04(c1133aO.A00.reqInputFeatures);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
