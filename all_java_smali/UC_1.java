package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UC extends AbstractC1328dh implements View.OnAttachStateChangeListener {
    public final View A00;

    public UC(View view) {
        this.A00 = view;
        this.A00.addOnAttachStateChangeListener(this);
        if (A04()) {
            A00();
        }
    }

    public final void A03() {
        A00();
    }

    public final boolean A04() {
        return AnonymousClass31.A0H(this.A00);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        A00();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        A01();
    }
}
