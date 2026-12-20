package com.my.target;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.views.MediaAdView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gt extends ViewGroup {
    private final Button ctaButton;
    private final TextView disclaimerTextView;
    private final StarsRatingView lb;
    private final TextView lc;
    private final TextView lk;
    private final gd ll;
    private final TextView lm;
    private final gc ln;
    private final int lo;
    private final int lp;
    private final int lq;
    private final LinearLayout ratingLayout;
    private final io uiUtils;

    public gt(Context context, io ioVar) {
        super(context);
        this.uiUtils = ioVar;
        Button button = new Button(context);
        this.ctaButton = button;
        io.a(button, "cta_button");
        gc gcVar = new gc(context);
        this.ln = gcVar;
        io.a(gcVar, "icon_image");
        this.ll = new gd(context);
        TextView textView = new TextView(context);
        this.lk = textView;
        io.a(textView, "description_text");
        TextView textView2 = new TextView(context);
        this.disclaimerTextView = textView2;
        io.a(textView2, "disclaimer_text");
        this.ratingLayout = new LinearLayout(context);
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.lb = starsRatingView;
        io.a(starsRatingView, "stars_view");
        TextView textView3 = new TextView(context);
        this.lc = textView3;
        io.a(textView3, "votes_text");
        TextView textView4 = new TextView(context);
        this.lm = textView4;
        io.a(textView4, "domain_text");
        this.lo = ioVar.L(16);
        this.lq = ioVar.L(8);
        this.lp = ioVar.L(64);
    }

    private void a(int i, View... viewArr) {
        int height = this.ln.getHeight();
        int height2 = getHeight();
        int width = this.ctaButton.getWidth();
        int height3 = this.ctaButton.getHeight();
        int width2 = this.ln.getWidth();
        this.ln.setPivotX(0.0f);
        this.ln.setPivotY(height / 2.0f);
        this.ctaButton.setPivotX(width);
        this.ctaButton.setPivotY(height3 / 2.0f);
        float f = height2 * 0.3f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.lk, (Property<TextView, Float>) View.ALPHA, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.disclaimerTextView, (Property<TextView, Float>) View.ALPHA, 0.0f));
        if (this.ratingLayout.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.ratingLayout, (Property<LinearLayout, Float>) View.ALPHA, 1.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<gt, Float>) View.ALPHA, 0.6f));
        float f2 = -(width2 * 0.3f);
        arrayList.add(ObjectAnimator.ofFloat(this.ll, (Property<gd, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.ratingLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.lm, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.lk, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.disclaimerTextView, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<gt, Float>) View.TRANSLATION_Y, f));
        float f3 = (-f) / 2.0f;
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.TRANSLATION_Y, f3));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.TRANSLATION_Y, f3));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f));
        }
        if (this.ratingLayout.isEnabled()) {
            this.ratingLayout.setVisibility(0);
        }
        if (this.lm.isEnabled()) {
            this.lm.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.my.target.gt.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                gt.this.disclaimerTextView.setVisibility(8);
                gt.this.lk.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(i);
        animatorSet.start();
    }

    private void b(View... viewArr) {
        a(0, viewArr);
    }

    private void e(View... viewArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.lk, (Property<TextView, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.disclaimerTextView, (Property<TextView, Float>) View.ALPHA, 1.0f));
        if (this.ratingLayout.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.ratingLayout, (Property<LinearLayout, Float>) View.ALPHA, 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<gt, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ll, (Property<gd, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ratingLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.lm, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.lk, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.disclaimerTextView, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<gt, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ctaButton, (Property<Button, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.ln, (Property<gc, Float>) View.TRANSLATION_Y, 0.0f));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        if (!TextUtils.isEmpty(this.disclaimerTextView.getText().toString())) {
            this.disclaimerTextView.setVisibility(0);
        }
        this.lk.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.my.target.gt.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (gt.this.ratingLayout.isEnabled()) {
                    gt.this.ratingLayout.setVisibility(8);
                }
                if (gt.this.lm.isEnabled()) {
                    gt.this.lm.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public void a(bq bqVar, View.OnClickListener onClickListener) {
        if (bqVar.dW) {
            setOnClickListener(onClickListener);
            this.ctaButton.setOnClickListener(onClickListener);
            return;
        }
        if (bqVar.dQ) {
            this.ctaButton.setOnClickListener(onClickListener);
        } else {
            this.ctaButton.setEnabled(false);
        }
        if (bqVar.dV) {
            setOnClickListener(onClickListener);
        } else {
            setOnClickListener(null);
        }
        if (bqVar.dK) {
            this.ll.getLeftText().setOnClickListener(onClickListener);
        } else {
            this.ll.getLeftText().setOnClickListener(null);
        }
        if (bqVar.dR) {
            this.ll.getRightBorderedView().setOnClickListener(onClickListener);
        } else {
            this.ll.getRightBorderedView().setOnClickListener(null);
        }
        if (bqVar.dM) {
            this.ln.setOnClickListener(onClickListener);
        } else {
            this.ln.setOnClickListener(null);
        }
        if (bqVar.dL) {
            this.lk.setOnClickListener(onClickListener);
        } else {
            this.lk.setOnClickListener(null);
        }
        if (bqVar.dO) {
            this.lb.setOnClickListener(onClickListener);
        } else {
            this.lb.setOnClickListener(null);
        }
        if (bqVar.dP) {
            this.lc.setOnClickListener(onClickListener);
        } else {
            this.lc.setOnClickListener(null);
        }
        if (bqVar.dT) {
            this.lm.setOnClickListener(onClickListener);
        } else {
            this.lm.setOnClickListener(null);
        }
    }

    public void a(View... viewArr) {
        if (getVisibility() == 0) {
            b(viewArr);
        }
    }

    void c(View... viewArr) {
        if (getVisibility() == 0) {
            a(300, viewArr);
        }
    }

    void d(View... viewArr) {
        e(viewArr);
    }

    public void initView() {
        setBackgroundColor(1711276032);
        this.lk.setTextColor(-2236963);
        this.lk.setEllipsize(TextUtils.TruncateAt.END);
        this.lm.setTextColor(-6710887);
        this.lm.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -3355444);
        this.disclaimerTextView.setPadding(this.uiUtils.L(4), this.uiUtils.L(4), this.uiUtils.L(4), this.uiUtils.L(4));
        this.disclaimerTextView.setBackgroundDrawable(gradientDrawable);
        this.disclaimerTextView.setTextSize(2, 12.0f);
        this.disclaimerTextView.setTextColor(-3355444);
        this.disclaimerTextView.setVisibility(8);
        this.ratingLayout.setOrientation(0);
        this.ratingLayout.setGravity(16);
        this.ratingLayout.setVisibility(8);
        this.lc.setTextColor(-6710887);
        this.lc.setGravity(16);
        this.lc.setTextSize(2, 14.0f);
        this.ctaButton.setPadding(this.uiUtils.L(15), 0, this.uiUtils.L(15), 0);
        this.ctaButton.setMinimumWidth(this.uiUtils.L(100));
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setTextSize(2, 22.0f);
        this.ctaButton.setMaxEms(10);
        this.ctaButton.setSingleLine();
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        ft rightBorderedView = this.ll.getRightBorderedView();
        rightBorderedView.e(1, -7829368);
        rightBorderedView.setPadding(this.uiUtils.L(2), 0, 0, 0);
        rightBorderedView.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        rightBorderedView.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.uiUtils.L(3));
        rightBorderedView.setBackgroundColor(1711276032);
        this.lb.setStarSize(this.uiUtils.L(12));
        this.ratingLayout.addView(this.lb);
        this.ratingLayout.addView(this.lc);
        this.ratingLayout.setVisibility(8);
        this.lm.setVisibility(8);
        addView(this.ll);
        addView(this.ratingLayout);
        addView(this.lm);
        addView(this.lk);
        addView(this.disclaimerTextView);
        addView(this.ln);
        addView(this.ctaButton);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = this.ln.getMeasuredHeight();
        int measuredWidth2 = this.ln.getMeasuredWidth();
        int i5 = (measuredHeight - measuredHeight2) / 2;
        gc gcVar = this.ln;
        int i6 = this.lo;
        gcVar.layout(i6, i5, i6 + measuredWidth2, measuredHeight2 + i5);
        int measuredWidth3 = this.ctaButton.getMeasuredWidth();
        int measuredHeight3 = this.ctaButton.getMeasuredHeight();
        int i7 = (measuredHeight - measuredHeight3) / 2;
        int i8 = this.lo;
        this.ctaButton.layout((measuredWidth - measuredWidth3) - i8, i7, measuredWidth - i8, measuredHeight3 + i7);
        int i9 = this.lo;
        int i10 = measuredWidth2 + i9 + i9;
        gd gdVar = this.ll;
        gdVar.layout(i10, this.lq, gdVar.getMeasuredWidth() + i10, this.lq + this.ll.getMeasuredHeight());
        this.ratingLayout.layout(i10, this.ll.getBottom(), this.ratingLayout.getMeasuredWidth() + i10, this.ll.getBottom() + this.ratingLayout.getMeasuredHeight());
        this.lm.layout(i10, this.ll.getBottom(), this.lm.getMeasuredWidth() + i10, this.ll.getBottom() + this.lm.getMeasuredHeight());
        this.lk.layout(i10, this.ll.getBottom(), this.lk.getMeasuredWidth() + i10, this.ll.getBottom() + this.lk.getMeasuredHeight());
        this.disclaimerTextView.layout(i10, this.lk.getBottom(), this.disclaimerTextView.getMeasuredWidth() + i10, this.lk.getBottom() + this.disclaimerTextView.getMeasuredHeight());
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2) / 4;
        int i3 = size - (this.lo * 2);
        int i4 = size2 - (this.lq * 2);
        int iMin = Math.min(i4, this.lp);
        this.ln.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(iMin, 1073741824));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iMin - (this.lq * 2), 1073741824));
        int measuredWidth = ((i3 - this.ln.getMeasuredWidth()) - this.ctaButton.getMeasuredWidth()) - (this.lo * 2);
        this.ll.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE));
        this.ratingLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE));
        this.lm.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE));
        this.lk.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i4 - this.ll.getMeasuredHeight(), Integer.MIN_VALUE));
        this.disclaimerTextView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE));
        int measuredHeight = this.ll.getMeasuredHeight() + Math.max(this.lk.getMeasuredHeight(), this.ratingLayout.getMeasuredHeight()) + (this.lq * 2);
        if (this.disclaimerTextView.getVisibility() == 0) {
            measuredHeight += this.disclaimerTextView.getMeasuredHeight();
        }
        setMeasuredDimension(size, Math.max(this.ctaButton.getMeasuredHeight(), Math.max(this.ln.getMeasuredHeight(), measuredHeight)) + (this.lq * 2));
    }

    public void setBanner(ce ceVar) {
        this.ll.getLeftText().setText(ceVar.getTitle());
        this.lk.setText(ceVar.getDescription());
        String disclaimer = ceVar.getDisclaimer();
        if (TextUtils.isEmpty(disclaimer)) {
            this.disclaimerTextView.setVisibility(8);
        } else {
            this.disclaimerTextView.setVisibility(0);
            this.disclaimerTextView.setText(disclaimer);
        }
        ImageData icon = ceVar.getIcon();
        if (icon != null) {
            this.ln.setVisibility(0);
            this.ln.setImageData(icon);
        } else {
            this.ln.setVisibility(8);
        }
        this.ctaButton.setText(ceVar.getCtaText());
        if ("".equals(ceVar.getAgeRestrictions())) {
            this.ll.getRightBorderedView().setVisibility(8);
        } else {
            this.ll.getRightBorderedView().setText(ceVar.getAgeRestrictions());
        }
        io.a(this.ctaButton, -16733198, -16746839, this.uiUtils.L(2));
        this.ctaButton.setTextColor(-1);
        if ("store".equals(ceVar.getNavigationType())) {
            if (ceVar.getVotes() == 0 || ceVar.getRating() <= 0.0f) {
                this.ratingLayout.setEnabled(false);
                this.ratingLayout.setVisibility(8);
            } else {
                this.ratingLayout.setEnabled(true);
                this.lb.setRating(ceVar.getRating());
                this.lc.setText(String.valueOf(ceVar.getVotes()));
            }
            this.lm.setEnabled(false);
        } else {
            String domain = ceVar.getDomain();
            if (TextUtils.isEmpty(domain)) {
                this.lm.setEnabled(false);
                this.lm.setVisibility(8);
            } else {
                this.lm.setEnabled(true);
                this.lm.setText(domain);
            }
            this.ratingLayout.setEnabled(false);
        }
        if (ceVar.getVideoBanner() == null || !ceVar.getVideoBanner().isAutoPlay()) {
            this.ratingLayout.setVisibility(8);
            this.lm.setVisibility(8);
        }
    }
}
