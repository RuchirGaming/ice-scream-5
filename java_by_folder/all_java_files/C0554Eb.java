package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0554Eb extends AbstractC0717Kq {
    public final /* synthetic */ C5E A00;

    public C0554Eb(C5E c5e) {
        this.A00 = c5e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C9P
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C0718Kr c0718Kr) {
        if (this.A00.A08 != null) {
            C0939Tj.A0J(this.A00.A08.getInternalNativeAd()).A1a(true, true);
        }
        this.A00.A00.onPlayed();
    }
}
