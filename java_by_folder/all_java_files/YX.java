package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YX implements InterfaceC03766k {
    public final /* synthetic */ YQ A00;

    public YX(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A01 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                YQ yq = this.A00;
                return yq.A06(yq.A01.getLongVersionCode());
            }
            YQ yq2 = this.A00;
            return yq2.A04(yq2.A01.versionCode);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
