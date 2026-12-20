package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1260ca implements InterfaceC02471j {
    public final /* synthetic */ C02391b A00;

    public C1260ca(C02391b c02391b) {
        this.A00 = c02391b;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02471j
    public final void ABX(AdError adError) {
        this.A00.A04.A9i(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02471j
    public final void ABY() {
        this.A00.A04.A9j();
    }
}
