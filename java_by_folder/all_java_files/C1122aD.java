package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1122aD implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1122aD(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A01 != null) {
            C1112a3 c1112a3 = this.A00;
            return c1112a3.A04(c1112a3.A01.flags);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
