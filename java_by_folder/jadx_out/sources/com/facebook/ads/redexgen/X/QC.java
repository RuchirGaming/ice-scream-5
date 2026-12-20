package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class QC implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C0652Hz A02;

    public QC(C0652Hz c0652Hz, int i, int i2) {
        this.A02 = c0652Hz;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A02.A07(this.A00, this.A01, false);
        if (this.A02.A00 != null) {
            this.A02.A00.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Q5 q5;
        C0652Hz c0652Hz = this.A02;
        if (this.A01 == c0652Hz.A04) {
            q5 = Q5.A03;
        } else {
            q5 = Q5.A05;
        }
        c0652Hz.A01 = q5;
        if (this.A02.A00 != null) {
            this.A02.A00.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
