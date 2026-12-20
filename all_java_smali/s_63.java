package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.alb;
import com.yandex.mobile.ads.impl.es;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;
import com.yandex.mobile.ads.impl.km;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class s implements com.yandex.mobile.ads.impl.az.a {
    private final es a;
    private NativeAdEventListener b;

    public s(Context context, hg hgVar) {
        this.a = new es(context, hgVar);
    }

    final void a(NativeAdEventListener nativeAdEventListener) {
        this.b = nativeAdEventListener;
    }

    public final void a(kc.a aVar) {
        this.a.a(aVar);
    }

    public final void a() {
        this.a.d();
    }

    public final void b() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdClosed();
        }
        this.a.b();
    }

    public final void c() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener != null) {
            km.a(nativeAdEventListener, "onAdImpressionTracked", new Object[0]);
        }
    }

    public final void d() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdLeftApplication();
        }
        this.a.c();
    }

    public final void e() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener != null) {
            nativeAdEventListener.onAdOpened();
        }
        this.a.a();
    }

    public final void f() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener instanceof ClosableNativeAdEventListener) {
            ((ClosableNativeAdEventListener) nativeAdEventListener).closeNativeAd();
        }
    }

    final void i() {
        this.a.e();
    }

    public final void a(alb albVar) {
        this.a.a(albVar.b());
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void g() {
        c();
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void h() {
        NativeAdEventListener nativeAdEventListener = this.b;
        if (nativeAdEventListener != null) {
            km.a(nativeAdEventListener, "onAdapterImpressionTracked", new Object[0]);
        }
    }
}
