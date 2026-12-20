package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.Format;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class Vg implements DV {
    public static byte[] A0D;
    public static String[] A0E = {"YsqY7Lk0NG7yMwVwuR3aCKQ1vCFnnoD7", "imTBT5eeu9SEESxnKVa9Th5", "O0aT", "zBRiiCG0AgE79WafkQACjpG1QDeKkcp1", "wwjqIDfPN4cSDtn9coCmQZMwbPpUFodD", "uPTa", "JD3sFkMXr2jLKKNxvTNpqQokakbynhd6", "fAZgloKcDeiXibtKpEsUxRbbQwdcutNH"};
    public static final double[] A0F;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC0512Cb A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final boolean[] A0C = new boolean[4];
    public final DW A0B = new DW(128);

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0E[1].length() != 23) {
                throw new RuntimeException();
            }
            A0E[4] = "Ri5OGo1CF8gLgqNPBzhcn52enWrdUOS9";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 59);
            i4++;
        }
    }

    public static void A02() {
        A0D = new byte[]{-2, -15, -20, -19, -9, -73, -11, -8, -19, -17, -70};
    }

    static {
        A02();
        A0F = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public static Pair<Format, Long> A00(DW dw, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(dw.A02, dw.A00);
        int i = bArrCopyOf[4] & 255;
        int i2 = bArrCopyOf[5] & 255;
        int firstByte = bArrCopyOf[6] & 255;
        int aspectRatioCode = (i << 4) | (i2 >> 4);
        int width = i2 & 15;
        int i3 = (width << 8) | firstByte;
        float f = 1.0f;
        int i4 = (bArrCopyOf[7] & 240) >> 4;
        if (i4 != 2) {
            String[] strArr = A0E;
            String str2 = strArr[2];
            String str3 = strArr[5];
            int firstByte2 = str2.length();
            if (firstByte2 == str3.length()) {
                String[] strArr2 = A0E;
                strArr2[3] = "HgbrGKSiwbnHfsjka25a0ZgViwBErbAQ";
                strArr2[6] = "kgfZHtVXJwuxNbqkZAemlWCJOmm9Ylqd";
                if (i4 != 3) {
                    if (i4 == 4) {
                        float pixelWidthHeightRatio = aspectRatioCode * 100;
                        f = (i3 * 121) / pixelWidthHeightRatio;
                    }
                } else {
                    float pixelWidthHeightRatio2 = aspectRatioCode * 9;
                    f = (i3 * 16) / pixelWidthHeightRatio2;
                }
            }
            throw new RuntimeException();
        }
        float pixelWidthHeightRatio3 = aspectRatioCode * 3;
        f = (i3 * 4) / pixelWidthHeightRatio3;
        Format formatA03 = Format.A03(str, A01(0, 11, 77), null, -1, -1, aspectRatioCode, i3, -1.0f, Collections.singletonList(bArrCopyOf), -1, f, null);
        long j = 0;
        int i5 = (bArrCopyOf[7] & Ascii.SI) - 1;
        if (i5 >= 0) {
            double[] dArr = A0F;
            int frameRateCodeMinusOne = dArr.length;
            if (i5 < frameRateCodeMinusOne) {
                double d = dArr[i5];
                int i6 = dw.A01;
                int sequenceExtensionPosition = i6 + 9;
                int i7 = (bArrCopyOf[sequenceExtensionPosition] & 96) >> 5;
                int i8 = i6 + 9;
                if (A0E[1].length() == 23) {
                    A0E[1] = "JkGh2MRG0HwgK9dbH7jOqv6";
                    int frameRateExtensionN = bArrCopyOf[i8];
                    int height = frameRateExtensionN & 31;
                    if (i7 != height) {
                        double frameRate = i7;
                        int firstByte3 = height + 1;
                        d *= (frameRate + 1.0d) / ((double) firstByte3);
                    }
                    j = (long) (1000000.0d / d);
                }
                throw new RuntimeException();
            }
        }
        return Pair.create(formatA03, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0143 A[PHI: r4
      0x0143: PHI (r4v4 long) = (r4v3 long), (r4v7 long) binds: [B:51:0x0140, B:44:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.facebook.ads.redexgen.X.DV
    public final void A46(IV iv) {
        long j;
        long j2;
        int iA06 = iv.A06();
        int iA07 = iv.A07();
        byte[] bArr = iv.A00;
        this.A04 += (long) iv.A04();
        this.A05.AE4(iv, iv.A04());
        while (true) {
            int iA04 = IR.A04(bArr, iA06, iA07, this.A0C);
            if (iA04 == iA07) {
                if (!this.A07) {
                    this.A0B.A01(bArr, iA06, iA07);
                    return;
                }
                return;
            }
            int i = iv.A00[iA04 + 3] & 255;
            if (!this.A07) {
                int i2 = iA04 - iA06;
                if (i2 > 0) {
                    this.A0B.A01(bArr, iA06, iA04);
                }
                boolean zA02 = this.A0B.A02(i, i2 < 0 ? -i2 : 0);
                String[] strArr = A0E;
                if (strArr[7].charAt(5) == strArr[0].charAt(5)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0E;
                strArr2[3] = "Gmz7YLt6vKXB0Kh33k2jAQykhT9FiqdN";
                strArr2[6] = "TkHTtIemUWviB5ws5Je9dF4YdCApPsSP";
                if (zA02) {
                    Pair<Format, Long> pairA00 = A00(this.A0B, this.A06);
                    this.A05.A5S((Format) pairA00.first);
                    Long l = (Long) pairA00.second;
                    String[] strArr3 = A0E;
                    if (strArr3[2].length() != strArr3[5].length()) {
                        throw new RuntimeException();
                    }
                    A0E[4] = "8rD5RJTKmVYL1h1EM8GIVzxEaE8efXuD";
                    this.A00 = l.longValue();
                    this.A07 = true;
                }
            }
            if (i == 0 || i == 179) {
                int i3 = iA07 - iA04;
                if (this.A0A) {
                    boolean z = this.A08;
                    String[] strArr4 = A0E;
                    if (strArr4[2].length() == strArr4[5].length()) {
                        A0E[1] = "lt8XNjTjZsvTZYuzmpleJlO";
                        if (z) {
                            if (this.A07) {
                                this.A05.AE5(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i3, i3, null);
                            }
                        }
                    } else if (z) {
                        if (this.A07) {
                            this.A05.AE5(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i3, i3, null);
                        }
                    }
                }
                if (!this.A0A || this.A08) {
                    long j3 = this.A04 - ((long) i3);
                    if (A0E[4].charAt(16) != 'n') {
                        String[] strArr5 = A0E;
                        strArr5[3] = "zvBVKB5uu29Yyy850u5jW6cFc2Y5JQjh";
                        strArr5[6] = "fHTA109Q3n4ulqEkzS0ATd3oS74QB5bj";
                        this.A02 = j3;
                        j = this.A01;
                        j2 = C.TIME_UNSET;
                        if (j == C.TIME_UNSET) {
                            if (this.A0A) {
                                j = this.A03 + this.A00;
                            } else {
                                j = 0;
                            }
                        }
                    } else {
                        this.A02 = j3;
                        j = this.A01;
                        j2 = C.TIME_UNSET;
                        if (j == C.TIME_UNSET) {
                            if (this.A0A) {
                                j = this.A03 + this.A00;
                            } else {
                                j = 0;
                            }
                        }
                    }
                    this.A03 = j;
                    this.A09 = false;
                    this.A01 = j2;
                    this.A0A = true;
                }
                this.A08 = i == 0;
            } else if (i == 184) {
                this.A09 = true;
            }
            iA06 = iA04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A4T(CR cr, C0536Dj c0536Dj) {
        c0536Dj.A05();
        this.A06 = c0536Dj.A04();
        this.A05 = cr.AF1(c0536Dj.A03(), 2);
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACl() {
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACm(long j, boolean z) {
        this.A01 = j;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void AE8() {
        IR.A0B(this.A0C);
        this.A0B.A00();
        this.A04 = 0L;
        this.A0A = false;
    }
}
