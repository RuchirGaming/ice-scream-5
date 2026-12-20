package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class AnimationAnimationListenerC0752Mb implements Animation.AnimationListener {
    public final /* synthetic */ AnonymousClass52 A00;
    public final /* synthetic */ T4 A01;
    public final /* synthetic */ T4 A02;

    public AnimationAnimationListenerC0752Mb(T4 t4, T4 t5, AnonymousClass52 anonymousClass52) {
        this.A01 = t4;
        this.A02 = t5;
        this.A00 = anonymousClass52;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A04 = false;
        M5.A0H(this.A02);
        new Handler().postDelayed(new T7(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
