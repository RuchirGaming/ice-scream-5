package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NF implements View.OnClickListener {
    public final /* synthetic */ C2D A00;
    public final /* synthetic */ N5 A01;
    public final /* synthetic */ C0919Sp A02;

    public NF(C0919Sp c0919Sp, N5 n5, C2D c2d) {
        this.A02 = c0919Sp;
        this.A01 = n5;
        this.A00 = c2d;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A0A.ABQ(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
