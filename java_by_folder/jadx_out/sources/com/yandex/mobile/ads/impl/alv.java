package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alv {
    private final int a;

    alv(int i) {
        this.a = i;
    }

    final int a(int i) {
        return i > 0 ? Math.min(i, this.a) : this.a;
    }
}
