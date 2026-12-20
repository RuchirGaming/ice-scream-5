package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class N0 extends RelativeLayout {
    public final int A00;
    public final int A01;
    public final XT A02;
    public final N3 A03;
    public final boolean A04;
    public static final int A08 = (int) (LY.A00 * 16.0f);
    public static final int A09 = (int) (LY.A00 * 8.0f);
    public static final int A0C = (int) (LY.A00 * 44.0f);
    public static final int A07 = (int) (LY.A00 * 10.0f);
    public static final int A06 = A08 - A07;
    public static final int A0D = (int) (LY.A00 * 75.0f);
    public static final int A0A = (int) (LY.A00 * 25.0f);
    public static final int A0E = (int) (LY.A00 * 45.0f);
    public static final int A0B = (int) (LY.A00 * 15.0f);
    public static final int A05 = (int) (LY.A00 * 16.0f);

    public N0(C0775Mz c0775Mz) {
        super(c0775Mz.A0C);
        this.A02 = c0775Mz.A0C;
        this.A03 = c0775Mz.A02;
        this.A01 = c0775Mz.A0B ? A0D : A0E;
        this.A00 = c0775Mz.A0B ? A0A : A0B;
        this.A04 = c0775Mz.A07;
        setFocusable(true);
        View viewA01 = A01(c0775Mz);
        View viewA00 = A00(c0775Mz);
        View footerView = getFooterView();
        M5.A0K(viewA01);
        M5.A0K(viewA00);
        M5.A0K(footerView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        layoutParams2.addRule(3, viewA01.getId());
        layoutParams2.addRule(2, footerView.getId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12);
        int i = A08;
        layoutParams3.setMargins(i, 0, i, i);
        addView(viewA01, layoutParams);
        addView(viewA00, layoutParams2);
        addView(footerView, layoutParams3);
        footerView.setVisibility(c0775Mz.A08 ? 0 : 8);
    }

    public /* synthetic */ N0(C0775Mz c0775Mz, ViewOnClickListenerC0773Mx viewOnClickListenerC0773Mx) {
        this(c0775Mz);
    }

    private View A00(C0775Mz c0775Mz) {
        ImageView imageView = new ImageView(getContext());
        int i = this.A00;
        imageView.setPadding(i, i, i, i);
        imageView.setImageBitmap(ME.A01(c0775Mz.A01));
        imageView.setColorFilter(-1);
        int i2 = this.A01;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(c0775Mz.A00);
        M5.A0S(imageView, gradientDrawable);
        layoutParams.gravity = 17;
        int i3 = A08;
        layoutParams.setMargins(i3, 0, i3, i3);
        TextView textView = new TextView(getContext());
        M5.A0X(textView, true, 20);
        textView.setTextColor(-14934495);
        textView.setText(c0775Mz.A06);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        int i4 = A08;
        layoutParams2.setMargins(i4, 0, i4, i4);
        TextView textView2 = new TextView(getContext());
        M5.A0X(textView2, false, 16);
        textView2.setTextColor(-10459280);
        textView2.setText(c0775Mz.A05);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int i5 = A08;
        layoutParams3.setMargins(i5, 0, i5, i5);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        linearLayout.addView(textView2, layoutParams3);
        if (c0775Mz.A09) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            if (!TextUtils.isEmpty(c0775Mz.A04)) {
                OA oa = new OA(this.A02);
                int i6 = A0E;
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i6, i6);
                layoutParams4.setMargins(0, 0, A09, 0);
                oa.setFullCircleCorners(true);
                AsyncTaskC0905Sb asyncTaskC0905Sb = new AsyncTaskC0905Sb(oa, this.A02);
                int i7 = A0E;
                asyncTaskC0905Sb.A05(i7, i7).A07(c0775Mz.A04);
                linearLayout2.addView(oa, layoutParams4);
            }
            N5 n5 = new N5(this.A02);
            n5.setData(c0775Mz.A03, MD.CHECKMARK);
            n5.setSelected(true);
            LinearLayout.LayoutParams selectedOptionParams = new LinearLayout.LayoutParams(-2, -2);
            linearLayout2.addView(n5, selectedOptionParams);
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private View A01(C0775Mz c0775Mz) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        if (c0775Mz.A0A) {
            ImageView imageView = new ImageView(getContext());
            int i = A07;
            imageView.setPadding(i, i, i, i);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(ME.A01(MD.CROSS));
            imageView.setOnClickListener(new ViewOnClickListenerC0773Mx(this));
            int i2 = A0C;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            int i3 = A06;
            layoutParams.setMargins(i3, i3, i3, i3);
            linearLayout.addView(imageView, layoutParams);
        }
        return linearLayout;
    }

    private View getFooterView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(ME.A01(MD.SETTINGS));
        imageView.setColorFilter(-13272859);
        int i = A05;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 17;
        TextView textView = new TextView(getContext());
        M5.A0X(textView, false, 16);
        textView.setTextColor(-13272859);
        int i2 = A09;
        textView.setPadding(i2, i2, i2, i2);
        textView.setText(C2A.A0D(this.A02.A00()));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new ViewOnClickListenerC0774My(this));
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        return linearLayout;
    }
}
