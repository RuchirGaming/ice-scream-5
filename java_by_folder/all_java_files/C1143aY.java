package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1143aY implements InterfaceC03766k {
    public final /* synthetic */ C1133aO A00;

    public C1143aY(C1133aO c1133aO) {
        this.A00 = c1133aO;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.A00.A02 != null) {
                C1133aO c1133aO = this.A00;
                return c1133aO.A04(c1133aO.A02.getLockTaskModeState());
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
