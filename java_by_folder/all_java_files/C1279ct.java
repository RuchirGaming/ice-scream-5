package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1279ct implements InterfaceC02471j {
    public final /* synthetic */ FB A00;

    public C1279ct(FB fb) {
        this.A00 = fb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02471j
    public final void ABX(AdError adError) {
        this.A00.A01.AC0(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02471j
    public final void ABY() {
        this.A00.A0D.set(true);
        this.A00.A01.ABx(this.A00);
    }
}
