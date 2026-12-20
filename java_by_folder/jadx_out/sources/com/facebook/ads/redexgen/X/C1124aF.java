package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1124aF implements InterfaceC03766k {
    public final /* synthetic */ C1112a3 A00;

    public C1124aF(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        return this.A00.A06(new File(this.A00.A00.getApplicationInfo().publicSourceDir).length());
    }
}
