package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Q1 implements View.OnClickListener {
    public final /* synthetic */ C03706e A00;

    public Q1(C03706e c03706e) {
        this.A00 = c03706e;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            View v = this.A00.getVideoView();
            if (v != null) {
                if (this.A00.A02 != null) {
                    this.A00.A02.A02(EnumC0677Ja.A0n, null);
                }
                this.A00.A01.A0D().A2s();
                int i = Q2.A00[this.A00.getVideoView().getState().ordinal()];
                if (i == 1 || i == 2 || i == 3 || i == 4) {
                    this.A00.getVideoView().A0b(EnumC0835Pj.A05, 12);
                } else if (i == 5) {
                    this.A00.getVideoView().A0e(true, 8);
                }
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
