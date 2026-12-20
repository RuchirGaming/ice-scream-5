package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class PF implements View.OnClickListener {
    public final /* synthetic */ PG A00;

    public PF(PG pg) {
        this.A00 = pg;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A04.performClick();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
