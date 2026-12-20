package com.facebook.ads.redexgen.X;

import android.view.Surface;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class J6 implements Runnable {
    public final /* synthetic */ Surface A00;
    public final /* synthetic */ J8 A01;

    public J6(J8 j8, Surface surface) {
        this.A01 = j8;
        this.A00 = surface;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ABs(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
