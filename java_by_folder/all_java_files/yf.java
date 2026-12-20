package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yf {
    private int a;
    private long[] b;

    public yf() {
        this((byte) 0);
    }

    private yf(byte b) {
        this.b = new long[32];
    }

    public final void a(long j) {
        int i = this.a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        jArr2[i2] = j;
    }

    public final long a(int i) {
        if (i < 0 || i >= this.a) {
            throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.a);
        }
        return this.b[i];
    }

    public final int a() {
        return this.a;
    }

    public final long[] b() {
        return Arrays.copyOf(this.b, this.a);
    }
}
