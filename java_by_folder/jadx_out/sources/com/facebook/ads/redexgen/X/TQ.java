package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TQ extends AbstractRunnableC0722Kv {
    public final /* synthetic */ LS A00;

    public TQ(LS ls) {
        this.A00 = ls;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (this.A00.A05()) {
            this.A00.A01();
            this.A00.A03.postDelayed(this, 250L);
        }
    }
}
