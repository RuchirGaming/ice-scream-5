package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnTouchListenerC0827Pb implements View.OnTouchListener {
    public final /* synthetic */ C0840Po A00;

    public ViewOnTouchListenerC0827Pb(C0840Po c0840Po) {
        this.A00 = c0840Po;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0A.A02(new KP(view, motionEvent));
        return false;
    }
}
