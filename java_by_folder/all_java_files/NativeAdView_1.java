package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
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
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.banners.NativePromoCard;
import com.my.target.nativeads.factories.NativeViewsFactory;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeAdView extends ViewGroup {
    private static final int STANDARD_BLUE = -16748844;
    private final TextView advertTextView;
    private final int advertisingLabelLeftMargin;
    private final TextView ageTextView;
    private PromoCardRecyclerView.PromoCardAdapter cardAdapter;
    private final LinearLayout centerLayout;
    private final Button ctaButton;
    private final int ctaHeight;
    private final TextView descriptionTextView;
    private final TextView disclaimerTextView;
    private final IconAdView iconAdView;
    private final int iconDimensions;
    private final int innerMargins;
    private MediaAdView mediaAdView;
    private PromoCardRecyclerView promoCardRecyclerView;
    private final int ratingHeight;
    private final LinearLayout ratingLayout;
    private final StarsRatingView ratingView;
    private final int smallMargin;
    private final TextView titleTextView;
    private final LinearLayout topLayout;
    private final TextView urlTextView;
    private final boolean useExtendedCard;
    private final TextView votesTextView;

    public NativeAdView(Context context) {
        this(context, null);
    }

    public NativeAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NativeAdView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false);
    }

    public NativeAdView(Context context, AttributeSet attributeSet, int i, boolean z) {
        View view;
        super(context, attributeSet, i);
        this.useExtendedCard = z;
        this.ageTextView = new ft(context);
        this.advertTextView = new TextView(context);
        this.iconAdView = NativeViewsFactory.getIconAdView(context);
        this.titleTextView = new TextView(context);
        this.urlTextView = new TextView(context);
        this.descriptionTextView = new TextView(context);
        this.ratingView = new StarsRatingView(context);
        this.votesTextView = new TextView(context);
        this.disclaimerTextView = new TextView(context);
        this.ctaButton = new Button(context);
        io ioVarAe = io.ae(context);
        this.centerLayout = new LinearLayout(context);
        this.topLayout = new LinearLayout(context);
        this.ratingLayout = new LinearLayout(context);
        setId(R.id.nativeads_ad_view);
        this.advertTextView.setId(R.id.nativeads_advertising);
        this.titleTextView.setId(R.id.nativeads_title);
        this.descriptionTextView.setId(R.id.nativeads_description);
        this.ratingView.setId(R.id.nativeads_rating);
        this.urlTextView.setId(R.id.nativeads_domain);
        this.disclaimerTextView.setId(R.id.nativeads_disclaimer);
        this.ctaButton.setId(R.id.nativeads_call_to_action);
        this.iconAdView.setId(R.id.nativeads_icon);
        this.ageTextView.setId(R.id.nativeads_age_restrictions);
        this.votesTextView.setId(R.id.nativeads_votes);
        this.ratingView.setId(R.id.nativeads_rating);
        io.a(this.votesTextView, "votes_text");
        int iL = ioVarAe.L(4);
        setPadding(iL, iL, iL, ioVarAe.L(8));
        this.smallMargin = ioVarAe.L(8);
        this.advertisingLabelLeftMargin = ioVarAe.L(9);
        this.iconDimensions = ioVarAe.L(54);
        this.ratingHeight = ioVarAe.L(12);
        int iL2 = ioVarAe.L(10);
        this.ctaHeight = ioVarAe.L(40);
        this.innerMargins = ioVarAe.L(4);
        this.ageTextView.setId(R.id.nativeads_age_restrictions);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -13421773);
        int iL3 = ioVarAe.L(2);
        this.ageTextView.setBackgroundDrawable(gradientDrawable);
        this.ageTextView.setGravity(17);
        this.ageTextView.setPadding(iL3, 0, 0, 0);
        this.ctaButton.setPadding(iL2, 0, iL2, 0);
        this.ctaButton.setMaxEms(8);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setTransformationMethod(null);
        io.a(this, -1, -3806472);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 0});
        gradientDrawable2.setStroke(ioVarAe.o(1.5f), STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(ioVarAe.L(1));
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3806472, -3806472});
        gradientDrawable3.setStroke(ioVarAe.o(1.5f), STANDARD_BLUE);
        gradientDrawable3.setCornerRadius(ioVarAe.L(1));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable3);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable2);
        this.ctaButton.setBackgroundDrawable(stateListDrawable);
        setClickable(true);
        Context context2 = getContext();
        if (z) {
            PromoCardRecyclerView promoCardRecyclerView = NativeViewsFactory.getPromoCardRecyclerView(context2);
            this.promoCardRecyclerView = promoCardRecyclerView;
            promoCardRecyclerView.setId(R.id.nativeads_media_view);
            view = this.promoCardRecyclerView;
        } else {
            MediaAdView mediaAdView = NativeViewsFactory.getMediaAdView(context2);
            this.mediaAdView = mediaAdView;
            mediaAdView.setId(R.id.nativeads_media_view);
            view = this.mediaAdView;
        }
        addView(view);
        addView(this.iconAdView);
        addView(this.ctaButton);
        addView(this.centerLayout);
        addView(this.topLayout);
        this.topLayout.addView(this.ageTextView);
        this.topLayout.addView(this.advertTextView);
        this.centerLayout.addView(this.titleTextView);
        this.centerLayout.addView(this.urlTextView);
        this.centerLayout.addView(this.ratingLayout);
        this.ratingLayout.addView(this.ratingView);
        this.ratingLayout.addView(this.votesTextView);
        addView(this.descriptionTextView);
        addView(this.disclaimerTextView);
        updateDefaultParams();
        il.fd();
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

    private void updateDefaultParams() {
        this.ageTextView.setTextColor(-6710887);
        this.ageTextView.setBackgroundColor(0);
        this.ageTextView.setLines(1);
        this.ageTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.ageTextView.setTextSize(2, 10.0f);
        this.advertTextView.setTextSize(2, 12.0f);
        this.advertTextView.setTextColor(-6710887);
        this.advertTextView.setLines(1);
        this.advertTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.advertTextView.setPadding(this.advertisingLabelLeftMargin, 0, 0, 0);
        this.titleTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.titleTextView.setTextSize(2, 16.0f);
        this.titleTextView.setTypeface(null, 1);
        this.titleTextView.setLines(1);
        this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.urlTextView.setTextColor(-6710887);
        this.urlTextView.setTextSize(2, 14.0f);
        this.urlTextView.setLines(1);
        this.urlTextView.setIncludeFontPadding(false);
        this.urlTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.descriptionTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.descriptionTextView.setTextSize(2, 15.0f);
        this.descriptionTextView.setMaxLines(3);
        this.descriptionTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.votesTextView.setTextColor(-6710887);
        this.votesTextView.setTextSize(2, 12.0f);
        this.votesTextView.setLines(1);
        this.votesTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.votesTextView.setPadding(this.innerMargins, 0, 0, 0);
        this.disclaimerTextView.setTextColor(-6710887);
        this.disclaimerTextView.setTextSize(2, 12.0f);
        this.disclaimerTextView.setMaxLines(2);
        this.disclaimerTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setTextColor(STANDARD_BLUE);
        this.ctaButton.setLines(1);
        this.ctaButton.setTextSize(2, 16.0f);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ratingView.setStarSize(this.ratingHeight);
        this.centerLayout.setOrientation(1);
        this.topLayout.setOrientation(0);
        this.topLayout.setGravity(16);
        this.ratingLayout.setOrientation(0);
        this.ratingLayout.setGravity(16);
    }

    private PromoCardRecyclerView.PromoCardAdapter useAdapter(List<NativePromoCard> list) {
        if (this.cardAdapter == null) {
            this.cardAdapter = new PromoCardRecyclerView.PromoCardAdapter() { // from class: com.my.target.nativeads.views.NativeAdView.1
                @Override // com.my.target.nativeads.views.PromoCardRecyclerView.PromoCardAdapter
                public PromoCardView getPromoCardView() {
                    return NativeViewsFactory.getNativeAdCardView(NativeAdView.this.getContext());
                }
            };
        }
        this.cardAdapter.setCards(list);
        return this.cardAdapter;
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

    public TextView getDescriptionTextView() {
        return this.descriptionTextView;
    }

    public TextView getDisclaimerTextView() {
        return this.disclaimerTextView;
    }

    public TextView getDomainOrCategoryTextView() {
        return this.urlTextView;
    }

    public IconAdView getIconImageView() {
        return this.iconAdView;
    }

    public MediaAdView getMediaAdView() {
        return this.mediaAdView;
    }

    public PromoCardRecyclerView getPromoCardRecyclerView() {
        return this.promoCardRecyclerView;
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
        PromoCardRecyclerView promoCardRecyclerView;
        int paddingLeft = getPaddingLeft();
        io.b(this.topLayout, getPaddingTop(), paddingLeft);
        int iC = io.c(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight());
        int bottom = this.topLayout.getBottom() + this.innerMargins;
        io.b(this.iconAdView, ((iC - this.iconAdView.getMeasuredHeight()) / 2) + bottom, paddingLeft);
        io.b(this.centerLayout, ((iC - this.centerLayout.getMeasuredHeight()) / 2) + bottom, io.c(this.iconAdView.getRight() + this.innerMargins, paddingLeft));
        int i5 = bottom + iC;
        int bottom2 = this.smallMargin + i5;
        if (this.useExtendedCard && (promoCardRecyclerView = this.promoCardRecyclerView) != null) {
            io.b(promoCardRecyclerView, i5 + this.innerMargins, paddingLeft);
            return;
        }
        io.b(this.mediaAdView, bottom2, paddingLeft);
        int iC2 = io.c(this.descriptionTextView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight());
        MediaAdView mediaAdView = this.mediaAdView;
        if (mediaAdView != null) {
            bottom2 = mediaAdView.getBottom();
        }
        int paddingBottom = bottom2 + getPaddingBottom();
        int measuredHeight = ((iC2 - this.descriptionTextView.getMeasuredHeight()) / 2) + paddingBottom;
        int measuredHeight2 = ((iC2 - this.ctaButton.getMeasuredHeight()) / 2) + paddingBottom;
        io.b(this.descriptionTextView, measuredHeight, paddingLeft);
        io.c(this.ctaButton, measuredHeight2, getMeasuredWidth() - getPaddingRight());
        io.b(this.disclaimerTextView, paddingBottom + iC2 + this.smallMargin, paddingLeft);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        int paddingBottom;
        PromoCardRecyclerView promoCardRecyclerView;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        io.b(this.topLayout, paddingLeft - this.advertisingLabelLeftMargin, paddingTop, Integer.MIN_VALUE);
        this.iconAdView.measure(View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE));
        io.b(this.centerLayout, (paddingLeft - this.iconAdView.getMeasuredWidth()) - this.innerMargins, (paddingTop - this.topLayout.getMeasuredHeight()) - this.smallMargin, Integer.MIN_VALUE);
        if (!this.useExtendedCard || (promoCardRecyclerView = this.promoCardRecyclerView) == null) {
            MediaAdView mediaAdView = this.mediaAdView;
            if (mediaAdView != null) {
                mediaAdView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE));
                this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ctaHeight, 1073741824));
                io.b(this.descriptionTextView, (paddingLeft - this.ctaButton.getMeasuredWidth()) - this.innerMargins, paddingTop, Integer.MIN_VALUE);
                io.b(this.disclaimerTextView, paddingLeft, paddingTop, Integer.MIN_VALUE);
                size2 = this.topLayout.getMeasuredHeight() + this.innerMargins + io.c(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight()) + this.mediaAdView.getMeasuredHeight() + this.smallMargin + getPaddingBottom() + io.c(this.descriptionTextView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight()) + getPaddingTop() + getPaddingBottom();
                int measuredHeight2 = this.disclaimerTextView.getVisibility() == 0 ? this.disclaimerTextView.getMeasuredHeight() : 0;
                if (measuredHeight2 > 0) {
                    measuredHeight = size2 + measuredHeight2;
                    paddingBottom = this.smallMargin;
                }
            }
            setMeasuredDimension(size, size2);
        }
        promoCardRecyclerView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE));
        measuredHeight = this.topLayout.getMeasuredHeight() + this.innerMargins + io.c(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight()) + this.promoCardRecyclerView.getMeasuredHeight() + getPaddingTop();
        paddingBottom = getPaddingBottom();
        size2 = measuredHeight + paddingBottom;
        setMeasuredDimension(size, size2);
    }

    public void setupView(NativePromoBanner nativePromoBanner) {
        if (nativePromoBanner == null) {
            return;
        }
        ae.a("Setup banner");
        if (nativePromoBanner.getIcon() != null) {
            this.iconAdView.setVisibility(0);
        } else {
            this.iconAdView.setVisibility(8);
        }
        if (!this.useExtendedCard || this.promoCardRecyclerView == null) {
            setText(nativePromoBanner.getCtaText(), this.ctaButton);
        } else {
            this.ctaButton.setVisibility(8);
            this.disclaimerTextView.setVisibility(8);
            this.promoCardRecyclerView.setPromoCardAdapter(useAdapter(nativePromoBanner.getCards()));
        }
        if (NavigationType.WEB.equals(nativePromoBanner.getNavigationType())) {
            if (!this.useExtendedCard) {
                this.ratingView.setVisibility(8);
                this.votesTextView.setVisibility(8);
                setText(nativePromoBanner.getDomain(), this.urlTextView);
            }
        } else if ("store".equals(nativePromoBanner.getNavigationType())) {
            String category = nativePromoBanner.getCategory();
            String subCategory = nativePromoBanner.getSubCategory();
            String str = "";
            if (!TextUtils.isEmpty(category)) {
                str = "" + category;
                if (!TextUtils.isEmpty(subCategory)) {
                    str = str + ", ";
                }
            }
            if (!TextUtils.isEmpty(subCategory)) {
                str = str + subCategory;
            }
            io.a(this.urlTextView, "category_text");
            setText(str, this.urlTextView);
            if (nativePromoBanner.getRating() > 0.0f && nativePromoBanner.getRating() <= 5.0f) {
                this.ratingView.setVisibility(0);
                if (nativePromoBanner.getVotes() > 0) {
                    setText(String.valueOf(nativePromoBanner.getVotes()), this.votesTextView);
                } else {
                    this.votesTextView.setVisibility(8);
                }
                this.ratingView.setRating(nativePromoBanner.getRating());
            }
        }
        setText(nativePromoBanner.getDisclaimer(), this.disclaimerTextView);
        setText(nativePromoBanner.getTitle(), this.titleTextView);
        setText(nativePromoBanner.getDescription(), this.descriptionTextView);
        setText(nativePromoBanner.getAdvertisingLabel(), this.advertTextView);
        setText(nativePromoBanner.getAgeRestrictions(), this.ageTextView);
    }
}
