package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnClickListenerC0773Mx implements View.OnClickListener {
    public final /* synthetic */ N0 A00;

    public ViewOnClickListenerC0773Mx(N0 n0) {
        this.A00 = n0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A00.A04) {
                this.A00.A03.A40();
            } else {
                this.A00.A03.A41();
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
