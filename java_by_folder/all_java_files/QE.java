package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class QE implements Animator.AnimatorListener {
    public final /* synthetic */ C0646Ht A00;

    public QE(C0646Ht c0646Ht) {
        this.A00 = c0646Ht;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A00.A09(false);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A01 = Q5.A05;
        M5.A0H(this.A00.A05);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
