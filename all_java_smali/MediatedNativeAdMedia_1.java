package com.yandex.mobile.ads.mediation.nativeads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class MediatedNativeAdMedia {
    private final float a;

    private MediatedNativeAdMedia(Builder builder) {
        this.a = builder.a;
    }

    final float getAspectRatio() {
        return this.a;
    }

    static final class Builder {
        private final float a;

        Builder(float f) {
            this.a = f;
        }

        public final MediatedNativeAdMedia build() {
            return new MediatedNativeAdMedia(this);
        }
    }
}
