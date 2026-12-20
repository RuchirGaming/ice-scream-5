package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1076Yt implements InterfaceC03766k {
    public final /* synthetic */ C1075Ys A00;

    public C1076Yt(C1075Ys c1075Ys) {
        this.A00 = c1075Ys;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.A00.A00 == null) {
                return this.A00.A07(EnumC03876v.A07);
            }
            C1075Ys c1075Ys = this.A00;
            return c1075Ys.A0F(c1075Ys.A00.isKeyguardSecure());
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
