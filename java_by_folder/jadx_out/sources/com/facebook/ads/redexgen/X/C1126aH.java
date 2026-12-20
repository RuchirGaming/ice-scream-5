package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1126aH implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1126aH(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws Throwable {
        if (this.A00.A02.A0a() != EnumC03806o.A0I) {
            String strA06 = this.A00.A03.A06(10010);
            if (strA06 != null) {
                return this.A00.A08(strA06);
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A04);
    }
}
