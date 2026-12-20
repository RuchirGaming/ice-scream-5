package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aiv {
    private final com.yandex.mobile.ads.nativeads.j a;
    private final aor b = new aor();

    public aiv(com.yandex.mobile.ads.nativeads.j jVar) {
        this.a = jVar;
    }

    public final boolean a(Drawable drawable, ala alaVar) {
        Bitmap bitmapA = this.a.a(alaVar);
        if (drawable == null || bitmapA == null) {
            return false;
        }
        return aor.a(drawable).a(drawable, bitmapA);
    }
}
