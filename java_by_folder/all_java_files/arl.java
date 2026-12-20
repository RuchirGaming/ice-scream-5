package com.yandex.mobile.ads.impl;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class arl {
    public final int a;
    public final byte[] b;
    public final Map<String, String> c;
    public final boolean d;
    public final long e;

    public arl(int i, byte[] bArr, Map<String, String> map, boolean z, long j) {
        this.a = i;
        this.b = bArr;
        this.c = map;
        this.d = z;
        this.e = j;
    }

    public arl(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }
}
