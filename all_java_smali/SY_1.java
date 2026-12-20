package com.facebook.ads.redexgen.X;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SY extends AbstractRunnableC0722Kv {
    public final /* synthetic */ O4 A00;

    public SY(O4 o4) {
        this.A00 = o4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    @RequiresApi(api = 16)
    public final void A06() {
        if (this.A00.isPressed()) {
            O4 o4 = this.A00;
            o4.postDelayed(this, o4.A07);
        } else {
            this.A00.setPressed(true);
            O4 o5 = this.A00;
            o5.postOnAnimationDelayed(o5.A09, 250L);
        }
    }
}
