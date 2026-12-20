package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.gc;
import com.my.target.io;
import com.my.target.nativeads.banners.NativeAppwallBanner;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AppwallAdTeaserView extends RelativeLayout {
    private NativeAppwallBanner banner;
    private final gc bannerIcon;
    private final ShapeDrawable coinsBgShape;
    private final TextView coinsCountView;
    private final gc coinsIconView;
    private final LinearLayout coinsLayout;
    private final TextView descrView;
    private final gc notificationView;
    private final gc openImageView;
    private final StarsRatingView starsRatingView;
    private final gc statusIconView;
    private final int textColor;
    private final TextView titleView;
    private final io uiUtils;
    private boolean viewed;
    private final TextView votesCountView;

    public AppwallAdTeaserView(Context context) {
        super(context);
        this.textColor = Color.rgb(36, 36, 36);
        this.viewed = false;
        this.bannerIcon = new gc(context);
        this.coinsLayout = new LinearLayout(context);
        this.coinsCountView = new TextView(context);
        this.coinsIconView = new gc(context);
        this.openImageView = new gc(context);
        this.statusIconView = new gc(context);
        this.titleView = new TextView(context);
        this.descrView = new TextView(context);
        this.starsRatingView = new StarsRatingView(context);
        this.votesCountView = new TextView(context);
        this.notificationView = new gc(context);
        io ioVarAe = io.ae(context);
        this.uiUtils = ioVarAe;
        float fL = ioVarAe.L(6);
        this.coinsBgShape = new ShapeDrawable(new RoundRectShape(new float[]{fL, fL, fL, fL, fL, fL, fL, fL}, null, null));
        initView();
    }

    private void initView() {
        int iL = this.uiUtils.L(18);
        int iL2 = this.uiUtils.L(14);
        int iL3 = this.uiUtils.L(53);
        int iFi = io.fi();
        int iFi2 = io.fi();
        int iFi3 = io.fi();
        setBackgroundColor(-1);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iL3 + iL2 + iL2, iL3 + iL + iL);
        this.bannerIcon.setPadding(iL2, iL, iL2, iL);
        addView(this.bannerIcon, layoutParams);
        int iL4 = this.uiUtils.L(20);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iL4, iL4);
        layoutParams2.leftMargin = this.uiUtils.L(57);
        layoutParams2.topMargin = this.uiUtils.L(10);
        this.notificationView.setLayoutParams(layoutParams2);
        addView(this.notificationView);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iL3, iL3);
        layoutParams3.addRule(11);
        layoutParams3.rightMargin = iL2;
        layoutParams3.topMargin = iL;
        this.coinsLayout.setBackgroundDrawable(this.coinsBgShape);
        this.coinsLayout.setOrientation(1);
        addView(this.coinsLayout, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        this.coinsCountView.setTypeface(Typeface.SANS_SERIF);
        this.coinsCountView.setPadding(0, this.uiUtils.L(10), 0, this.uiUtils.L(2));
        this.coinsCountView.setTextSize(2, 13.0f);
        this.coinsCountView.setGravity(49);
        this.coinsLayout.addView(this.coinsCountView, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(this.uiUtils.L(20), this.uiUtils.L(20));
        layoutParams5.gravity = 1;
        this.coinsLayout.addView(this.coinsIconView, layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(this.uiUtils.L(19), -2);
        layoutParams6.addRule(15);
        layoutParams6.addRule(11);
        layoutParams6.rightMargin = this.uiUtils.L(30);
        addView(this.openImageView, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(iL3, iL3);
        layoutParams7.addRule(10);
        layoutParams7.addRule(11);
        addView(this.statusIconView, layoutParams7);
        this.titleView.setTypeface(Typeface.SANS_SERIF);
        this.titleView.setTextSize(2, 18.0f);
        this.titleView.setTextColor(this.textColor);
        this.titleView.setPadding(0, 0, this.uiUtils.L(67), 0);
        this.titleView.setId(iFi3);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.leftMargin = this.uiUtils.L(91);
        layoutParams8.rightMargin = this.uiUtils.L(15);
        layoutParams8.topMargin = this.uiUtils.L(13);
        this.titleView.setLayoutParams(layoutParams8);
        addView(this.titleView);
        this.descrView.setTypeface(Typeface.SANS_SERIF);
        this.descrView.setTextSize(2, 13.0f);
        this.descrView.setTextColor(this.textColor);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.leftMargin = this.uiUtils.L(91);
        layoutParams9.addRule(3, iFi3);
        this.descrView.setId(iFi);
        this.descrView.setLayoutParams(layoutParams9);
        addView(this.descrView);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(3, iFi);
        layoutParams10.leftMargin = this.uiUtils.L(91);
        layoutParams10.topMargin = this.uiUtils.L(5);
        this.starsRatingView.setPadding(0, 0, 0, this.uiUtils.L(20));
        this.starsRatingView.setStarsPadding(this.uiUtils.L(2));
        this.starsRatingView.setStarSize(this.uiUtils.L(12));
        this.starsRatingView.setId(iFi2);
        addView(this.starsRatingView, layoutParams10);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(1, iFi2);
        layoutParams11.addRule(3, iFi);
        layoutParams11.leftMargin = this.uiUtils.L(9);
        this.votesCountView.setTypeface(Typeface.SANS_SERIF);
        this.votesCountView.setPadding(0, this.uiUtils.L(2), 0, 0);
        this.votesCountView.setTextSize(2, 13.0f);
        this.votesCountView.setTextColor(this.textColor);
        this.votesCountView.setGravity(16);
        addView(this.votesCountView, layoutParams11);
    }

    public NativeAppwallBanner getBanner() {
        return this.banner;
    }

    public ImageView getBannerIconImageView() {
        return this.bannerIcon;
    }

    public TextView getCoinsCountTextView() {
        return this.coinsCountView;
    }

    public ImageView getCoinsIconImageView() {
        return this.coinsIconView;
    }

    public TextView getDescriptionTextView() {
        return this.descrView;
    }

    public ImageView getNotificationImageView() {
        return this.notificationView;
    }

    public ImageView getOpenImageView() {
        return this.openImageView;
    }

    public StarsRatingView getStarsRatingView() {
        return this.starsRatingView;
    }

    public ImageView getStatusIconImageView() {
        return this.statusIconView;
    }

    public TextView getTitleTextView() {
        return this.titleView;
    }

    public TextView getVotesCountTextView() {
        return this.votesCountView;
    }

    public boolean isViewed() {
        return this.viewed;
    }

    protected void removeNotification() {
        removeView(this.notificationView);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:17:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122  */
    /* JADX WARN: Code duplicated, block: B:33:0x0128  */
    public void setNativeAppwallBanner(NativeAppwallBanner nativeAppwallBanner) {
        ImageData statusIcon;
        gc gcVar;
        TextView textView;
        int iL;
        this.banner = nativeAppwallBanner;
        this.bannerIcon.setImageData(nativeAppwallBanner.getIcon());
        ImageData bubbleIcon = nativeAppwallBanner.getBubbleIcon();
        this.notificationView.setImageData(bubbleIcon);
        String description = nativeAppwallBanner.getDescription();
        this.titleView.setText(nativeAppwallBanner.getTitle());
        this.descrView.setText(description);
        if (nativeAppwallBanner.isHasNotification()) {
            this.notificationView.setVisibility(0);
            this.notificationView.setImageData(bubbleIcon);
        } else {
            this.notificationView.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() <= 0) {
            if (nativeAppwallBanner.isAppInstalled()) {
                this.coinsLayout.setVisibility(8);
                this.openImageView.setVisibility(0);
                this.openImageView.setImageData(nativeAppwallBanner.getGotoAppIcon());
            } else {
                this.coinsLayout.setVisibility(8);
            }
            statusIcon = nativeAppwallBanner.getStatusIcon();
            gcVar = this.statusIconView;
            if (statusIcon != null) {
                gcVar.setVisibility(0);
                this.statusIconView.setImageData(statusIcon);
            } else {
                gcVar.setVisibility(8);
            }
            if (nativeAppwallBanner.getCoins() != 0 && !nativeAppwallBanner.isAppInstalled()) {
                if (statusIcon != null) {
                    textView = this.descrView;
                    iL = this.uiUtils.L(20);
                }
                if (nativeAppwallBanner.getRating() <= 0.0f) {
                    this.starsRatingView.setVisibility(8);
                    this.votesCountView.setVisibility(8);
                    TextView textView2 = this.descrView;
                    textView2.setPadding(textView2.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.L(20));
                    return;
                }
                this.starsRatingView.setRating(nativeAppwallBanner.getRating());
                this.starsRatingView.setVisibility(0);
                if (nativeAppwallBanner.getVotes() <= 0) {
                    this.votesCountView.setVisibility(8);
                } else {
                    this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                    this.votesCountView.setVisibility(0);
                }
            }
            textView = this.descrView;
            iL = this.uiUtils.L(70);
            textView.setPadding(0, 0, iL, 0);
            if (nativeAppwallBanner.getRating() <= 0.0f) {
                this.starsRatingView.setVisibility(8);
                this.votesCountView.setVisibility(8);
                TextView textView3 = this.descrView;
                textView3.setPadding(textView3.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.L(20));
                return;
            }
            this.starsRatingView.setRating(nativeAppwallBanner.getRating());
            this.starsRatingView.setVisibility(0);
            if (nativeAppwallBanner.getVotes() <= 0) {
                this.votesCountView.setVisibility(8);
            } else {
                this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                this.votesCountView.setVisibility(0);
            }
        }
        this.coinsLayout.setVisibility(0);
        this.coinsIconView.setImageData(nativeAppwallBanner.getCoinsIcon());
        this.coinsCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getCoins())));
        this.coinsCountView.setTextColor(nativeAppwallBanner.getCoinsIconTextColor());
        this.coinsBgShape.getPaint().setColor(nativeAppwallBanner.getCoinsIconBgColor());
        this.openImageView.setVisibility(8);
        statusIcon = nativeAppwallBanner.getStatusIcon();
        gcVar = this.statusIconView;
        if (statusIcon != null) {
            gcVar.setVisibility(0);
            this.statusIconView.setImageData(statusIcon);
        } else {
            gcVar.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() != 0) {
            textView = this.descrView;
            iL = this.uiUtils.L(70);
            textView.setPadding(0, 0, iL, 0);
        } else {
            textView = this.descrView;
            iL = this.uiUtils.L(70);
            textView.setPadding(0, 0, iL, 0);
        }
        if (nativeAppwallBanner.getRating() <= 0.0f) {
            this.starsRatingView.setVisibility(8);
            this.votesCountView.setVisibility(8);
            TextView textView4 = this.descrView;
            textView4.setPadding(textView4.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.L(20));
            return;
        }
        this.starsRatingView.setRating(nativeAppwallBanner.getRating());
        this.starsRatingView.setVisibility(0);
        if (nativeAppwallBanner.getVotes() <= 0) {
            this.votesCountView.setVisibility(8);
        } else {
            this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
            this.votesCountView.setVisibility(0);
        }
    }

    public void setViewed(boolean z) {
        this.viewed = z;
    }
}
