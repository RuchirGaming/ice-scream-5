package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NA implements View.OnClickListener {
    public final /* synthetic */ C0919Sp A00;

    public NA(C0919Sp c0919Sp) {
        this.A00 = c0919Sp;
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
