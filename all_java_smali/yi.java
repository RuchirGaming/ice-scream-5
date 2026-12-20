package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yi {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final float g;
        public final boolean h;
        public final boolean i;
        public final int j;
        public final int k;
        public final int l;
        public final boolean m;

        public b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = f;
            this.h = z;
            this.i = z2;
            this.j = i7;
            this.k = i8;
            this.l = i9;
            this.m = z3;
        }
    }

    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    public static int a(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                        break;
                    }
                    i3++;
                }
                if (i3 < i) {
                    if (d.length <= i4) {
                        int[] iArr = d;
                        d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    d[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    public static void a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < iPosition) {
                int i4 = byteBuffer.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & Ascii.US) == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        byteBufferDuplicate.position(i - 3);
                        byteBufferDuplicate.limit(iPosition);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    public static boolean a(String str, byte b2) {
        return (MimeTypes.VIDEO_H264.equals(str) && (b2 & Ascii.US) == 6) || (MimeTypes.VIDEO_H265.equals(str) && ((b2 & 126) >> 1) == 39);
    }

    public static int b(byte[] bArr, int i) {
        return bArr[i + 3] & Ascii.US;
    }

    public static int c(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0122  */
    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    public static b a(byte[] bArr, int i, int i2) {
        int iD;
        boolean zB;
        int iD2;
        boolean z;
        boolean zB2;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        yl ylVar = new yl(bArr, i, i2);
        ylVar.a(8);
        int iC = ylVar.c(8);
        int iC2 = ylVar.c(8);
        int iC3 = ylVar.c(8);
        int iD3 = ylVar.d();
        int i7 = 1;
        if (iC == 100 || iC == 110 || iC == 122 || iC == 244 || iC == 44 || iC == 83 || iC == 86 || iC == 118 || iC == 128 || iC == 138) {
            iD = ylVar.d();
            zB = iD == 3 ? ylVar.b() : false;
            ylVar.d();
            ylVar.d();
            ylVar.a();
            if (ylVar.b()) {
                int i8 = iD != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (ylVar.b()) {
                        int i10 = i9 < 6 ? 16 : 64;
                        int iE = 8;
                        int i11 = 8;
                        for (int i12 = 0; i12 < i10; i12++) {
                            if (iE != 0) {
                                iE = ((i11 + ylVar.e()) + 256) % 256;
                            }
                            if (iE != 0) {
                                i11 = iE;
                            }
                        }
                    }
                    i9++;
                }
            }
        } else {
            iD = 1;
            zB = false;
        }
        int iD4 = ylVar.d() + 4;
        int iD5 = ylVar.d();
        if (iD5 == 0) {
            iD2 = ylVar.d() + 4;
        } else {
            if (iD5 == 1) {
                boolean zB3 = ylVar.b();
                ylVar.e();
                ylVar.e();
                long jD = ylVar.d();
                iC = iC;
                for (int i13 = 0; i13 < jD; i13++) {
                    ylVar.d();
                }
                z = zB3;
                iD2 = 0;
            } else {
                iD2 = 0;
            }
            ylVar.d();
            ylVar.a();
            int iD6 = ylVar.d() + 1;
            int iD7 = ylVar.d() + 1;
            zB2 = ylVar.b();
            int i14 = (2 - (zB2 ? 1 : 0)) * iD7;
            if (!zB2) {
                ylVar.a();
            }
            ylVar.a();
            i3 = iD6 * 16;
            i4 = i14 * 16;
            if (ylVar.b()) {
                int iD8 = ylVar.d();
                int iD9 = ylVar.d();
                int iD10 = ylVar.d();
                int iD11 = ylVar.d();
                if (iD == 0) {
                    i6 = 2 - (zB2 ? 1 : 0);
                } else {
                    if (iD == 3) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    i6 = (2 - (zB2 ? 1 : 0)) * (iD == 1 ? 2 : 1);
                    i7 = i5;
                }
                i3 -= (iD8 + iD9) * i7;
                i4 -= (iD10 + iD11) * i6;
            }
            int i15 = i3;
            float f2 = 1.0f;
            if (ylVar.b() || !ylVar.b()) {
                f = 1.0f;
            } else {
                int iC4 = ylVar.c(8);
                if (iC4 == 255) {
                    int iC5 = ylVar.c(16);
                    int iC6 = ylVar.c(16);
                    if (iC5 != 0 && iC6 != 0) {
                        f2 = iC5 / iC6;
                    }
                    f = f2;
                } else {
                    float[] fArr = b;
                    if (iC4 < fArr.length) {
                        f = fArr[iC4];
                    } else {
                        ye.c("NalUnitUtil", "Unexpected aspect_ratio_idc value: ".concat(String.valueOf(iC4)));
                        f = 1.0f;
                    }
                }
            }
            return new b(iC, iC2, iC3, iD3, i15, i4, f, zB, zB2, iD4, iD5, iD2, z);
        }
        z = false;
        ylVar.d();
        ylVar.a();
        int iD12 = ylVar.d() + 1;
        int iD13 = ylVar.d() + 1;
        zB2 = ylVar.b();
        int i16 = (2 - (zB2 ? 1 : 0)) * iD13;
        if (!zB2) {
            ylVar.a();
        }
        ylVar.a();
        i3 = iD12 * 16;
        i4 = i16 * 16;
        if (ylVar.b()) {
            int iD14 = ylVar.d();
            int iD15 = ylVar.d();
            int iD16 = ylVar.d();
            int iD17 = ylVar.d();
            if (iD == 0) {
                i6 = 2 - (zB2 ? 1 : 0);
            } else {
                if (iD == 3) {
                    i5 = 1;
                } else {
                    i5 = 2;
                }
                i6 = (2 - (zB2 ? 1 : 0)) * (iD == 1 ? 2 : 1);
                i7 = i5;
            }
            i3 -= (iD14 + iD15) * i7;
            i4 -= (iD16 + iD17) * i6;
        }
        int i17 = i3;
        float f3 = 1.0f;
        if (ylVar.b()) {
            f = 1.0f;
        } else {
            f = 1.0f;
        }
        return new b(iC, iC2, iC3, iD3, i17, i4, f, zB, zB2, iD4, iD5, iD2, z);
    }

    public static a d(byte[] bArr, int i) {
        yl ylVar = new yl(bArr, 3, i);
        ylVar.a(8);
        int iD = ylVar.d();
        int iD2 = ylVar.d();
        ylVar.a();
        return new a(iD, iD2, ylVar.b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0096, code lost:
    
        r8 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(byte[] r7, int r8, int r9, boolean[] r10) {
        /*
            int r0 = r9 - r8
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = 0
        L9:
            com.yandex.mobile.ads.impl.xu.b(r3)
            if (r0 != 0) goto Lf
            return r9
        Lf:
            r3 = 2
            if (r10 == 0) goto L40
            boolean r4 = r10[r1]
            if (r4 == 0) goto L1c
            a(r10)
            int r8 = r8 + (-3)
            return r8
        L1c:
            if (r0 <= r2) goto L2b
            boolean r4 = r10[r2]
            if (r4 == 0) goto L2b
            r4 = r7[r8]
            if (r4 != r2) goto L2b
            a(r10)
            int r8 = r8 - r3
            return r8
        L2b:
            if (r0 <= r3) goto L40
            boolean r4 = r10[r3]
            if (r4 == 0) goto L40
            r4 = r7[r8]
            if (r4 != 0) goto L40
            int r4 = r8 + 1
            r4 = r7[r4]
            if (r4 != r2) goto L40
            a(r10)
            int r8 = r8 - r2
            return r8
        L40:
            int r4 = r9 + (-1)
            int r8 = r8 + r3
        L43:
            if (r8 >= r4) goto L66
            r5 = r7[r8]
            r5 = r5 & 254(0xfe, float:3.56E-43)
            if (r5 != 0) goto L63
            int r5 = r8 + (-2)
            r6 = r7[r5]
            if (r6 != 0) goto L61
            int r6 = r8 + (-1)
            r6 = r7[r6]
            if (r6 != 0) goto L61
            r6 = r7[r8]
            if (r6 != r2) goto L61
            if (r10 == 0) goto L60
            a(r10)
        L60:
            return r5
        L61:
            int r8 = r8 + (-2)
        L63:
            int r8 = r8 + 3
            goto L43
        L66:
            if (r10 == 0) goto Lba
            if (r0 <= r3) goto L7d
            int r8 = r9 + (-3)
            r8 = r7[r8]
            if (r8 != 0) goto L7b
            int r8 = r9 + (-2)
            r8 = r7[r8]
            if (r8 != 0) goto L7b
            r8 = r7[r4]
            if (r8 != r2) goto L7b
            goto L96
        L7b:
            r8 = 0
            goto L97
        L7d:
            if (r0 != r3) goto L8e
            boolean r8 = r10[r3]
            if (r8 == 0) goto L7b
            int r8 = r9 + (-2)
            r8 = r7[r8]
            if (r8 != 0) goto L7b
            r8 = r7[r4]
            if (r8 != r2) goto L7b
            goto L96
        L8e:
            boolean r8 = r10[r2]
            if (r8 == 0) goto L7b
            r8 = r7[r4]
            if (r8 != r2) goto L7b
        L96:
            r8 = 1
        L97:
            r10[r1] = r8
            if (r0 <= r2) goto La6
            int r8 = r9 + (-2)
            r8 = r7[r8]
            if (r8 != 0) goto Lb0
            r8 = r7[r4]
            if (r8 != 0) goto Lb0
            goto Lae
        La6:
            boolean r8 = r10[r3]
            if (r8 == 0) goto Lb0
            r8 = r7[r4]
            if (r8 != 0) goto Lb0
        Lae:
            r8 = 1
            goto Lb1
        Lb0:
            r8 = 0
        Lb1:
            r10[r2] = r8
            r7 = r7[r4]
            if (r7 != 0) goto Lb8
            r1 = 1
        Lb8:
            r10[r3] = r1
        Lba:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.yi.a(byte[], int, int, boolean[]):int");
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
