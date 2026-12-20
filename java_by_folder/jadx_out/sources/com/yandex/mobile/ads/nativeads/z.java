package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.eb;
import com.yandex.mobile.ads.impl.ei;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class z implements y {
    private final w a;
    private final aa b;

    z(Context context, NativeAdLoaderConfiguration nativeAdLoaderConfiguration, aa aaVar) {
        this.b = aaVar;
        ei eiVar = new ei();
        ad adVar = new ad(context, eiVar, this);
        w wVar = new w(context, nativeAdLoaderConfiguration, adVar, eiVar);
        this.a = wVar;
        adVar.a(wVar.s());
    }

    @Override // com.yandex.mobile.ads.nativeads.y
    public final void a() {
        this.b.a(this);
    }

    final void a(eb<alf> ebVar, com.yandex.mobile.ads.impl.ak akVar, com.yandex.mobile.ads.impl.al alVar, AdRequest adRequest) {
        this.a.a(adRequest, ebVar, akVar, alVar);
    }

    final void a(NativeAdLoader.OnLoadListener onLoadListener) {
        this.a.a(onLoadListener);
    }

    final void a(NativeAdLoader.OnImageAdLoadListener onImageAdLoadListener) {
        this.a.a((NativeAdLoader.OnLoadListener) onImageAdLoadListener);
    }

    final void a(NativeAdUnitLoadListener nativeAdUnitLoadListener) {
        this.a.a(nativeAdUnitLoadListener);
    }

    final void a(c cVar) {
        if (cVar != null) {
            this.a.a(cVar.a(), cVar.b(), cVar.c(), cVar.d());
        }
    }

    final void b() {
        this.a.a();
    }
}
