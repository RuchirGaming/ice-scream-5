package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class OQ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ SK A00;

    public OQ(SK sk) {
        this.A00 = sk;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        this.A00.A06.getLayoutParams().height = num.intValue();
        this.A00.A06.requestLayout();
    }
}
