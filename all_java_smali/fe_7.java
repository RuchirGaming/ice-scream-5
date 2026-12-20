package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fe {
    public static int a(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }
}
