package com.yandex.mobile.ads.impl;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aor {
    public static aoq a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return new aos();
        }
        return new aov();
    }
}
