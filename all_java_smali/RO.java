package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class RO extends OB {
    public final ImageView A00;
    public final XT A01;

    public RO(XT xt) {
        super(xt);
        this.A01 = xt;
        this.A00 = new ImageView(xt);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        AsyncTaskC0905Sb asyncTaskC0905Sb = new AsyncTaskC0905Sb(this.A00, this.A01);
        asyncTaskC0905Sb.A04();
        asyncTaskC0905Sb.A07(str);
    }
}
