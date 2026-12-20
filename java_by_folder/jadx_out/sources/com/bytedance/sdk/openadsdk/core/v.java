package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TTAdNativeImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class v implements TTAdNative {
    private final o a = n.f();
    private final Context b;

    public v(Context context) {
        this.b = context;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadFeedAd(final AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.c cVar = new com.bytedance.sdk.openadsdk.core.a.c(feedAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.core.v.1
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(cVar)) {
                    return;
                }
                v.this.c(adSlot);
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, TTAdNative.FeedAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, cVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "feed component maybe not exist, pls check1", th);
                }
            }
        }, cVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadDrawFeedAd(final AdSlot adSlot, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.b bVar = new com.bytedance.sdk.openadsdk.core.a.b(drawFeedAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadDrawFeedAd") { // from class: com.bytedance.sdk.openadsdk.core.v.6
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(bVar)) {
                    return;
                }
                v.this.a(adSlot);
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadDraw", Context.class, AdSlot.class, TTAdNative.DrawFeedAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, bVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "feed component maybe not exist, pls check2", th);
                }
            }
        }, bVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadNativeAd(final AdSlot adSlot, TTAdNative.NativeAdListener nativeAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.f fVar = new com.bytedance.sdk.openadsdk.core.a.f(nativeAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadNativeAd") { // from class: com.bytedance.sdk.openadsdk.core.v.7
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(fVar)) {
                    return;
                }
                v.this.b(adSlot);
                o oVar = v.this.a;
                AdSlot adSlot2 = adSlot;
                oVar.a(adSlot2, null, adSlot2.getNativeAdType(), new o.a() { // from class: com.bytedance.sdk.openadsdk.core.v.7.1
                    @Override // com.bytedance.sdk.openadsdk.core.o.a
                    public void a(int i, String str) {
                        fVar.onError(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.o.a
                    public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                        if (aVar.b() != null && !aVar.b().isEmpty()) {
                            List<com.bytedance.sdk.openadsdk.core.e.i> listB = aVar.b();
                            ArrayList arrayList = new ArrayList(listB.size());
                            for (com.bytedance.sdk.openadsdk.core.e.i iVar : listB) {
                                if (iVar.af()) {
                                    arrayList.add(new com.bytedance.sdk.openadsdk.core.f.a(v.this.b, iVar, adSlot.getNativeAdType()) { // from class: com.bytedance.sdk.openadsdk.core.v.7.1.1
                                    });
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                fVar.onNativeAdLoad(arrayList);
                                return;
                            } else {
                                fVar.onError(-4, f.a(-4));
                                return;
                            }
                        }
                        fVar.onError(-3, f.a(-3));
                    }
                });
            }
        }, fVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadBannerAd(final AdSlot adSlot, TTAdNative.BannerAdListener bannerAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.a aVar = new com.bytedance.sdk.openadsdk.core.a.a(bannerAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadBannerAd") { // from class: com.bytedance.sdk.openadsdk.core.v.8
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(aVar)) {
                    return;
                }
                v.this.c(adSlot);
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC1Proxy", "load", Context.class, AdSlot.class, TTAdNative.BannerAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, aVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "banner component maybe not exist, pls check", th);
                }
            }
        }, aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadInteractionAd(final AdSlot adSlot, TTAdNative.InteractionAdListener interactionAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.e eVar = new com.bytedance.sdk.openadsdk.core.a.e(interactionAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadInteractionAd") { // from class: com.bytedance.sdk.openadsdk.core.v.9
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(eVar)) {
                    return;
                }
                v.this.c(adSlot);
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC4Proxy", "load", Context.class, AdSlot.class, TTAdNative.InteractionAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, eVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "interaction component maybe not exist, pls check", th);
                }
            }
        }, eVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadSplashAd(final AdSlot adSlot, TTAdNative.SplashAdListener splashAdListener, final int i) {
        final com.bytedance.sdk.openadsdk.core.a.i iVar = new com.bytedance.sdk.openadsdk.core.a.i(splashAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.core.v.10
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(iVar)) {
                    return;
                }
                v.this.c(adSlot);
                int i2 = i;
                int iD = n.h().d(adSlot.getCodeId());
                if (iD != -1) {
                    i2 = iD;
                }
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, TTAdNative.SplashAdListener.class, Integer.TYPE);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, iVar, Integer.valueOf(i2));
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "splash component maybe not exist, pls check1", th);
                }
            }
        }, iVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadSplashAd(final AdSlot adSlot, TTAdNative.SplashAdListener splashAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.i iVar = new com.bytedance.sdk.openadsdk.core.a.i(splashAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.core.v.11
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(iVar)) {
                    return;
                }
                v.this.c(adSlot);
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, TTAdNative.SplashAdListener.class, Integer.TYPE);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, iVar, 0);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "splash component maybe not exist, pls check2", th);
                }
            }
        }, iVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadRewardVideoAd(final AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.h hVar = new com.bytedance.sdk.openadsdk.core.a.h(rewardVideoAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.core.v.12
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(hVar)) {
                    return;
                }
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, TTAdNative.RewardVideoAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, hVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "reward component maybe not exist, pls check1", th);
                }
            }
        }, hVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadFullScreenVideoAd(final AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.d dVar = new com.bytedance.sdk.openadsdk.core.a.d(fullScreenVideoAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadFullScreenVideoAd") { // from class: com.bytedance.sdk.openadsdk.core.v.13
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(dVar)) {
                    return;
                }
                try {
                    Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, TTAdNative.FullScreenVideoAdListener.class);
                    if (methodA != null) {
                        methodA.invoke(null, v.this.b, adSlot, dVar);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.q.b("TTAdNativeImpl", "reward component maybe not exist, pls check2", th);
                }
            }
        }, dVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadNativeExpressAd(final AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.g gVar = new com.bytedance.sdk.openadsdk.core.a.g(nativeExpressAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadNativeExpressAd") { // from class: com.bytedance.sdk.openadsdk.core.v.2
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(gVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.nativeexpress.b.a(v.this.b).a(adSlot, 5, gVar, 5000);
            }
        }, gVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadExpressDrawFeedAd(final AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.g gVar = new com.bytedance.sdk.openadsdk.core.a.g(nativeExpressAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadExpressDrawFeedAd") { // from class: com.bytedance.sdk.openadsdk.core.v.3
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(gVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.nativeexpress.b.a(v.this.b).a(adSlot, 9, gVar, 5000);
            }
        }, gVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadBannerExpressAd(final AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.g gVar = new com.bytedance.sdk.openadsdk.core.a.g(nativeExpressAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.core.v.4
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(gVar)) {
                    return;
                }
                adSlot.setNativeAdType(1);
                com.bytedance.sdk.openadsdk.core.nativeexpress.b.a(v.this.b).a(adSlot, 1, gVar, 5000);
            }
        }, gVar);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative
    public void loadInteractionExpressAd(final AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        final com.bytedance.sdk.openadsdk.core.a.g gVar = new com.bytedance.sdk.openadsdk.core.a.g(nativeExpressAdListener);
        a(new com.bytedance.sdk.openadsdk.l.g("loadInteractionExpressAd") { // from class: com.bytedance.sdk.openadsdk.core.v.5
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.a(gVar)) {
                    return;
                }
                adSlot.setNativeAdType(2);
                com.bytedance.sdk.openadsdk.core.nativeexpress.b.a(v.this.b).a(adSlot, 2, gVar, 5000);
            }
        }, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.utils.v.a(adSlot.getImgAcceptedWidth() > 0, "Image material size must be set");
        com.bytedance.sdk.openadsdk.utils.v.a(adSlot.getImgAcceptedHeight() > 0, "Image material size must be set");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AdSlot adSlot) {
        a(adSlot);
        com.bytedance.sdk.openadsdk.utils.v.a(adSlot.getNativeAdType() > 0, "Must set the type of requesting native ads, currently supports TYPE_BANNER and TYPE_INTERACTION_AD");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AdSlot adSlot) {
        a(adSlot);
        com.bytedance.sdk.openadsdk.utils.v.a(adSlot.getNativeAdType() == 0, "Request the type of non-native ad, please do not call the setNativeAdType() method");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.bytedance.sdk.openadsdk.a.b bVar) {
        if (com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar.onError(1000, "The ad request switch is turned off, please contact the pangolin administrator.");
        return true;
    }

    private void a(com.bytedance.sdk.openadsdk.l.g gVar, com.bytedance.sdk.openadsdk.a.b bVar) {
        if (!k.c) {
            com.bytedance.sdk.openadsdk.utils.q.e("TTAdNativeImpl", "please exec TTAdSdk.init before load ad");
            if (bVar != null) {
                bVar.onError(10000, "Please exec TTAdSdk.init before load ad");
                return;
            }
            return;
        }
        k.b().post(gVar);
    }
}
