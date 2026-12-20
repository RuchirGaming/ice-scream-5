package com.facebook.ads.redexgen.X;

import android.os.SystemClock;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YE implements InterfaceC03766k {
    public final /* synthetic */ YD A00;

    public YE(YD yd) {
        this.A00 = yd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        return this.A00.A03(SystemClock.uptimeMillis() / 1000.0f);
    }
}
