package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class QD implements Animator.AnimatorListener {
    public final /* synthetic */ C0646Ht A00;

    public QD(C0646Ht c0646Ht) {
        this.A00 = c0646Ht;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A00.A08(false);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00 = null;
        this.A00.A01 = Q5.A03;
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
