package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class P5 extends LinearLayout {

    @Nullable
    public LinearLayout A00;
    public final int A01;
    public final XT A02;
    public final OA A03;
    public final OG A04;
    public static final int A07 = (int) (LY.A00 * 16.0f);
    public static final int A08 = (int) (LY.A00 * 16.0f);
    public static final int A06 = (int) (LY.A00 * 8.0f);
    public static final int A05 = (int) (LY.A00 * 72.0f);

    public P5(P3 p3) {
        super(p3.A06);
        this.A02 = p3.A06;
        this.A03 = new OA(this.A02);
        this.A04 = new OG(this.A02, p3.A01, true, false, true);
        this.A01 = p3.A00;
        A03(p3);
    }

    public /* synthetic */ P5(P3 p3, C0894Rq c0894Rq) {
        this(p3);
    }

    private void A00() {
        A01(this.A03, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        A01(this.A04, 170);
        LinearLayout linearLayout = this.A00;
        if (linearLayout != null) {
            A01(linearLayout, 190);
        }
    }

    private void A01(View view, int i) {
        view.setTranslationY(i);
        view.setScaleY(0.75f);
        view.setScaleX(0.75f);
        view.animate().translationYBy(-i).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(P3 p3) {
        if (!TextUtils.isEmpty(p3.A03)) {
            this.A00 = new LinearLayout(getContext());
            this.A00.setGravity(17);
            LinearLayout linearLayout = this.A00;
            int i = A08;
            linearLayout.setPadding(i, i / 2, i, i / 2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, A08 / 2, 0, 0);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            M5.A0X(textView, false, 16);
            textView.setText(p3.A03);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = new ImageView(getContext());
            new AsyncTaskC0905Sb(imageView, this.A02).A04().A07(p3.A02);
            int i2 = A07;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i2, i2);
            layoutParams3.setMargins(0, 0, A08 / 2, 0);
            this.A00.addView(imageView, layoutParams3);
            this.A00.addView(textView, layoutParams2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(100.0f);
            gradientDrawable.setColor(469762047);
            M5.A0S(this.A00, gradientDrawable);
            addView(this.A00, layoutParams);
        }
    }

    private void A03(P3 p3) {
        M5.A0M(this.A03, 0);
        this.A03.setRadius(50);
        if (p3.A04.A00() == C1E.A05) {
            this.A03.setFullCircleCorners(true);
        } else {
            this.A03.setRadius(A06);
        }
        new AsyncTaskC0905Sb(this.A03, this.A02).A04().A07(p3.A05.A01());
        this.A04.A01(p3.A04.A06(), p3.A05.A03(), null, false, true);
        this.A04.getDescriptionTextView().setAlpha(0.8f);
        this.A04.setAlignment(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = A08;
        layoutParams.setMargins(0, i, 0, i / 2);
        View view = this.A03;
        int i2 = A05;
        addView(view, new LinearLayout.LayoutParams(i2, i2));
        addView(this.A04, layoutParams);
        A02(p3);
        M5.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
    }

    public final void A04(P4 p4) {
        A00();
        postDelayed(new C0894Rq(this, p4), this.A01);
    }
}
