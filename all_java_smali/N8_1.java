package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class N8 implements View.OnClickListener {
    public final /* synthetic */ C0920Sq A00;

    public N8(C0920Sq c0920Sq) {
        this.A00 = c0920Sq;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A0A.ABH(C2B.A05);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
