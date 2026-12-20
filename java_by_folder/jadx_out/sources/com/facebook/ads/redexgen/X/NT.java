package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NT implements View.OnClickListener {
    public final /* synthetic */ NW A00;

    public NT(NW nw) {
        this.A00 = nw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A08.canGoForward()) {
                return;
            }
            this.A00.A08.goForward();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
