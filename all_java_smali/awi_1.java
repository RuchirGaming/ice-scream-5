package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class awi {
    private final Context a;
    private final hy b = new hy();

    awi(Context context) {
        this.a = context.getApplicationContext();
    }

    final awj a() {
        if (hx.TV.equals(this.b.a(this.a))) {
            return new awj(1920, 1080, 6800);
        }
        return new awj(854, 480, 1000);
    }
}
