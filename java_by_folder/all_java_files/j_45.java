package com.fyber.inneractive.sdk.player.c.a;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class j {
    final int a;
    final int b;
    short[] c;
    short[] d;
    int g;
    int h;
    int i;
    int j;
    private final int k;
    private final int l;
    private final int m;
    private final short[] n;
    private int o;
    private int p;
    private int q;
    private short[] r;
    private int v;
    private int w;
    private int x;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    float e = 1.0f;
    float f = 1.0f;

    public j(int i, int i2) {
        this.k = i;
        this.a = i2;
        this.l = i / 400;
        int i3 = i / 65;
        this.m = i3;
        int i4 = i3 * 2;
        this.b = i4;
        this.n = new short[i4];
        this.o = i4;
        this.c = new short[i4 * i2];
        this.p = i4;
        this.d = new short[i4 * i2];
        this.q = i4;
        this.r = new short[i4 * i2];
    }

    private void b(int i) {
        int i2 = this.h + i;
        int i3 = this.p;
        if (i2 > i3) {
            int i4 = i3 + (i3 / 2) + i;
            this.p = i4;
            this.d = Arrays.copyOf(this.d, i4 * this.a);
        }
    }

    final void a(int i) {
        int i2 = this.g + i;
        int i3 = this.o;
        if (i2 > i3) {
            int i4 = i3 + (i3 / 2) + i;
            this.o = i4;
            this.c = Arrays.copyOf(this.c, i4 * this.a);
        }
    }

    private void a(short[] sArr, int i, int i2) {
        b(i2);
        int i3 = this.a;
        System.arraycopy(sArr, i * i3, this.d, this.h * i3, i3 * i2);
        this.h += i2;
    }

    private void b(short[] sArr, int i, int i2) {
        int i3 = this.b / i2;
        int i4 = this.a;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.n[i7] = (short) (i8 / i5);
        }
    }

    private int a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.a;
        int i5 = 1;
        int i6 = 255;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                short s = sArr[i4 + i10];
                short s2 = sArr[i4 + i2 + i10];
                i9 += s >= s2 ? s - s2 : s2 - s;
            }
            if (i9 * i7 < i5 * i2) {
                i7 = i2;
                i5 = i9;
            }
            if (i9 * i6 > i8 * i2) {
                i6 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.w = i5 / i7;
        this.x = i8 / i6;
        return i7;
    }

    final void a() {
        int iA;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.h;
        float f = this.e / this.f;
        double d = f;
        int i7 = 1;
        if (d <= 1.00001d && d >= 0.99999d) {
            a(this.c, 0, this.g);
            this.g = 0;
        } else {
            int i8 = this.g;
            if (i8 >= this.b) {
                int i9 = 0;
                while (true) {
                    int i10 = this.j;
                    if (i10 <= 0) {
                        short[] sArr = this.c;
                        int i11 = this.k;
                        int i12 = i11 > 4000 ? i11 / 4000 : 1;
                        if (this.a == i7 && i12 == i7) {
                            iA = a(sArr, i9, this.l, this.m);
                        } else {
                            b(sArr, i9, i12);
                            int iA2 = a(this.n, 0, this.l / i12, this.m / i12);
                            if (i12 != i7) {
                                int i13 = iA2 * i12;
                                int i14 = i12 * 4;
                                int i15 = i13 - i14;
                                int i16 = i13 + i14;
                                int i17 = this.l;
                                if (i15 < i17) {
                                    i15 = i17;
                                }
                                int i18 = this.m;
                                if (i16 > i18) {
                                    i16 = i18;
                                }
                                if (this.a == i7) {
                                    iA = a(sArr, i9, i15, i16);
                                } else {
                                    b(sArr, i9, i7);
                                    iA = a(this.n, 0, i15, i16);
                                }
                            } else {
                                iA = iA2;
                            }
                        }
                        int i19 = this.w;
                        int i20 = i19 != 0 && this.u != 0 && this.x <= i19 * 3 && i19 * 2 > this.v * 3 ? this.u : iA;
                        this.v = this.w;
                        this.u = iA;
                        if (d > 1.0d) {
                            short[] sArr2 = this.c;
                            if (f >= 2.0f) {
                                i2 = (int) (i20 / (f - 1.0f));
                            } else {
                                this.j = (int) ((i20 * (2.0f - f)) / (f - 1.0f));
                                i2 = i20;
                            }
                            b(i2);
                            int i21 = i2;
                            a(i2, this.a, this.d, this.h, sArr2, i9, sArr2, i9 + i20);
                            this.h += i21;
                            i9 += i20 + i21;
                        } else {
                            int i22 = i20;
                            short[] sArr3 = this.c;
                            if (f < 0.5f) {
                                i = (int) ((i22 * f) / (1.0f - f));
                            } else {
                                this.j = (int) ((i22 * ((2.0f * f) - 1.0f)) / (1.0f - f));
                                i = i22;
                            }
                            int i23 = i22 + i;
                            b(i23);
                            int i24 = this.a;
                            System.arraycopy(sArr3, i9 * i24, this.d, this.h * i24, i24 * i22);
                            a(i, this.a, this.d, this.h + i22, sArr3, i22 + i9, sArr3, i9);
                            this.h += i23;
                            i9 += i;
                        }
                    } else {
                        int iMin = Math.min(this.b, i10);
                        a(this.c, i9, iMin);
                        this.j -= iMin;
                        i9 += iMin;
                    }
                    if (this.b + i9 > i8) {
                        break;
                    } else {
                        i7 = 1;
                    }
                }
                int i25 = this.g - i9;
                short[] sArr4 = this.c;
                int i26 = this.a;
                System.arraycopy(sArr4, i9 * i26, sArr4, 0, i26 * i25);
                this.g = i25;
            }
        }
        float f2 = this.f;
        if (f2 == 1.0f || this.h == i6) {
            return;
        }
        int i27 = this.k;
        int i28 = (int) (i27 / f2);
        while (true) {
            if (i28 <= 16384 && i27 <= 16384) {
                break;
            }
            i28 /= 2;
            i27 /= 2;
        }
        int i29 = this.h - i6;
        int i30 = this.i + i29;
        int i31 = this.q;
        if (i30 > i31) {
            int i32 = i31 + (i31 / 2) + i29;
            this.q = i32;
            this.r = Arrays.copyOf(this.r, i32 * this.a);
        }
        short[] sArr5 = this.d;
        int i33 = this.a;
        System.arraycopy(sArr5, i6 * i33, this.r, this.i * i33, i33 * i29);
        this.h = i6;
        this.i += i29;
        int i34 = 0;
        while (true) {
            i3 = this.i;
            if (i34 >= i3 - 1) {
                break;
            }
            while (true) {
                i4 = this.s;
                int i35 = (i4 + 1) * i28;
                i5 = this.t;
                if (i35 <= i5 * i27) {
                    break;
                }
                b(1);
                int i36 = 0;
                while (true) {
                    int i37 = this.a;
                    if (i36 < i37) {
                        short[] sArr6 = this.d;
                        int i38 = (this.h * i37) + i36;
                        short[] sArr7 = this.r;
                        int i39 = (i34 * i37) + i36;
                        short s = sArr7[i39];
                        short s2 = sArr7[i39 + i37];
                        int i40 = this.t * i27;
                        int i41 = this.s;
                        int i42 = i41 * i28;
                        int i43 = (i41 + 1) * i28;
                        int i44 = i43 - i40;
                        int i45 = i43 - i42;
                        sArr6[i38] = (short) (((s * i44) + ((i45 - i44) * s2)) / i45);
                        i36++;
                    }
                }
                this.t++;
                this.h++;
            }
            int i46 = i4 + 1;
            this.s = i46;
            if (i46 == i27) {
                this.s = 0;
                com.fyber.inneractive.sdk.player.c.k.a.b(i5 == i28);
                this.t = 0;
            }
            i34++;
        }
        int i47 = i3 - 1;
        if (i47 != 0) {
            short[] sArr8 = this.r;
            int i48 = this.a;
            System.arraycopy(sArr8, i47 * i48, sArr8, 0, (i3 - i47) * i48);
            this.i -= i47;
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
