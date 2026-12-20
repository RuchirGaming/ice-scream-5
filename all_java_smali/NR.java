package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NR implements View.OnClickListener {
    public final /* synthetic */ NW A00;

    public NR(NW nw) {
        this.A00 = nw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A00.A04 == null) {
                return;
            }
            this.A00.A04.AA8();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
