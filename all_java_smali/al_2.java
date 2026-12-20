package com.yandex.mobile.ads.impl;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum al {
    AD("ad"),
    PROMO(NotificationCompat.CATEGORY_PROMO);

    private final String c;

    al(String str) {
        this.c = str;
    }

    public final String a() {
        return this.c;
    }
}
