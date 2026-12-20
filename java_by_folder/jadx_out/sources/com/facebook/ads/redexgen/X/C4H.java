package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4H, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C4H {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    private final C4H A00(AbstractC03194e abstractC03194e, int i) {
        View view = abstractC03194e.A0H;
        this.A01 = view.getLeft();
        this.A03 = view.getTop();
        this.A02 = view.getRight();
        this.A00 = view.getBottom();
        return this;
    }

    public final C4H A01(AbstractC03194e abstractC03194e) {
        return A00(abstractC03194e, 0);
    }
}
