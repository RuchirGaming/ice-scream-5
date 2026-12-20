package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnClickListenerC0850Py implements View.OnClickListener {
    public final /* synthetic */ C0662Ij A00;

    public ViewOnClickListenerC0850Py(C0662Ij c0662Ij) {
        this.A00 = c0662Ij;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A03.A02(EnumC0677Ja.A0b, null);
            this.A00.A02.A0D().A2y();
            if (this.A00.A00 != null) {
                if (this.A00.A07()) {
                    this.A00.A00.setVolume(1.0f);
                } else {
                    this.A00.A00.setVolume(0.0f);
                }
                this.A00.A09();
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
