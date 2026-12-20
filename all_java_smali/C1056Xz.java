package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1056Xz implements InterfaceC03766k {
    public final /* synthetic */ C1053Xw A00;

    public C1056Xz(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null) {
            C1053Xw c1053Xw = this.A00;
            return c1053Xw.A08(c1053Xw.A00.getSimOperator());
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
