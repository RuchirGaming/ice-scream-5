package com.fyber.inneractive.sdk.player.c.k;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final float d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;

        public b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = f;
            this.e = z;
            this.f = z2;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = z3;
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
                        d = Arrays.copyOf(d, d.length * 2);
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

    /* JADX WARN: Code duplicated, block: B:64:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x011c  */
    /* JADX WARN: Code duplicated, block: B:75:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    public static b a(byte[] bArr, int i, int i2) {
        int iE;
        boolean z;
        int iE2;
        boolean z2;
        boolean zB;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        l lVar = new l(bArr, i, i2);
        lVar.a(8);
        int iC = lVar.c(8);
        lVar.a(16);
        int iE3 = lVar.e();
        int i7 = 1;
        if (iC == 100 || iC == 110 || iC == 122 || iC == 244 || iC == 44 || iC == 83 || iC == 86 || iC == 118 || iC == 128 || iC == 138) {
            iE = lVar.e();
            boolean zB2 = iE == 3 ? lVar.b() : false;
            lVar.e();
            lVar.e();
            lVar.a();
            if (lVar.b()) {
                int i8 = iE != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (lVar.b()) {
                        int i10 = i9 < 6 ? 16 : 64;
                        int iD = 8;
                        int i11 = 8;
                        for (int i12 = 0; i12 < i10; i12++) {
                            if (iD != 0) {
                                iD = ((lVar.d() + i11) + 256) % 256;
                            }
                            if (iD != 0) {
                                i11 = iD;
                            }
                        }
                    }
                    i9++;
                }
            }
            z = zB2;
        } else {
            iE = 1;
            z = false;
        }
        int iE4 = lVar.e() + 4;
        int iE5 = lVar.e();
        if (iE5 == 0) {
            iE2 = lVar.e() + 4;
        } else {
            if (iE5 == 1) {
                boolean zB3 = lVar.b();
                lVar.d();
                lVar.d();
                long jE = lVar.e();
                iE3 = iE3;
                for (int i13 = 0; i13 < jE; i13++) {
                    lVar.e();
                }
                z2 = zB3;
                iE2 = 0;
            } else {
                iE2 = 0;
            }
            lVar.e();
            lVar.a();
            int iE6 = lVar.e() + 1;
            int iE7 = lVar.e() + 1;
            zB = lVar.b();
            int i14 = (2 - (zB ? 1 : 0)) * iE7;
            if (!zB) {
                lVar.a();
            }
            lVar.a();
            i3 = iE6 * 16;
            i4 = i14 * 16;
            if (lVar.b()) {
                int iE8 = lVar.e();
                int iE9 = lVar.e();
                int iE10 = lVar.e();
                int iE11 = lVar.e();
                if (iE == 0) {
                    i6 = 2 - (zB ? 1 : 0);
                } else {
                    if (iE == 3) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    i6 = (2 - (zB ? 1 : 0)) * (iE == 1 ? 2 : 1);
                    i7 = i5;
                }
                i3 -= (iE8 + iE9) * i7;
                i4 -= (iE10 + iE11) * i6;
            }
            int i15 = i3;
            int i16 = i4;
            float f2 = 1.0f;
            if (lVar.b() || !lVar.b()) {
                f = 1.0f;
            } else {
                int iC2 = lVar.c(8);
                if (iC2 == 255) {
                    int iC3 = lVar.c(16);
                    int iC4 = lVar.c(16);
                    if (iC3 != 0 && iC4 != 0) {
                        f2 = iC3 / iC4;
                    }
                    f = f2;
                } else {
                    float[] fArr = b;
                    if (iC2 < fArr.length) {
                        f = fArr[iC2];
                    } else {
                        Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iC2);
                        f = 1.0f;
                    }
                }
            }
            return new b(iE3, i15, i16, f, z, zB, iE4, iE5, iE2, z2);
        }
        z2 = false;
        lVar.e();
        lVar.a();
        int iE12 = lVar.e() + 1;
        int iE13 = lVar.e() + 1;
        zB = lVar.b();
        int i17 = (2 - (zB ? 1 : 0)) * iE13;
        if (!zB) {
            lVar.a();
        }
        lVar.a();
        i3 = iE12 * 16;
        i4 = i17 * 16;
        if (lVar.b()) {
            int iE14 = lVar.e();
            int iE15 = lVar.e();
            int iE16 = lVar.e();
            int iE17 = lVar.e();
            if (iE == 0) {
                i6 = 2 - (zB ? 1 : 0);
            } else {
                if (iE == 3) {
                    i5 = 1;
                } else {
                    i5 = 2;
                }
                i6 = (2 - (zB ? 1 : 0)) * (iE == 1 ? 2 : 1);
                i7 = i5;
            }
            i3 -= (iE14 + iE15) * i7;
            i4 -= (iE16 + iE17) * i6;
        }
        int i18 = i3;
        int i19 = i4;
        float f3 = 1.0f;
        if (lVar.b()) {
            f = 1.0f;
        } else {
            f = 1.0f;
        }
        return new b(iE3, i18, i19, f, z, zB, iE4, iE5, iE2, z2);
    }

    public static a d(byte[] bArr, int i) {
        l lVar = new l(bArr, 3, i);
        lVar.a(8);
        int iE = lVar.e();
        int iE2 = lVar.e();
        lVar.a();
        return new a(iE, iE2, lVar.b());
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
            com.fyber.inneractive.sdk.player.c.k.a.b(r3)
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
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.c.k.i.a(byte[], int, int, boolean[]):int");
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
