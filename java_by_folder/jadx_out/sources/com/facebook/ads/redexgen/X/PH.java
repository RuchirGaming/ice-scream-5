package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class PH implements View.OnClickListener {
    public final /* synthetic */ PK A00;

    public PH(PK pk) {
        this.A00 = pk;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A02.ACD(this.A00.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
