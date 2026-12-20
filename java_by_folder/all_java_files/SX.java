package com.facebook.ads.redexgen.X;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SX extends AbstractRunnableC0722Kv {
    public final /* synthetic */ O4 A00;

    public SX(O4 o4) {
        this.A00 = o4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    @RequiresApi(api = 16)
    public final void A06() {
        this.A00.setPressed(false);
        O4 o4 = this.A00;
        o4.postOnAnimationDelayed(o4.A08, this.A00.A07);
    }
}
