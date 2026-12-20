package com.facebook.ads.redexgen.X;

import android.R;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class T7 extends AbstractRunnableC0722Kv {
    public final /* synthetic */ AnimationAnimationListenerC0752Mb A00;

    public T7(AnimationAnimationListenerC0752Mb animationAnimationListenerC0752Mb) {
        this.A00 = animationAnimationListenerC0752Mb;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A00.A00.finish(3);
        this.A00.A00.A0H().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
