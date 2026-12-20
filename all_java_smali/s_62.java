package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.ahw;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.bh;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.dj;
import com.yandex.mobile.ads.impl.kc;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import com.yandex.mobile.ads.nativeads.w;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class s implements MediatedNativeAdapterListener {
    private final Context a;
    private final aa<alf> b;
    private final bk<MediatedNativeAdapter, MediatedNativeAdapterListener> c;
    private final WeakReference<w> d;
    private final f e;
    private final com.yandex.mobile.ads.nativeads.i f;
    private final g g;
    private final Map<String, Object> h = new HashMap();
    private final Map<String, Object> i = new HashMap();
    private final i j;
    private final h k;
    private boolean l;

    s(aa<alf> aaVar, w wVar, bk<MediatedNativeAdapter, MediatedNativeAdapterListener> bkVar) {
        Context contextP = wVar.p();
        this.a = contextP.getApplicationContext();
        this.b = aaVar;
        this.c = bkVar;
        this.d = new WeakReference<>(wVar);
        this.e = new f();
        this.f = new com.yandex.mobile.ads.nativeads.i(contextP);
        this.j = new i();
        h hVar = new h(contextP);
        this.k = hVar;
        this.g = new g(contextP, this.f, hVar);
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdClicked() {
        this.c.a(this.a, this.h);
        a(this.a, kc.b.CLICK);
        this.e.a();
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdClosed() {
        this.e.b();
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdImpression() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.c.c(this.a, this.h);
        a(this.a, kc.b.IMPRESSION_TRACKING_SUCCESS);
        this.e.c();
    }

    private void a(Context context, kc.b bVar) {
        HashMap map = new HashMap(this.h);
        map.put("event_type", bVar.a());
        map.put("ad_info", this.i);
        this.c.b(context, map);
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdLeftApplication() {
        this.e.d();
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdOpened() {
        this.e.e();
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAppInstallAdLoaded(MediatedNativeAd mediatedNativeAd) {
        a(mediatedNativeAd, NativeAdType.APP_INSTALL);
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onContentAdLoaded(MediatedNativeAd mediatedNativeAd) {
        a(mediatedNativeAd, NativeAdType.CONTENT);
    }

    private void a(final MediatedNativeAd mediatedNativeAd, NativeAdType nativeAdType) {
        final w wVar = this.d.get();
        if (wVar != null) {
            Context contextP = wVar.p();
            this.h.put("native_ad_type", nativeAdType.getValue());
            this.c.d(contextP, this.h);
            this.i.putAll(a(mediatedNativeAd));
            List<MediatedNativeAdImage> listA = i.a(mediatedNativeAd);
            a(listA);
            this.g.a(mediatedNativeAd, nativeAdType, listA, new g.a() { // from class: com.yandex.mobile.ads.mediation.nativeads.s.1
                @Override // com.yandex.mobile.ads.mediation.nativeads.g.a
                public final void a(aa<alf> aaVar) {
                    p pVar = new p(mediatedNativeAd);
                    wVar.a(aaVar, new com.yandex.mobile.ads.nativeads.u(new dj(s.this.b, s.this.c.a()), new e(s.a(s.this)), pVar, new ahw(), new o()), s.d(s.this));
                }
            });
        }
    }

    private void a(List<MediatedNativeAdImage> list) {
        this.f.a(h.a(list));
    }

    private static Map<String, Object> a(MediatedNativeAd mediatedNativeAd) {
        HashMap map = new HashMap();
        map.put("title", mediatedNativeAd.getMediatedNativeAdAssets().getTitle());
        return map;
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdFailedToLoad(AdRequestError adRequestError) {
        w wVar = this.d.get();
        if (wVar != null) {
            this.c.a(wVar.p(), new com.yandex.mobile.ads.impl.u(adRequestError.getCode(), adRequestError.getDescription()), this);
        }
    }

    static /* synthetic */ e.a a(s sVar) {
        return new e.a() { // from class: com.yandex.mobile.ads.mediation.nativeads.s.2
            @Override // com.yandex.mobile.ads.mediation.nativeads.e.a
            public final void a(com.yandex.mobile.ads.nativeads.s sVar2) {
                s.this.e.a(sVar2);
            }
        };
    }

    static /* synthetic */ String d(s sVar) {
        return new bh(sVar.c).a();
    }
}
