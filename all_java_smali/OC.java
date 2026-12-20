package com.facebook.ads.redexgen.X;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class OC extends LinearLayout {
    public static final int A06 = (int) (LY.A00 * 4.0f);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final XT A04;
    public final OD[] A05;

    public OC(XT xt, int i, int i2, int i3, int i4) {
        super(xt);
        this.A00 = A06;
        this.A04 = xt;
        setOrientation(0);
        this.A03 = i;
        this.A01 = i3;
        this.A02 = i4;
        this.A05 = new OD[i2];
        for (int i5 = 0; i5 < i2; i5++) {
            this.A05[i5] = A00();
            addView(this.A05[i5]);
        }
        A01();
    }

    private OD A00() {
        OD od = new OD(this.A04, this.A01, this.A02);
        int i = this.A03;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 16;
        od.setLayoutParams(layoutParams);
        return od;
    }

    private void A01() {
        int i = 0;
        while (true) {
            OD[] odArr = this.A05;
            if (i < odArr.length) {
                ((LinearLayout.LayoutParams) odArr[i].getLayoutParams()).leftMargin = i == 0 ? 0 : this.A00;
                i++;
            } else {
                requestLayout();
                return;
            }
        }
    }

    private void A02(float f) {
        for (int i = 0; i < this.A05.length; i++) {
            float fMin = Math.min(1.0f, f - i);
            if (fMin < 0.0f) {
                fMin = 0.0f;
            }
            this.A05[i].setFillRatio(fMin);
        }
    }

    public void setItemSpacing(int i) {
        this.A00 = i;
        A01();
    }

    public void setRating(float f) {
        A02(f);
    }
}
