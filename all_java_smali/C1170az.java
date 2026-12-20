package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1170az extends AbstractRunnableC0722Kv {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ C5N A01;
    public final /* synthetic */ C0939Tj A02;

    public C1170az(C5N c5n, C0939Tj c0939Tj, Drawable drawable) {
        this.A01 = c5n;
        this.A02 = c0939Tj;
        this.A00 = drawable;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A02.A1I(this.A00);
    }
}
