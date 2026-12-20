package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ZN implements InterfaceC03766k {
    public final /* synthetic */ ZC A00;

    public ZN(ZC zc) {
        this.A00 = zc;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT < 23) {
            return this.A00.A07(EnumC03876v.A05);
        }
        return this.A00.A08(Build.VERSION.SECURITY_PATCH);
    }
}
