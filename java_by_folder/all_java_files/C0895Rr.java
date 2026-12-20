package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0895Rr extends M4 {
    public final /* synthetic */ C0894Rq A00;

    public C0895Rr(C0894Rq c0894Rq) {
        this.A00 = c0894Rq;
    }

    @Override // com.facebook.ads.redexgen.X.M4, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        M5.A0H(this.A00.A01);
        this.A00.A00.AAv();
    }
}
