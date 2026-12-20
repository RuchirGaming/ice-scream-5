package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1055Xy implements InterfaceC03766k {
    public final /* synthetic */ C1053Xw A00;

    public C1055Xy(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null) {
            C1053Xw c1053Xw = this.A00;
            return c1053Xw.A08(c1053Xw.A00.getSimOperatorName());
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
