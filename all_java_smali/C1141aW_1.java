package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1141aW implements InterfaceC03766k {
    public final /* synthetic */ C1133aO A00;

    public C1141aW(C1133aO c1133aO) {
        this.A00 = c1133aO;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null) {
            C1133aO c1133aO = this.A00;
            return c1133aO.A08(c1133aO.A00.getGlEsVersion());
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
