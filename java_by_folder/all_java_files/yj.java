package com.yandex.mobile.ads.impl;

import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yj {
    public byte[] a;
    private int b;
    private int c;
    private int d;

    public yj() {
        this.a = yw.f;
    }

    public yj(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public yj(byte[] bArr, int i) {
        this.a = bArr;
        this.d = i;
    }

    public final void a(byte[] bArr) {
        a(bArr, bArr.length);
    }

    public final void a(byte[] bArr, int i) {
        this.a = bArr;
        this.b = 0;
        this.c = 0;
        this.d = i;
    }

    public final int a() {
        return ((this.d - this.b) * 8) - this.c;
    }

    public final int b() {
        return (this.b * 8) + this.c;
    }

    public final int c() {
        xu.b(this.c == 0);
        return this.b;
    }

    public final void a(int i) {
        int i2 = i / 8;
        this.b = i2;
        this.c = i - (i2 * 8);
        g();
    }

    public final void d() {
        int i = this.c + 1;
        this.c = i;
        if (i == 8) {
            this.c = 0;
            this.b++;
        }
        g();
    }

    public final void b(int i) {
        int i2 = i / 8;
        int i3 = this.b + i2;
        this.b = i3;
        int i4 = this.c + (i - (i2 * 8));
        this.c = i4;
        if (i4 > 7) {
            this.b = i3 + 1;
            this.c = i4 - 8;
        }
        g();
    }

    public final boolean e() {
        boolean z = (this.a[this.b] & (128 >> this.c)) != 0;
        d();
        return z;
    }

    public final int c(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.c += i;
        int i3 = 0;
        while (true) {
            i2 = this.c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.c = i4;
            byte[] bArr = this.a;
            int i5 = this.b;
            this.b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.a;
        int i6 = this.b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.c = 0;
            this.b = i6 + 1;
        }
        g();
        return i7;
    }

    public final void b(byte[] bArr, int i) {
        int i2 = (i >> 3) + 0;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.a;
            int i4 = this.b;
            int i5 = i4 + 1;
            this.b = i5;
            byte b = bArr2[i4];
            int i6 = this.c;
            bArr[i3] = (byte) (b << i6);
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | bArr[i3]);
        }
        int i7 = i & 7;
        if (i7 == 0) {
            return;
        }
        bArr[i2] = (byte) (bArr[i2] & (255 >> i7));
        int i8 = this.c;
        if (i8 + i7 > 8) {
            int i9 = bArr[i2];
            byte[] bArr3 = this.a;
            int i10 = this.b;
            this.b = i10 + 1;
            bArr[i2] = (byte) (i9 | ((bArr3[i10] & 255) << i8));
            this.c = i8 - 8;
        }
        int i11 = this.c + i7;
        this.c = i11;
        byte[] bArr4 = this.a;
        int i12 = this.b;
        bArr[i2] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i7))) | bArr[i2]);
        if (i11 == 8) {
            this.c = 0;
            this.b = i12 + 1;
        }
        g();
    }

    public final void f() {
        if (this.c == 0) {
            return;
        }
        this.c = 0;
        this.b++;
        g();
    }

    public final void c(byte[] bArr, int i) {
        xu.b(this.c == 0);
        System.arraycopy(this.a, this.b, bArr, 0, i);
        this.b += i;
        g();
    }

    public final void d(int i) {
        xu.b(this.c == 0);
        this.b += i;
        g();
    }

    public final void e(int i) {
        int i2 = i & 16383;
        int iMin = Math.min(8 - this.c, 14);
        int i3 = this.c;
        int i4 = (8 - i3) - iMin;
        int i5 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.a;
        int i6 = this.b;
        bArr[i6] = (byte) (i5 & bArr[i6]);
        int i7 = 14 - iMin;
        bArr[i6] = (byte) (((i2 >>> i7) << i4) | bArr[i6]);
        int i8 = i6 + 1;
        while (i7 > 8) {
            this.a[i8] = (byte) (i2 >>> (i7 - 8));
            i7 -= 8;
            i8++;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.a;
        bArr2[i8] = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = (byte) (((i2 & ((1 << i7) - 1)) << i9) | bArr2[i8]);
        b(14);
        g();
    }

    private void g() {
        int i;
        int i2 = this.b;
        xu.b(i2 >= 0 && (i2 < (i = this.d) || (i2 == i && this.c == 0)));
    }
}
