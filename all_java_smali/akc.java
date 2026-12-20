package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akc {
    private final com.yandex.mobile.ads.nativeads.bk a;
    private final int b;

    akc(com.yandex.mobile.ads.nativeads.bk bkVar, int i) {
        this.a = bkVar;
        this.b = i;
    }

    public final as a(Context context) {
        return this.a.a(context, this.b);
    }
}
