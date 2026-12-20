package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1059Yc implements InterfaceC03766k {
    public final /* synthetic */ YQ A00;

    public C1059Yc(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A02 != null) {
            YQ yq = this.A00;
            return yq.A0F(yq.A02.isSafeMode());
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
