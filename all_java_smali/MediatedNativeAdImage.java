package com.yandex.mobile.ads.mediation.nativeads;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class MediatedNativeAdImage {
    private final int a;
    private final int b;
    private final String c;
    private final Drawable d;

    private MediatedNativeAdImage(Builder builder) {
        this.c = builder.c;
        this.a = builder.a;
        this.b = builder.b;
        this.d = builder.d;
    }

    final int getWidth() {
        return this.a;
    }

    final int getHeight() {
        return this.b;
    }

    public final Drawable getDrawable() {
        return this.d;
    }

    final String getUrl() {
        return this.c;
    }

    static final class Builder {
        private int a;
        private int b;
        private final String c;
        private Drawable d;

        Builder(String str) {
            this.c = str;
        }

        public final MediatedNativeAdImage build() {
            return new MediatedNativeAdImage(this);
        }

        final Builder setWidth(int i) {
            this.a = i;
            return this;
        }

        final Builder setHeight(int i) {
            this.b = i;
            return this;
        }

        final Builder setDrawable(Drawable drawable) {
            this.d = drawable;
            return this;
        }
    }
}
