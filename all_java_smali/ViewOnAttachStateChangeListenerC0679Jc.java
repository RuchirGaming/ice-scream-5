package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0679Jc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0677Ja A00;
    public final /* synthetic */ C0678Jb A01;

    public ViewOnAttachStateChangeListenerC0679Jc(C0678Jb c0678Jb, EnumC0677Ja enumC0677Ja) {
        this.A01 = c0678Jb;
        this.A00 = enumC0677Ja;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A02(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
