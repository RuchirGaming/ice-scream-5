package com.bytedance.sdk.openadsdk.core.a;

import android.os.Looper;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTBannerAd;
import com.bytedance.sdk.openadsdk.core.k;

/* JADX INFO: compiled from: BannerAdListenerAdapter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a implements TTAdNative.BannerAdListener {
    TTAdNative.BannerAdListener a;

    public a(TTAdNative.BannerAdListener bannerAdListener) {
        this.a = bannerAdListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener, com.bytedance.sdk.openadsdk.a.b
    public void onError(final int i, final String str) {
        if (this.a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.a.onError(i, str);
        } else {
            k.c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a.onError(i, str);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.BannerAdListener
    public void onBannerAdLoad(final TTBannerAd tTBannerAd) {
        if (this.a == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.a.onBannerAdLoad(tTBannerAd);
        } else {
            k.c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a.onBannerAdLoad(tTBannerAd);
                }
            });
        }
    }
}
