package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adx {
    private final a a;
    private final float b;

    public enum a {
        MILLISECONDS,
        PERCENTS,
        POSITION
    }

    public adx(a aVar, float f) {
        this.a = aVar;
        this.b = f;
    }

    public final a a() {
        return this.a;
    }

    public final float b() {
        return this.b;
    }
}
