package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeAppInstallAdView extends v<aw> {
    private TextView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private ImageView f;
    private MediaView g;
    private TextView h;
    private View i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;

    public NativeAppInstallAdView(Context context) {
        super(context);
    }

    public NativeAppInstallAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NativeAppInstallAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final void setAgeView(TextView textView) {
        this.a = textView;
    }

    public final void setBodyView(TextView textView) {
        this.b = textView;
    }

    public final void setCallToActionView(Button button) {
        this.c = button;
    }

    public final void setCallToActionTextView(TextView textView) {
        this.c = textView;
    }

    public final void setDomainView(TextView textView) {
        this.d = textView;
    }

    @Deprecated
    public final void setFeedbackView(Button button) {
        this.e = button;
    }

    public final void setFeedbackTextView(TextView textView) {
        this.e = textView;
    }

    public final void setIconView(ImageView imageView) {
        this.f = imageView;
    }

    public final void setMediaView(MediaView mediaView) {
        this.g = mediaView;
    }

    public final void setPriceView(TextView textView) {
        this.h = textView;
    }

    public final <T extends View & Rating> void setRatingView(T t) {
        this.i = t;
    }

    public final void setReviewCountView(TextView textView) {
        this.j = textView;
    }

    public final void setSponsoredView(TextView textView) {
        this.k = textView;
    }

    public final void setTitleView(TextView textView) {
        this.l = textView;
    }

    public final void setWarningView(TextView textView) {
        this.m = textView;
    }

    final TextView a() {
        return this.a;
    }

    final TextView b() {
        return this.b;
    }

    final TextView c() {
        return this.c;
    }

    final TextView d() {
        return this.d;
    }

    final TextView e() {
        return this.e;
    }

    final ImageView f() {
        return this.f;
    }

    final MediaView g() {
        return this.g;
    }

    final TextView h() {
        return this.h;
    }

    final View i() {
        return this.i;
    }

    final TextView j() {
        return this.j;
    }

    final TextView k() {
        return this.k;
    }

    final TextView l() {
        return this.l;
    }

    final TextView m() {
        return this.m;
    }

    @Override // com.yandex.mobile.ads.nativeads.v
    public final aw getNativeAd() {
        return (aw) super.getNativeAd();
    }
}
