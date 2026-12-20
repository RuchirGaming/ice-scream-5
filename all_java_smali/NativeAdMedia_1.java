package com.yandex.mobile.ads.nativeads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeAdMedia {
    private final float a;

    NativeAdMedia(float f) {
        this.a = f;
    }

    public final float getAspectRatio() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Float.compare(((NativeAdMedia) obj).a, this.a) == 0;
    }

    public final int hashCode() {
        float f = this.a;
        if (f != 0.0f) {
            return Float.floatToIntBits(f);
        }
        return 0;
    }
}
