package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aos implements aoq<BitmapDrawable> {
    aos() {
    }

    @Override // com.yandex.mobile.ads.impl.aoq
    public final /* synthetic */ boolean a(Drawable drawable, Bitmap bitmap) {
        return bitmap.equals(((BitmapDrawable) drawable).getBitmap());
    }
}
