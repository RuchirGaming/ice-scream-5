package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YP implements InterfaceC03766k {
    public final /* synthetic */ YM A00;

    public YP(YM ym) {
        this.A00 = ym;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null && Build.VERSION.SDK_INT >= 7) {
            YM ym = this.A00;
            return ym.A0F(ym.A04());
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
