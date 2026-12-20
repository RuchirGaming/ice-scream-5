package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import android.os.Build;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aft implements avl {
    private final com.yandex.mobile.ads.instream.view.b a;

    public aft(com.yandex.mobile.ads.instream.view.b bVar) {
        this.a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    @Override // com.yandex.mobile.ads.impl.avl
    public final boolean a() {
        boolean z;
        int i;
        int width;
        int height;
        com.yandex.mobile.ads.instream.view.a aVarB = this.a.b();
        InstreamAdView instreamAdViewA = aVarB != null ? aVarB.a() : null;
        if (instreamAdViewA != null) {
            if (instreamAdViewA.isShown()) {
                if (Build.VERSION.SDK_INT < 11 || instreamAdViewA.getAlpha() != 0.0f) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            if (!z) {
                if (instreamAdViewA == null || !instreamAdViewA.isShown()) {
                    i = 0;
                } else {
                    Rect rect = new Rect();
                    if (instreamAdViewA.getGlobalVisibleRect(rect)) {
                        int iWidth = rect.width();
                        int iHeight = rect.height();
                        if (instreamAdViewA.getLayoutParams().width > 0) {
                            width = instreamAdViewA.getLayoutParams().width;
                        } else {
                            width = instreamAdViewA.getWidth();
                        }
                        if (instreamAdViewA.getLayoutParams().height > 0) {
                            height = instreamAdViewA.getLayoutParams().height;
                        } else {
                            height = instreamAdViewA.getHeight();
                        }
                        i = ((iWidth * iHeight) * 100) / (height * width);
                    } else {
                        i = 0;
                    }
                }
                if (i >= 50) {
                    return true;
                }
            }
        }
        return false;
    }
}
