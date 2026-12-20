package com.yandex.mobile.ads.nativeads.template;

import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import com.yandex.mobile.ads.nativeads.NativeAdImage;
import com.yandex.mobile.ads.nativeads.NativeAdLoaderConfiguration;
import com.yandex.mobile.ads.nativeads.NativeAdMedia;
import com.yandex.mobile.ads.nativeads.NativeAdType;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e {
    private final NativeAdImage a;
    private final NativeAdImage b;
    private final NativeAdImage c;
    private final NativeAdMedia d;
    private final NativeAdType e;

    public e(NativeAdAssets nativeAdAssets, NativeAdType nativeAdType) {
        this.a = nativeAdAssets.getFavicon();
        this.b = nativeAdAssets.getIcon();
        this.c = nativeAdAssets.getImage();
        this.d = nativeAdAssets.getMedia();
        this.e = nativeAdType;
    }

    static boolean a(NativeAdImage nativeAdImage) {
        return NativeAdLoaderConfiguration.NATIVE_IMAGE_SIZE_LARGE.equals(nativeAdImage.a()) || "wide".equals(nativeAdImage.a());
    }

    static boolean b(NativeAdImage nativeAdImage) {
        return "fill".equals(nativeAdImage.a());
    }

    final boolean a() {
        NativeAdImage nativeAdImage;
        return (b() || this.a == null || !(f() || (nativeAdImage = this.c) == null || a(nativeAdImage))) ? false : true;
    }

    final boolean b() {
        if (this.b != null) {
            return g() || !c();
        }
        return false;
    }

    final boolean c() {
        NativeAdImage nativeAdImage;
        return (f() || (nativeAdImage = this.c) == null || a(nativeAdImage) || g()) ? false : true;
    }

    final boolean d() {
        NativeAdImage nativeAdImage;
        return (f() || (nativeAdImage = this.c) == null || !a(nativeAdImage)) ? false : true;
    }

    final boolean e() {
        NativeAdImage nativeAdImage;
        return (f() || (nativeAdImage = this.c) == null || !b(nativeAdImage)) ? false : true;
    }

    final boolean f() {
        return this.d != null;
    }

    private boolean g() {
        return NativeAdType.APP_INSTALL == this.e;
    }
}
