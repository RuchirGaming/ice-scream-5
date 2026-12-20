package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class PD extends LinearLayout {
    public static final int A04 = (int) (LY.A00 * 32.0f);
    public static final int A05 = (int) (LY.A00 * 8.0f);
    public TextView A00;
    public TextView A01;
    public OA A02;
    public final XT A03;

    public PD(XT xt) {
        super(xt);
        this.A03 = xt;
        A00(xt);
    }

    private final void A00(XT xt) {
        setGravity(16);
        this.A02 = new OA(xt);
        this.A02.setFullCircleCorners(true);
        int i = A04;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.setMargins(0, 0, A05, 0);
        addView(this.A02, layoutParams);
        LinearLayout linearLayout = new LinearLayout(xt);
        linearLayout.setOrientation(1);
        this.A00 = new TextView(xt);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        M5.A0X(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(xt);
        M5.A0X(this.A01, false, 14);
        linearLayout.addView(this.A00);
        linearLayout.addView(this.A01);
        addView(linearLayout, layoutParams2);
    }

    public final void A01(int i, int i2) {
        this.A00.setTextColor(i);
        this.A01.setTextColor(i2);
    }

    public void setPageDetails(C1S c1s) {
        AsyncTaskC0905Sb asyncTaskC0905Sb = new AsyncTaskC0905Sb(this.A02, this.A03);
        int i = A04;
        asyncTaskC0905Sb.A05(i, i);
        asyncTaskC0905Sb.A07(c1s.A01());
        this.A00.setText(c1s.A02());
        this.A01.setText(c1s.A03());
    }
}
