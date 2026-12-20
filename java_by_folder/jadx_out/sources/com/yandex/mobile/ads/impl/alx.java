package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class alx implements alw.b {
    private final LruCache<String, Bitmap> a;
    private final alt b;

    alx(LruCache<String, Bitmap> lruCache, alt altVar) {
        this.a = lruCache;
        this.b = altVar;
    }

    @Override // com.yandex.mobile.ads.impl.alw.b
    public final Bitmap a(String str) {
        return this.a.get(alt.a(str));
    }

    @Override // com.yandex.mobile.ads.impl.alw.b
    public final void a(String str, Bitmap bitmap) {
        this.a.put(alt.a(str), bitmap);
    }
}
