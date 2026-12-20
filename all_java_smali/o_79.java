package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.interstitial.template.InterstitialNativeAdView;
import com.yandex.mobile.ads.nativeads.template.NativeBannerView;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class o extends bg implements ae, bf {
    protected j a;
    private final ab b;
    private final g c;
    private final bu d;
    private final av e;

    o(Context context, ale aleVar, ab abVar, j jVar, d dVar) {
        super(context, dVar);
        this.b = abVar;
        this.a = jVar;
        q qVarA = dVar.a();
        this.c = g.a(qVarA.c().d());
        av avVar = new av(Collections.singletonList(aleVar), qVarA.a());
        NativeAdType nativeAdTypeB = aleVar.b();
        if (nativeAdTypeB != null) {
            avVar.a(nativeAdTypeB.getValue());
        }
        this.e = avVar;
        a(avVar);
        this.d = new bu();
    }

    @Override // com.yandex.mobile.ads.nativeads.ae
    public final void a(NativeBannerView nativeBannerView) throws NativeAdException {
        b(nativeBannerView, new com.yandex.mobile.ads.nativeads.template.d());
    }

    @Override // com.yandex.mobile.ads.nativeads.ae
    public final void a(InterstitialNativeAdView interstitialNativeAdView) throws NativeAdException {
        b(interstitialNativeAdView, new l());
    }

    private void b(v<bg> vVar, aq aqVar) throws NativeAdException {
        vVar.a(this);
        a(vVar, (aq<v<bg>>) aqVar, this.c, bg.a.TEMPLATE);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public void bindNativeAd(NativeAdViewBinder nativeAdViewBinder) throws NativeAdException {
        View nativeAdView = nativeAdViewBinder.getNativeAdView();
        this.d.a(nativeAdView, new bu.b() { // from class: com.yandex.mobile.ads.nativeads.o.1
            @Override // com.yandex.mobile.ads.nativeads.bu.b
            public final void a() {
                o.this.b();
            }

            @Override // com.yandex.mobile.ads.nativeads.bu.b
            public final void b() {
                o.this.c();
            }
        });
        a(nativeAdView, new ao(nativeAdViewBinder), g.a(), bg.a.CUSTOM);
    }

    final void a(v vVar, aq aqVar) throws NativeAdException {
        a(vVar, (aq<v>) aqVar, g.a(), bg.a.CUSTOM);
    }

    private <T extends View> void a(T t, aq<T> aqVar, g gVar, bg.a aVar) throws NativeAdException {
        this.e.a(aVar);
        a(t, this.a, aqVar, gVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public NativeAdType getAdType() {
        return this.b.a();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public String getInfo() {
        return this.b.b();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public NativeAdAssets getAdAssets() {
        return this.b.d();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public void loadImages() {
        this.b.c();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public void addImageLoadingListener(NativeAdImageLoadingListener nativeAdImageLoadingListener) {
        this.b.a(nativeAdImageLoadingListener);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeGenericAd
    public void removeImageLoadingListener(NativeAdImageLoadingListener nativeAdImageLoadingListener) {
        this.b.b(nativeAdImageLoadingListener);
    }

    @Override // com.yandex.mobile.ads.nativeads.bg
    final void a(Context context) {
        this.d.a(context);
        super.a(context);
    }
}
