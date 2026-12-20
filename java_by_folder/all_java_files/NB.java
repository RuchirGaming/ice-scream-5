package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NB implements View.OnClickListener {
    public final /* synthetic */ N5 A00;
    public final /* synthetic */ C0919Sp A01;

    public NB(C0919Sp c0919Sp, N5 n5) {
        this.A01 = c0919Sp;
        this.A00 = n5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0A.ABH(C2B.A03);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
