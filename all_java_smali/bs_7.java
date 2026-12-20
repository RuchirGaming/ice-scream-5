package com.google.android.play.core.assetpacks;

import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class bs extends cr {
    final int a;
    final long b;
    final String c;
    final int d;
    final int e;
    final int f;
    final long g;
    final int h;
    final InputStream i;

    bs(int i, String str, int i2, long j, String str2, int i3, int i4, int i5, long j2, int i6, InputStream inputStream) {
        super(i, str);
        this.a = i2;
        this.b = j;
        this.c = str2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = j2;
        this.h = i6;
        this.i = inputStream;
    }

    final boolean a() {
        return this.e + 1 == this.f;
    }
}
