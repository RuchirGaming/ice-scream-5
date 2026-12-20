package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Y2 implements InterfaceC03766k {
    public final /* synthetic */ C1053Xw A00;

    public Y2(C1053Xw c1053Xw) {
        this.A00 = c1053Xw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.A00.A00 != null) {
                C1053Xw c1053Xw = this.A00;
                return c1053Xw.A04(c1053Xw.A00.getPhoneCount());
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
