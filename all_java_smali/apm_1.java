package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apm implements avq {
    private final String a;
    private final int b;
    private final int c;

    public apm(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    @Override // com.yandex.mobile.ads.impl.avq
    public final String getUrl() {
        return this.a;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }
}
