package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0930Ta extends AbstractRunnableC0722Kv {
    public final /* synthetic */ long A00;
    public final /* synthetic */ KU A01;
    public final /* synthetic */ KX A02;
    public final /* synthetic */ String A03;

    public C0930Ta(KX kx, String str, long j, KU ku) {
        this.A02 = kx;
        this.A03 = str;
        this.A00 = j;
        this.A01 = ku;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A02.A0L(this.A03, this.A00, this.A01);
    }
}
