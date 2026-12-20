package com.yandex.mobile.ads.nativeads;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeAdViewBinder {
    private final View a;
    private final TextView b;
    private final TextView c;
    private final TextView d;
    private final TextView e;
    private final ImageView f;
    private final TextView g;
    private final ImageView h;
    private final MediaView i;
    private final TextView j;
    private final View k;
    private final TextView l;
    private final TextView m;
    private final TextView n;
    private final TextView o;

    private NativeAdViewBinder(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
    }

    final View getNativeAdView() {
        return this.a;
    }

    final TextView getAgeView() {
        return this.b;
    }

    final TextView getBodyView() {
        return this.c;
    }

    @Deprecated
    final Button getCallToActionView() {
        TextView textView = this.d;
        if (textView instanceof Button) {
            return (Button) textView;
        }
        return null;
    }

    final TextView getCallToActionTextView() {
        return this.d;
    }

    final TextView getDomainView() {
        return this.e;
    }

    final ImageView getFaviconView() {
        return this.f;
    }

    @Deprecated
    final Button getFeedbackView() {
        TextView textView = this.g;
        if (textView instanceof Button) {
            return (Button) textView;
        }
        return null;
    }

    final TextView getFeedbackTextView() {
        return this.g;
    }

    final ImageView getIconView() {
        return this.h;
    }

    final MediaView getMediaView() {
        return this.i;
    }

    final TextView getPriceView() {
        return this.j;
    }

    final View getRatingView() {
        return this.k;
    }

    final TextView getReviewCountView() {
        return this.l;
    }

    final TextView getSponsoredView() {
        return this.m;
    }

    final TextView getTitleView() {
        return this.n;
    }

    final TextView getWarningView() {
        return this.o;
    }

    public static final class Builder {
        private final View a;
        private TextView b;
        private TextView c;
        private TextView d;
        private TextView e;
        private ImageView f;
        private TextView g;
        private ImageView h;
        private MediaView i;
        private TextView j;
        private View k;
        private TextView l;
        private TextView m;
        private TextView n;
        private TextView o;

        @Deprecated
        Builder(View view) {
            this.a = view;
        }

        public Builder(NativeAdView nativeAdView) {
            this.a = nativeAdView;
        }

        public final NativeAdViewBinder build() {
            return new NativeAdViewBinder(this);
        }

        public final Builder setAgeView(TextView textView) {
            this.b = textView;
            return this;
        }

        public final Builder setBodyView(TextView textView) {
            this.c = textView;
            return this;
        }

        public final Builder setCallToActionTextView(TextView textView) {
            this.d = textView;
            return this;
        }

        @Deprecated
        public final Builder setCallToActionView(Button button) {
            this.d = button;
            return this;
        }

        public final Builder setDomainView(TextView textView) {
            this.e = textView;
            return this;
        }

        public final Builder setFaviconView(ImageView imageView) {
            this.f = imageView;
            return this;
        }

        @Deprecated
        public final Builder setFeedbackView(Button button) {
            this.g = button;
            return this;
        }

        public final Builder setFeedbackTextView(TextView textView) {
            this.g = textView;
            return this;
        }

        public final Builder setIconView(ImageView imageView) {
            this.h = imageView;
            return this;
        }

        public final Builder setMediaView(MediaView mediaView) {
            this.i = mediaView;
            return this;
        }

        public final Builder setPriceView(TextView textView) {
            this.j = textView;
            return this;
        }

        public final <T extends View & Rating> Builder setRatingView(T t) {
            this.k = t;
            return this;
        }

        public final Builder setReviewCountView(TextView textView) {
            this.l = textView;
            return this;
        }

        public final Builder setSponsoredView(TextView textView) {
            this.m = textView;
            return this;
        }

        public final Builder setTitleView(TextView textView) {
            this.n = textView;
            return this;
        }

        public final Builder setWarningView(TextView textView) {
            this.o = textView;
            return this;
        }
    }
}
