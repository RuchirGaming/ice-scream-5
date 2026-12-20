package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ad {
    private final float a;

    public ad(float f) {
        this.a = f == 0.0f ? 1.7777778f : f;
    }

    public final int a(int i) {
        return Math.round(i * this.a);
    }

    public final int b(int i) {
        return Math.round(i / this.a);
    }
}
