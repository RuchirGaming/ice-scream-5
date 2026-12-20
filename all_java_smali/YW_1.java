package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YW implements InterfaceC03766k {
    public final /* synthetic */ YQ A00;

    public YW(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A01 != null) {
            YQ yq = this.A00;
            return yq.A08(yq.A01.versionName);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
