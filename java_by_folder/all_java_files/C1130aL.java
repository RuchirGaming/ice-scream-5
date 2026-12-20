package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1130aL implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1130aL(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.A00.A01 != null) {
                C1112a3 c1112a3 = this.A00;
                return c1112a3.A04(c1112a3.A01.category);
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
