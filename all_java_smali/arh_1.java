package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class arh implements arq {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public arh() {
        this(2500, 1, 1.0f);
    }

    public arh(int i, int i2, float f) {
        this.a = i;
        this.c = i2;
        this.d = f;
    }

    @Override // com.yandex.mobile.ads.impl.arq
    public final int a() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.arq
    public final int b() {
        return this.b;
    }

    @Override // com.yandex.mobile.ads.impl.arq
    public final void a(arz arzVar) throws arz {
        int i = this.b + 1;
        this.b = i;
        int i2 = this.a;
        this.a = (int) (i2 + (i2 * this.d));
        if (!(i <= this.c)) {
            throw arzVar;
        }
    }
}
