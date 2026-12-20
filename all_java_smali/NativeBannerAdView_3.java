package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.my.target.R;
import com.my.target.ae;
import com.my.target.common.NavigationType;
import com.my.target.common.views.StarsRatingView;
import com.my.target.ft;
import com.my.target.il;
import com.my.target.io;
import com.my.target.nativeads.banners.NativeBanner;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeBannerAdView extends ViewGroup {
    private static final int STANDARD_BLUE = -16748844;
    private static final int STANDARD_GREY = -6710887;
    private final int adChoicesHeight;
    private final TextView advertTextView;
    private final int advertisingLabelLeftMargin;
    private final TextView ageTextView;
    private final LinearLayout centerLayout;
    private final Button ctaButton;
    private final int ctaHeight;
    private final TextView disclaimerTextView;
    private final IconAdView iconAdView;
    private final int iconDimensions;
    private final int innerMargins;
    private final StarsRatingView ratingView;
    private final int smallMargin;
    private final TextView titleTextView;
    private final LinearLayout topLayout;
    private final TextView urlTextView;
    private final TextView votesTextView;

    public NativeBannerAdView(Context context) {
        this(context, null);
    }

    public NativeBannerAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NativeBannerAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ageTextView = new ft(context);
        this.advertTextView = new TextView(context);
        this.iconAdView = new IconAdView(context);
        this.titleTextView = new TextView(context);
        this.urlTextView = new TextView(context);
        this.ratingView = new StarsRatingView(context);
        this.votesTextView = new TextView(context);
        this.disclaimerTextView = new TextView(context);
        this.ctaButton = new Button(context);
        this.centerLayout = new LinearLayout(context);
        this.topLayout = new LinearLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        io ioVarAe = io.ae(context);
        setId(R.id.nativeads_ad_view);
        this.ageTextView.setId(R.id.nativeads_age_restrictions);
        this.advertTextView.setId(R.id.nativeads_advertising);
        this.iconAdView.setId(R.id.nativeads_icon);
        this.titleTextView.setId(R.id.nativeads_title);
        this.urlTextView.setId(R.id.nativeads_domain);
        this.ratingView.setId(R.id.nativeads_rating);
        this.votesTextView.setId(R.id.nativeads_votes);
        this.disclaimerTextView.setId(R.id.nativeads_disclaimer);
        this.ctaButton.setId(R.id.nativeads_call_to_action);
        io.a(this.votesTextView, "votes_text");
        int iL = ioVarAe.L(4);
        setPadding(iL, iL, iL, iL);
        this.smallMargin = ioVarAe.L(2);
        this.advertisingLabelLeftMargin = ioVarAe.L(4);
        this.iconDimensions = ioVarAe.L(54);
        this.adChoicesHeight = ioVarAe.L(20);
        int iL2 = ioVarAe.L(12);
        int iL3 = ioVarAe.L(10);
        this.ctaHeight = ioVarAe.L(40);
        this.innerMargins = ioVarAe.L(4);
        this.ctaButton.setPadding(iL3, 0, iL3, 0);
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setMaxEms(8);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setTextColor(STANDARD_BLUE);
        this.ctaButton.setTextSize(2, 16.0f);
        io.a(this, -1, -3806472);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 0});
        gradientDrawable.setStroke(ioVarAe.o(1.5f), STANDARD_BLUE);
        gradientDrawable.setCornerRadius(ioVarAe.L(2));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3806472, -3806472});
        gradientDrawable2.setStroke(ioVarAe.o(1.5f), STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(ioVarAe.L(2));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        if (Build.VERSION.SDK_INT >= 16) {
            this.ctaButton.setBackground(stateListDrawable);
        } else {
            this.ctaButton.setBackgroundDrawable(stateListDrawable);
        }
        setClickable(true);
        this.ageTextView.setTextColor(STANDARD_GREY);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(0);
        gradientDrawable3.setStroke(1, -13421773);
        int iL4 = ioVarAe.L(2);
        this.ageTextView.setBackgroundDrawable(gradientDrawable3);
        this.ageTextView.setGravity(17);
        this.ageTextView.setPadding(iL4, 0, 0, 0);
        this.ageTextView.setBackgroundColor(0);
        this.ageTextView.setMaxEms(10);
        this.ageTextView.setLines(1);
        this.ageTextView.setTextSize(2, 10.0f);
        this.advertTextView.setTextSize(2, 10.0f);
        this.advertTextView.setTextColor(STANDARD_GREY);
        this.advertTextView.setLines(1);
        this.advertTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.advertTextView.setPadding(this.advertisingLabelLeftMargin, 0, 0, 0);
        this.titleTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.titleTextView.setTextSize(2, 16.0f);
        this.titleTextView.setTypeface(null, 1);
        this.titleTextView.setMaxLines(2);
        this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.urlTextView.setTextColor(STANDARD_GREY);
        this.urlTextView.setTextSize(2, 14.0f);
        this.urlTextView.setLines(1);
        this.urlTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.urlTextView.setIncludeFontPadding(false);
        this.votesTextView.setTextColor(STANDARD_GREY);
        this.votesTextView.setTextSize(2, 12.0f);
        this.votesTextView.setLines(1);
        this.votesTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.votesTextView.setPadding(ioVarAe.L(4), 0, 0, 0);
        this.disclaimerTextView.setTextColor(STANDARD_GREY);
        this.disclaimerTextView.setTextSize(2, 12.0f);
        this.disclaimerTextView.setMaxLines(2);
        this.disclaimerTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.ratingView.setStarSize(iL2);
        this.topLayout.setOrientation(0);
        this.topLayout.setGravity(16);
        this.centerLayout.setOrientation(1);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(this.iconAdView);
        addView(this.ctaButton);
        addView(this.centerLayout);
        addView(this.topLayout);
        this.topLayout.addView(this.ageTextView);
        this.topLayout.addView(this.advertTextView);
        this.centerLayout.addView(this.titleTextView);
        this.centerLayout.addView(linearLayout);
        this.centerLayout.addView(this.disclaimerTextView);
        linearLayout.addView(this.urlTextView);
        linearLayout.addView(this.ratingView);
        linearLayout.addView(this.votesTextView);
        il.fe();
    }

    private void setText(String str, TextView textView) {
        int i;
        if (TextUtils.isEmpty(str)) {
            i = 8;
        } else {
            textView.setText(str);
            i = 0;
        }
        textView.setVisibility(i);
    }

    public TextView getAdvertisingTextView() {
        return this.advertTextView;
    }

    public TextView getAgeRestrictionTextView() {
        return this.ageTextView;
    }

    public Button getCtaButtonView() {
        return this.ctaButton;
    }

    public TextView getDisclaimerTextView() {
        return this.disclaimerTextView;
    }

    public TextView getDomainTextView() {
        return this.urlTextView;
    }

    public IconAdView getIconImageView() {
        return this.iconAdView;
    }

    public StarsRatingView getStarsRatingView() {
        return this.ratingView;
    }

    public TextView getTitleTextView() {
        return this.titleTextView;
    }

    public TextView getVotesTextView() {
        return this.votesTextView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        io.b(this.topLayout, paddingTop, paddingLeft);
        int iC = io.c(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight(), this.ctaButton.getMeasuredHeight());
        int bottom = this.topLayout.getBottom() + this.innerMargins;
        int iC2 = ((io.c(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2) + this.topLayout.getMeasuredHeight();
        int i5 = this.adChoicesHeight;
        if (iC2 < i5) {
            bottom = paddingTop + i5;
        }
        io.b(this.iconAdView, ((iC - this.iconAdView.getMeasuredHeight()) / 2) + bottom, paddingLeft);
        io.c(this.ctaButton, ((iC - this.ctaButton.getMeasuredHeight()) / 2) + bottom, getMeasuredWidth() - getPaddingRight());
        io.b(this.centerLayout, bottom + ((iC - this.centerLayout.getMeasuredHeight()) / 2), io.c(this.iconAdView.getRight() + this.innerMargins, paddingLeft));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        io.b(this.topLayout, paddingLeft - this.advertisingLabelLeftMargin, paddingTop, Integer.MIN_VALUE);
        this.iconAdView.measure(View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ctaHeight, 1073741824));
        io.b(this.centerLayout, ((paddingLeft - this.iconAdView.getMeasuredWidth()) - this.ctaButton.getMeasuredWidth()) - (this.innerMargins * 2), (paddingTop - this.topLayout.getMeasuredHeight()) - this.smallMargin, Integer.MIN_VALUE);
        int measuredHeight = this.topLayout.getMeasuredHeight() + this.innerMargins;
        int iC = ((io.c(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2) + this.topLayout.getMeasuredHeight();
        int i3 = this.adChoicesHeight;
        if (iC < i3) {
            measuredHeight = i3;
        }
        setMeasuredDimension(size, measuredHeight + io.c(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight()) + getPaddingTop() + getPaddingBottom());
    }

    public void setupView(NativeBanner nativeBanner) {
        if (nativeBanner == null) {
            return;
        }
        ae.a("Setup banner");
        if (nativeBanner.getIcon() != null) {
            this.iconAdView.setVisibility(0);
        } else {
            this.iconAdView.setVisibility(8);
        }
        if (NavigationType.WEB.equals(nativeBanner.getNavigationType())) {
            setText(nativeBanner.getDomain(), this.urlTextView);
            this.ratingView.setVisibility(8);
            this.votesTextView.setVisibility(8);
        } else if ("store".equals(nativeBanner.getNavigationType())) {
            if (nativeBanner.getRating() <= 0.0f || nativeBanner.getRating() > 5.0f) {
                this.ratingView.setVisibility(8);
            } else {
                this.ratingView.setRating(nativeBanner.getRating());
                this.ratingView.setVisibility(0);
                setText(String.valueOf(nativeBanner.getVotes()), this.votesTextView);
                this.urlTextView.setVisibility(8);
                if (nativeBanner.getVotes() > 0) {
                    this.votesTextView.setVisibility(0);
                } else {
                    this.votesTextView.setVisibility(8);
                }
                io.a(this.votesTextView, "votes_text");
            }
        }
        setText(nativeBanner.getTitle(), this.titleTextView);
        setText(nativeBanner.getAdvertisingLabel(), this.advertTextView);
        setText(nativeBanner.getCtaText(), this.ctaButton);
        setText(nativeBanner.getAgeRestrictions(), this.ageTextView);
        setText(nativeBanner.getDisclaimer(), this.disclaimerTextView);
    }
}
