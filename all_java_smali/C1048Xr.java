package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1048Xr implements InterfaceC03766k {
    public final /* synthetic */ C1044Xn A00;

    public C1048Xr(C1044Xn c1044Xn) {
        this.A00 = c1044Xn;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        return this.A00.A06(AnonymousClass78.A02(TrafficStats.getMobileRxBytes()));
    }
}
