package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1251cR extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C1286d0 A00;
    public final /* synthetic */ C02531p A01;
    public final /* synthetic */ F7 A02;

    public C1251cR(F7 f7, C02531p c02531p, C1286d0 c1286d0) {
        this.A02 = f7;
        this.A01 = c02531p;
        this.A00 = c1286d0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A02.A0N(this.A01);
        this.A02.A0K(this.A00);
        this.A02.A00 = null;
        K3 k3A00 = K3.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0D().A4X(k3A00.A03().getErrorCode(), k3A00.A04());
        this.A02.A06.A0G(k3A00);
    }
}
