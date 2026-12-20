package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnClickListenerC0756Mf implements View.OnClickListener {
    public final /* synthetic */ C0926Sw A00;

    public ViewOnClickListenerC0756Mf(C0926Sw c0926Sw) {
        this.A00 = c0926Sw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A0X(false);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
