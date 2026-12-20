package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awf {
    private final avl a;
    private final avx b;

    public awf(avl avlVar, avx avxVar) {
        this.a = avlVar;
        this.b = avxVar;
    }

    public final awb a(Context context) {
        return new awb(this.a, this.b.b(context));
    }
}
