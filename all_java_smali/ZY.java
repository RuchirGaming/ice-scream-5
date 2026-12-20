package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ZY implements InterfaceC03766k {
    public final /* synthetic */ ZC A00;

    public ZY(ZC zc) {
        this.A00 = zc;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        return this.A00.A08(Build.getRadioVersion());
    }
}
