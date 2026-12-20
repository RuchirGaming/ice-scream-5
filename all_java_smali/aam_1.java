package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aam {
    private final Context a;
    private final ar b;
    private final n c;

    aam(Context context, ar arVar, n nVar) {
        this.a = context.getApplicationContext();
        this.b = arVar;
        this.c = nVar;
    }

    final void a() {
        int i = this.a.getResources().getConfiguration().orientation;
        Context context = this.a;
        ar arVar = this.b;
        boolean zA = abx.a(context, arVar);
        boolean zB = abx.b(context, arVar);
        int i2 = 1;
        if (zA == zB) {
            i2 = -1;
        } else if (!zB ? 1 != i : 1 == i) {
            i2 = 0;
        }
        if (-1 != i2) {
            this.c.a(i2);
        }
    }
}
