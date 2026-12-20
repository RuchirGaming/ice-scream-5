package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class abu implements Runnable {
    private final int a;
    private final String b;
    private final abs c;

    abu(int i, String str, abs absVar) {
        this.a = i;
        this.b = str;
        this.c = absVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b(this.a, this.b);
    }
}
