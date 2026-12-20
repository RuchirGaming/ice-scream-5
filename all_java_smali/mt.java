package com.yandex.mobile.ads.impl;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class mt {
    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public mt(int i, int i2, float f, float f2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        int i5 = i4 * 2;
        this.h = i5;
        this.i = new short[i5];
        this.j = new short[i5 * i2];
        this.l = new short[i5 * i2];
        this.n = new short[i5 * i2];
    }

    public final void a(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.b;
        int i2 = iRemaining / i;
        short[] sArrA = a(this.j, this.k, i2);
        this.j = sArrA;
        shortBuffer.get(sArrA, this.k * this.b, ((i * i2) * 2) / 2);
        this.k += i2;
        d();
    }

    public final void b(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.b, this.m);
        shortBuffer.put(this.l, 0, this.b * iMin);
        int i = this.m - iMin;
        this.m = i;
        short[] sArr = this.l;
        int i2 = this.b;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    public final void a() {
        int i;
        int i2 = this.k;
        float f = this.c;
        float f2 = this.d;
        int i3 = this.m + ((int) ((((i2 / (f / f2)) + this.o) / (this.e * f2)) + 0.5f));
        this.j = a(this.j, i2, (this.h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.h;
            int i5 = this.b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.k += i * 2;
        d();
        if (this.m > i3) {
            this.m = i3;
        }
        this.k = 0;
        this.r = 0;
        this.o = 0;
    }

    public final void b() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
    }

    public final int c() {
        return this.m * this.b * 2;
    }

    private short[] a(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private void b(short[] sArr, int i, int i2) {
        short[] sArrA = a(this.l, this.m, i2);
        this.l = sArrA;
        int i3 = this.b;
        System.arraycopy(sArr, i * i3, sArrA, this.m * i3, i3 * i2);
        this.m += i2;
    }

    private void c(short[] sArr, int i, int i2) {
        int i3 = this.h / i2;
        int i4 = this.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.i[i7] = (short) (i8 / i5);
        }
    }

    private int a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.b;
        int i5 = 1;
        int i6 = 255;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i5 * i2) {
                i7 = i2;
                i5 = iAbs;
            }
            if (iAbs * i6 > i8 * i2) {
                i6 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.u = i5 / i7;
        this.v = i8 / i6;
        return i7;
    }

    private void a(float f, int i) {
        int i2;
        int i3;
        int i4;
        if (this.m == i) {
            return;
        }
        int i5 = this.a;
        int i6 = (int) (i5 / f);
        while (true) {
            if (i6 <= 16384 && i5 <= 16384) {
                break;
            }
            i6 /= 2;
            i5 /= 2;
        }
        int i7 = this.m - i;
        short[] sArrA = a(this.n, this.o, i7);
        this.n = sArrA;
        short[] sArr = this.l;
        int i8 = this.b;
        System.arraycopy(sArr, i * i8, sArrA, this.o * i8, i8 * i7);
        this.m = i;
        this.o += i7;
        int i9 = 0;
        while (true) {
            i2 = this.o;
            if (i9 >= i2 - 1) {
                break;
            }
            while (true) {
                i3 = this.p;
                int i10 = (i3 + 1) * i6;
                i4 = this.q;
                if (i10 <= i4 * i5) {
                    break;
                }
                this.l = a(this.l, this.m, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.b;
                    if (i11 < i12) {
                        short[] sArr2 = this.l;
                        int i13 = (this.m * i12) + i11;
                        short[] sArr3 = this.n;
                        int i14 = (i9 * i12) + i11;
                        short s = sArr3[i14];
                        short s2 = sArr3[i14 + i12];
                        int i15 = this.q * i5;
                        int i16 = this.p;
                        int i17 = i16 * i6;
                        int i18 = (i16 + 1) * i6;
                        int i19 = i18 - i15;
                        int i20 = i18 - i17;
                        sArr2[i13] = (short) (((s * i19) + ((i20 - i19) * s2)) / i20);
                        i11++;
                    }
                }
                this.q++;
                this.m++;
            }
            int i21 = i3 + 1;
            this.p = i21;
            if (i21 == i5) {
                this.p = 0;
                xu.b(i4 == i6);
                this.q = 0;
            }
            i9++;
        }
        int i22 = i2 - 1;
        if (i22 != 0) {
            short[] sArr4 = this.n;
            int i23 = this.b;
            System.arraycopy(sArr4, i22 * i23, sArr4, 0, (i2 - i22) * i23);
            this.o -= i22;
        }
    }

    private void a(float f) {
        int iA;
        int i;
        int i2;
        int i3 = this.k;
        if (i3 < this.h) {
            return;
        }
        int i4 = 0;
        do {
            int i5 = this.r;
            if (i5 <= 0) {
                short[] sArr = this.j;
                int i6 = this.a;
                int i7 = i6 > 4000 ? i6 / 4000 : 1;
                if (this.b == 1 && i7 == 1) {
                    iA = a(sArr, i4, this.f, this.g);
                } else {
                    c(sArr, i4, i7);
                    int iA2 = a(this.i, 0, this.f / i7, this.g / i7);
                    if (i7 != 1) {
                        int i8 = iA2 * i7;
                        int i9 = i7 * 4;
                        int i10 = i8 - i9;
                        int i11 = i8 + i9;
                        int i12 = this.f;
                        if (i10 < i12) {
                            i10 = i12;
                        }
                        int i13 = this.g;
                        if (i11 > i13) {
                            i11 = i13;
                        }
                        if (this.b == 1) {
                            iA = a(sArr, i4, i10, i11);
                        } else {
                            c(sArr, i4, 1);
                            iA = a(this.i, 0, i10, i11);
                        }
                    } else {
                        iA = iA2;
                    }
                }
                int i14 = this.u;
                int i15 = i14 != 0 && this.s != 0 && this.v <= i14 * 3 && i14 * 2 > this.t * 3 ? this.s : iA;
                this.t = this.u;
                this.s = iA;
                if (f > 1.0d) {
                    short[] sArr2 = this.j;
                    if (f >= 2.0f) {
                        i2 = (int) (i15 / (f - 1.0f));
                    } else {
                        this.r = (int) ((i15 * (2.0f - f)) / (f - 1.0f));
                        i2 = i15;
                    }
                    short[] sArrA = a(this.l, this.m, i2);
                    this.l = sArrA;
                    a(i2, this.b, sArrA, this.m, sArr2, i4, sArr2, i4 + i15);
                    this.m += i2;
                    i4 += i15 + i2;
                } else {
                    short[] sArr3 = this.j;
                    if (f < 0.5f) {
                        i = (int) ((i15 * f) / (1.0f - f));
                    } else {
                        this.r = (int) ((i15 * ((2.0f * f) - 1.0f)) / (1.0f - f));
                        i = i15;
                    }
                    int i16 = i15 + i;
                    short[] sArrA2 = a(this.l, this.m, i16);
                    this.l = sArrA2;
                    int i17 = this.b;
                    System.arraycopy(sArr3, i4 * i17, sArrA2, this.m * i17, i17 * i15);
                    a(i, this.b, this.l, this.m + i15, sArr3, i4 + i15, sArr3, i4);
                    this.m += i16;
                    i4 += i;
                }
            } else {
                int iMin = Math.min(this.h, i5);
                b(this.j, i4, iMin);
                this.r -= iMin;
                i4 += iMin;
            }
        } while (this.h + i4 <= i3);
        int i18 = this.k - i4;
        short[] sArr4 = this.j;
        int i19 = this.b;
        System.arraycopy(sArr4, i4 * i19, sArr4, 0, i19 * i18);
        this.k = i18;
    }

    private void d() {
        int i = this.m;
        float f = this.c;
        float f2 = this.d;
        float f3 = f / f2;
        float f4 = this.e * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            a(f3);
        } else {
            b(this.j, 0, this.k);
            this.k = 0;
        }
        if (f4 != 1.0f) {
            a(f4, i);
        }
    }

    private static void a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
