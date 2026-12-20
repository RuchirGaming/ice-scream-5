package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avs {
    private final avj a;
    private final avx b;
    private final awf c;

    public avs(avj avjVar, avl avlVar, avx avxVar) {
        this.a = avjVar;
        this.b = avxVar;
        this.c = new awf(avlVar, avxVar);
    }

    public final avu a(Context context) {
        return new avu(this.a, this.b.a(context), this.c.a(context));
    }
}
