package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.ds;
import com.yandex.mobile.ads.impl.ei;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ad {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private final ds c;
    private final y d;
    private NativeAdLoader.OnLoadListener e;
    private NativeAdUnitLoadListener f;

    ad(Context context, ei eiVar, y yVar) {
        this.d = yVar;
        this.c = new ds(context, eiVar);
    }

    public final void a(hg hgVar) {
        this.c.a(hgVar);
    }

    public final void a(kc.a aVar) {
        this.c.a(aVar);
    }

    public final void a(NativeAdLoader.OnLoadListener onLoadListener) {
        synchronized (this.a) {
            this.e = onLoadListener;
        }
    }

    public final void a(NativeAdUnitLoadListener nativeAdUnitLoadListener) {
        synchronized (this.a) {
            this.f = nativeAdUnitLoadListener;
        }
    }

    final void a() {
        this.b.removeCallbacksAndMessages(null);
    }

    public final void a(com.yandex.mobile.ads.impl.u uVar) {
        b(uVar);
    }

    public final void a(final NativeGenericAd nativeGenericAd) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.nativeads.ad.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ad.this.a) {
                    if (ad.this.e != null) {
                        if (nativeGenericAd instanceof NativeContentAd) {
                            ad.this.c.a();
                            ad.this.e.onContentAdLoaded((NativeContentAd) nativeGenericAd);
                        } else if (nativeGenericAd instanceof NativeAppInstallAd) {
                            ad.this.c.a();
                            ad.this.e.onAppInstallAdLoaded((NativeAppInstallAd) nativeGenericAd);
                        } else if (nativeGenericAd instanceof NativeImageAd) {
                            ad.this.c.a();
                            ad.this.e.onImageAdLoaded((NativeImageAd) nativeGenericAd);
                        } else if (!(nativeGenericAd instanceof bj) || !(ad.this.e instanceof bo)) {
                            ad.this.b(com.yandex.mobile.ads.impl.y.a);
                        } else {
                            ad.this.c.a();
                        }
                    }
                    ad.this.d.a();
                }
            }
        });
    }

    public final void a(final NativeAdUnit nativeAdUnit) {
        this.c.a();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.nativeads.ad.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ad.this.a) {
                    if (ad.this.f != null) {
                        ad.this.f.onNativeAdUnitLoaded(nativeAdUnit);
                    }
                    ad.this.d.a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.yandex.mobile.ads.impl.u uVar) {
        this.c.a(uVar);
        final AdRequestError adRequestError = new AdRequestError(uVar.a(), uVar.b());
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.nativeads.ad.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ad.this.a) {
                    if (ad.this.e != null) {
                        ad.this.e.onAdFailedToLoad(adRequestError);
                    }
                    if (ad.this.f != null) {
                        ad.this.f.onNativeAdUnitFailedToLoad(adRequestError);
                    }
                    ad.this.d.a();
                }
            }
        });
    }
}
