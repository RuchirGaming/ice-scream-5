package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iy {
    private final Context a;
    private final km b = new km();
    private final in c = new in();

    public iy(Context context) {
        this.a = context.getApplicationContext();
    }

    public final im a() {
        try {
            Class<?> clsA = km.a("com.google.android.gms.ads.identifier.AdvertisingIdClient");
            if (clsA == null) {
                return null;
            }
            Object objA = km.a(clsA, "getAdvertisingIdInfo", this.a);
            return in.a((String) km.a(objA, "getId", new Object[0]), (Boolean) km.a(objA, "isLimitAdTrackingEnabled", new Object[0]));
        } catch (Throwable unused) {
            return null;
        }
    }
}
