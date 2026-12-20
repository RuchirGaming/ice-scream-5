package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Vv {
    private final Ij a;
    private long b;

    Vv(Ij ij) {
        this.a = ij;
        this.b = ij.b(-1L);
    }

    long a() {
        Ij ij = this.a;
        long j = this.b + 1;
        this.b = j;
        ij.f(j);
        return this.b;
    }
}
