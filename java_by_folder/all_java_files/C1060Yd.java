package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1060Yd implements InterfaceC03766k {
    public final /* synthetic */ YQ A00;

    public C1060Yd(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A02 != null) {
            YQ yq = this.A00;
            return yq.A08(yq.A02.getInstallerPackageName(this.A00.A00.getPackageName()));
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
