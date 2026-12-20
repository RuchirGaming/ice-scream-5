package com.bytedance.sdk.openadsdk.core.a;

import android.os.Looper;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTInteractionAd;
import com.bytedance.sdk.openadsdk.core.k;

/* JADX INFO: compiled from: InteractionAdListenerAdapter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class e implements TTAdNative.InteractionAdListener {
    TTAdNative.InteractionAdListener a;

    public e(TTAdNative.InteractionAdListener interactionAdListener) {
        this.a = interactionAdListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.InteractionAdListener, com.bytedance.sdk.openadsdk.a.b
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
            k.c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.a.onError(i, str);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.InteractionAdListener
    public void onInteractionAdLoad(final TTInteractionAd tTInteractionAd) {
        if (this.a == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.a.onInteractionAdLoad(tTInteractionAd);
        } else {
            k.c().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.a.e.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.a.onInteractionAdLoad(tTInteractionAd);
                }
            });
        }
    }
}
