package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class PO implements View.OnTouchListener {
    public final /* synthetic */ PP A00;

    public PO(PP pp) {
        this.A00 = pp;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.A00.A01 = System.currentTimeMillis();
            PP.A00(this.A00);
            this.A00.A06.A90(this.A00.A03.A0Q(), new C0796Nu().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
            return false;
        }
        return false;
    }
}
