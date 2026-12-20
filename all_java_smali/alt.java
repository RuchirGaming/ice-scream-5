package com.yandex.mobile.ads.impl;

import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alt {
    static String a(String str) {
        return b(str, ImageView.ScaleType.CENTER_INSIDE);
    }

    static String a(String str, ImageView.ScaleType scaleType) {
        return b(str, scaleType);
    }

    private static String b(String str, ImageView.ScaleType scaleType) {
        return "#S" + scaleType.ordinal() + str;
    }
}
