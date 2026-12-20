package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1117a8 implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1117a8(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT >= 9) {
            if (this.A00.A01 != null) {
                C1112a3 c1112a3 = this.A00;
                return c1112a3.A08(c1112a3.A01.nativeLibraryDir);
            }
            return this.A00.A07(EnumC03876v.A07);
        }
        return this.A00.A07(EnumC03876v.A05);
    }
}
