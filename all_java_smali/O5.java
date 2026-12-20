package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class O5 implements View.OnClickListener {
    public final /* synthetic */ O8 A00;

    public O5(O8 o8) {
        this.A00 = o8;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A04.ABA();
            View v = this.A00.A00;
            if (v != null) {
                View v2 = this.A00.A00;
                M5.A0L(v2);
            }
            for (View v3 : this.A00.A06) {
                M5.A0N(v3, 0);
            }
            M5.A0J(this.A00);
            if (this.A00.A05 == null) {
                return;
            }
            M5.A0N(this.A00.A05, 0);
            this.A00.A05.A0b(EnumC0835Pj.A03, 14);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
