package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1131aM implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1131aM(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A01 != null) {
            C1112a3 c1112a3 = this.A00;
            return c1112a3.A04(c1112a3.A01.theme);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
