package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.view.Window;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.interstitial.template.listener.InterstitialNativeAdEventListener;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afv implements aac, k {
    private final RelativeLayout a;
    private final n b;
    private final Window c;
    private final com.yandex.mobile.ads.interstitial.template.a d;

    @Override // com.yandex.mobile.ads.impl.k
    public final boolean c() {
        return true;
    }

    public afv(Context context, RelativeLayout relativeLayout, Window window, NativeGenericAd nativeGenericAd, n nVar) {
        this.a = relativeLayout;
        this.b = nVar;
        this.c = window;
        this.d = new com.yandex.mobile.ads.interstitial.template.a(context, nativeGenericAd, this);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void a() {
        this.c.requestFeature(1);
        this.c.addFlags(1024);
        this.c.addFlags(16777216);
        if (kk.a(28)) {
            this.c.setBackgroundDrawableResource(R.color.black);
            this.c.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        this.b.a(1);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void b() {
        this.d.a(this.a, new InterstitialNativeAdEventListener(this.b));
        this.b.a(0, null);
        this.b.a(5, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void d() {
        this.b.a(4, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void e() {
        this.b.a(2, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void f() {
        this.b.a(3, null);
    }

    @Override // com.yandex.mobile.ads.impl.k
    public final void g() {
        this.d.a();
    }

    @Override // com.yandex.mobile.ads.impl.aac
    public final void h() {
        this.b.a();
    }
}
