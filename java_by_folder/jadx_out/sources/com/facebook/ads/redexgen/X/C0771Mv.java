package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0771Mv extends View {
    public InterfaceC0770Mu A00;

    public C0771Mv(XT xt, InterfaceC0770Mu interfaceC0770Mu) {
        super(xt);
        this.A00 = interfaceC0770Mu;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        InterfaceC0770Mu interfaceC0770Mu = this.A00;
    }
}
