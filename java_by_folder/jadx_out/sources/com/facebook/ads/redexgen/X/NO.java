package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NO implements View.OnClickListener {
    public final /* synthetic */ C0918So A00;

    public NO(C0918So c0918So) {
        this.A00 = c0918So;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A0A.A7k();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
