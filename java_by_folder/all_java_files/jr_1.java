package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class jr {
    private static final Object a = new Object();
    private static volatile jp b;

    public static jl a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new jp(context, "com.google.android.gms.location.LocationServices");
                }
            }
        }
        return b;
    }
}
