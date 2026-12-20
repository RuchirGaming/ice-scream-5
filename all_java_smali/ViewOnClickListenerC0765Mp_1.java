package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnClickListenerC0765Mp implements View.OnClickListener {
    public final /* synthetic */ C0924Su A00;

    public ViewOnClickListenerC0765Mp(C0924Su c0924Su) {
        this.A00 = c0924Su;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A05.AAb();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
