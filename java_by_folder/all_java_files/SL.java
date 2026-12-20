package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SL extends AbstractRunnableC0722Kv {
    public final /* synthetic */ SK A00;
    public final /* synthetic */ boolean A01;

    public SL(SK sk, boolean z) {
        this.A00 = sk;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        MT mtA08 = this.A00.A0E.A08();
        if (mtA08 == null) {
            return;
        }
        mtA08.setPageDetailsVisible((this.A01 || mtA08.A05()) ? false : true);
        mtA08.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
