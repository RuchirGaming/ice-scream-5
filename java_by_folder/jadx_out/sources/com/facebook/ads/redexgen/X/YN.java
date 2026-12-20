package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YN implements InterfaceC03766k {
    public final /* synthetic */ YM A00;

    public YN(YM ym) {
        this.A00 = ym;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.A00.A00 != null) {
                YM ym = this.A00;
                return ym.A0F(ym.A00.isPowerSaveMode());
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
