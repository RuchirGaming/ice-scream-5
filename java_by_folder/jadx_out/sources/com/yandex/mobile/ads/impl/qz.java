package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qz {
    public byte[] a;
    public int b;
    private final int c;
    private boolean d;
    private boolean e;

    public qz(int i) {
        this.c = i;
        byte[] bArr = new byte[131];
        this.a = bArr;
        bArr[2] = 1;
    }

    public final void a() {
        this.d = false;
        this.e = false;
    }

    public final boolean b() {
        return this.e;
    }

    public final void a(int i) {
        xu.b(!this.d);
        boolean z = i == this.c;
        this.d = z;
        if (z) {
            this.b = 3;
            this.e = false;
        }
    }

    public final void a(byte[] bArr, int i, int i2) {
        if (this.d) {
            int i3 = i2 - i;
            byte[] bArr2 = this.a;
            int length = bArr2.length;
            int i4 = this.b;
            if (length < i4 + i3) {
                this.a = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.a, this.b, i3);
            this.b += i3;
        }
    }

    public final boolean b(int i) {
        if (!this.d) {
            return false;
        }
        this.b -= i;
        this.d = false;
        this.e = true;
        return true;
    }
}
