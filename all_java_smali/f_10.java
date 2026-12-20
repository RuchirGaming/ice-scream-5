package com.yandex.mobile.ads.nativeads.template;

import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import com.yandex.mobile.ads.nativeads.NativeAdImage;
import com.yandex.mobile.ads.nativeads.NativeAdLoaderConfiguration;
import com.yandex.mobile.ads.nativeads.NativeAdType;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class f {
    private final NativeAdType a;
    private final String b;
    private final NativeAdImage c;
    private final Float d;
    private final String e;
    private final String f;

    public f(NativeAdAssets nativeAdAssets, NativeAdType nativeAdType) {
        this.b = nativeAdAssets.getCallToAction();
        this.c = nativeAdAssets.getImage();
        this.d = nativeAdAssets.getRating();
        this.e = nativeAdAssets.getReviewCount();
        this.f = nativeAdAssets.getWarning();
        this.a = nativeAdType;
    }

    final boolean a() {
        NativeAdImage nativeAdImage = this.c;
        if (nativeAdImage != null) {
            return NativeAdLoaderConfiguration.NATIVE_IMAGE_SIZE_LARGE.equals(nativeAdImage.a()) || "wide".equals(this.c.a());
        }
        return false;
    }

    private boolean g() {
        if (j()) {
            return NativeAdType.CONTENT == this.a || i();
        }
        return false;
    }

    private boolean h() {
        return (this.d == null && this.e == null) ? false : true;
    }

    private boolean i() {
        return !h();
    }

    final boolean b() {
        if (j()) {
            return g() || a();
        }
        return false;
    }

    final boolean c() {
        return j() || h();
    }

    private boolean j() {
        return this.b != null;
    }

    final boolean d() {
        return g();
    }

    final boolean e() {
        if (g()) {
            return true;
        }
        return a() && i();
    }

    public final boolean f() {
        return this.f != null;
    }
}
