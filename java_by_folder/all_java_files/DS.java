package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class DS {
    public static byte[] A00;
    public static String[] A01 = {"97CkWcXqrjyz7Qw2gcwWTf0UsRxLJkLY", "KmKspjn8yBhlsuKfHc5dD1By4HqwQES7", "tM7dEAyUMmHTAlM7QEv8AsYa9vZW08DW", "cnFzSmdUdmsM2SVrr3BadDXsi4nDpClW", "tMN7ldEkNAphgvj5y1u3W8bdaUauudV5", "yEIP5bnoN3ttum2IDgG23FKNyE9RzpP8", "N0hhc3G9NfQEzjT9vQvNmE", "ceiH1Z9CkPvfm4IJnpqvFzCjzC6OBPie"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static DR A04(IV iv) throws AS {
        A0A(1, iv, false);
        long jA0K = iv.A0K();
        int iA0E = iv.A0E();
        long jA0K2 = iv.A0K();
        int iA0A = iv.A0A();
        int iA0A2 = iv.A0A();
        int iA0A3 = iv.A0A();
        int iA0E2 = iv.A0E();
        return new DR(jA0K, iA0E, jA0K2, iA0A, iA0A2, iA0A3, (int) Math.pow(2.0d, iA0E2 & 15), (int) Math.pow(2.0d, (iA0E2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (iv.A0E() & 1) > 0, Arrays.copyOf(iv.A00, iv.A07()));
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{35, Ascii.SUB, 7, Ascii.ETB, Ascii.FS, 6, 32, 1, Ascii.FS, Ascii.EM, 74, 87, 95, 74, 76, 91, 74, 75, Ascii.SI, 76, 71, 78, 93, 78, 76, 91, 74, 93, 92, Ascii.SI, 8, 89, SignedBytes.MAX_POWER_OF_TWO, 93, 77, 70, 92, 8, 100, 121, 113, 100, 98, 117, 100, 101, 33, 98, 110, 101, 100, 33, 99, 110, 110, 106, 33, 117, 110, 33, 114, 117, 96, 115, 117, 33, 118, 104, 117, 105, 33, 90, 49, 121, 52, 55, 45, 33, 49, 121, 53, 50, 45, 33, 49, 121, 53, 51, 92, 33, 96, 117, 33, 88, 69, 77, 88, 94, 73, 88, 89, Ascii.GS, 85, 88, 92, 89, 88, 79, Ascii.GS, 73, 68, 77, 88, Ascii.GS, 47, 37, 38, 38, 59, 105, 61, 48, 57, 44, 105, 46, 59, 44, 40, 61, 44, 59, 105, 61, 33, 40, 39, 105, 120, 105, 39, 38, 61, 105, 45, 44, 42, 38, 45, 40, 43, 37, 44, 115, 105, Ascii.DC4, 0, 19, Ascii.US, Ascii.ESC, Ascii.FS, Ascii.NAK, 82, Ascii.DLE, Ascii.ESC, 6, 82, 19, Ascii.DC4, 6, Ascii.ETB, 0, 82, Ascii.US, Ascii.GS, Ascii.SYN, Ascii.ETB, 1, 82, Ascii.FS, Ascii.GS, 6, 82, 1, Ascii.ETB, 6, 82, 19, 1, 82, Ascii.ETB, 10, 2, Ascii.ETB, 17, 6, Ascii.ETB, Ascii.SYN, 87, 67, 80, 92, 88, 95, 86, 17, 83, 88, 69, 17, 84, 73, 65, 84, 82, 69, 84, 85, 17, 69, 94, 17, 83, 84, 17, 66, 84, 69, 66, 65, 65, 69, 91, 94, Ascii.SO, 90, 87, 94, 75, Ascii.SO, 73, 92, 75, 79, 90, 75, 92, Ascii.SO, 90, 70, 79, SignedBytes.MAX_POWER_OF_TWO, Ascii.SO, Ascii.FS, Ascii.SO, SignedBytes.MAX_POWER_OF_TWO, 65, 90, Ascii.SO, 74, 75, 77, 65, 74, 79, 76, 66, 75, Ascii.DC4, Ascii.SO, 38, 42, 59, 59, 34, 37, 44, 107, 63, 50, 59, 46, 107, 36, 63, 35, 46, 57, 107, 63, 35, 42, 37, 107, 123, 107, 37, 36, 63, 107, 56, 62, 59, 59, 36, 57, 63, 46, 47, 113, 107, 41, 53, 56, 58, 60, 49, 54, 53, 61, 60, 43, 121, 54, 63, 121, 45, 48, 52, 60, 121, 61, 54, 52, 56, 48, 55, 121, 45, 43, 56, 55, 42, 63, 54, 43, 52, 42, 121, 55, 54, 45, 121, 35, 60, 43, 54, 60, 61, 121, 54, 44, 45, 84, 67, 85, 79, 66, 83, 67, 114, 95, 86, 67, 6, 65, 84, 67, 71, 82, 67, 84, 6, 82, 78, 71, 72, 6, Ascii.DC4, 6, 79, 85, 6, 72, 73, 82, 6, 66, 67, 69, 73, 66, 71, 68, 74, 67, 113, 106, 37, 119, 96, 118, 96, 119, 115, 96, 97, 37, 103, 108, 113, 118, 37, 104, 112, 118, 113, 37, 103, 96, 37, 127, 96, 119, 106, 37, 100, 99, 113, 96, 119, 37, 104, 100, 117, 117, 108, 107, 98, 37, 102, 106, 112, 117, 105, 108, 107, 98, 37, 118, 113, 96, 117, 118, 3, Ascii.CAN, Ascii.CAN, 87, 4, Ascii.US, Ascii.CAN, 5, 3, 87, Ascii.US, Ascii.DC2, Ascii.SYN, 19, Ascii.DC2, 5, 77, 87};
    }

    static {
        A06();
    }

    public static int A00(int val) {
        int i = 0;
        while (val > 0) {
            i++;
            String[] strArr = A01;
            if (strArr[1].charAt(17) != strArr[0].charAt(17)) {
                throw new RuntimeException();
            }
            A01[3] = "aCblbtCs51TFarEUteijDfi4L2eIPPB5";
            val >>>= 1;
        }
        return i;
    }

    public static long A01(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    public static DO A02(DM dm) throws AS {
        long jA01;
        if (dm.A02(24) == 5653314) {
            int iA02 = dm.A02(16);
            int iA03 = dm.A02(24);
            long[] jArr = new long[iA03];
            boolean zA04 = dm.A04();
            if (!zA04) {
                boolean zA05 = dm.A04();
                for (int i = 0; i < jArr.length; i++) {
                    if (zA05) {
                        boolean isSparse = dm.A04();
                        if (isSparse) {
                            jArr[i] = dm.A02(5) + 1;
                        } else {
                            jArr[i] = 0;
                        }
                    } else {
                        jArr[i] = dm.A02(5) + 1;
                    }
                }
            } else {
                int iA04 = dm.A02(5) + 1;
                int i2 = 0;
                while (i2 < i) {
                    int i3 = iA03 - i2;
                    int iA05 = dm.A02(A00(i3));
                    for (int i4 = 0; i4 < iA05; i4++) {
                        int i5 = jArr.length;
                        if (i2 >= i5) {
                            break;
                        }
                        jArr[i2] = iA04;
                        i2++;
                    }
                    iA04++;
                }
            }
            int iA06 = dm.A02(4);
            String[] strArr = A01;
            if (strArr[1].charAt(17) != strArr[0].charAt(17)) {
                throw new RuntimeException();
            }
            A01[7] = "k7eMGEO3QgprNsh6neXNKI6AQGFtvYrM";
            if (iA06 <= 2) {
                if (iA06 == 1 || iA06 == 2) {
                    dm.A03(32);
                    dm.A03(32);
                    int iA07 = dm.A02(4) + 1;
                    dm.A03(1);
                    if (iA06 == 1) {
                        if (iA02 != 0) {
                            jA01 = A01(iA03, iA02);
                        } else {
                            jA01 = 0;
                        }
                    } else {
                        jA01 = ((long) iA03) * ((long) iA02);
                    }
                    long lookupValuesCount = iA07;
                    int lookupType = (int) (lookupValuesCount * jA01);
                    dm.A03(lookupType);
                }
                return new DO(iA02, iA03, jArr, iA06, zA04);
            }
            throw new AS(A05(228, 42, 25) + iA06);
        }
        throw new AS(A05(38, 55, 54) + dm.A01());
    }

    public static DP A03(IV iv) throws AS {
        A0A(3, iv, false);
        int len = (int) iv.A0K();
        String strA0S = iv.A0S(len);
        int len2 = strA0S.length();
        int i = 7 + 4 + len2;
        long jA0K = iv.A0K();
        int len3 = (int) jA0K;
        String[] strArr = new String[len3];
        int i2 = i + 4;
        for (int i3 = 0; i3 < jA0K; i3++) {
            int i4 = (int) iv.A0K();
            strArr[i3] = iv.A0S(i4);
            int i5 = strArr[i3].length();
            i2 = i2 + 4 + i5;
        }
        int i6 = iv.A0E();
        int i7 = i6 & 1;
        if (A01[6].length() != 22) {
            throw new RuntimeException();
        }
        A01[7] = "uufDOlXzPXn7e2vsUzYQOzPoYhXCwGZ3";
        if (i7 != 0) {
            return new DP(strA0S, strArr, i2 + 1);
        }
        String vendor = A05(198, 30, 6);
        throw new AS(vendor);
    }

    public static void A07(int mappingsCount, DM dm) throws AS {
        int iA02;
        int iA03 = dm.A02(6) + 1;
        for (int i = 0; i < iA03; i++) {
            int iA04 = dm.A02(16);
            if (iA04 != 0) {
                Log.e(A05(0, 10, 66), A05(270, 41, 124) + iA04);
            } else {
                if (dm.A04()) {
                    iA02 = dm.A02(4) + 1;
                } else {
                    iA02 = 1;
                }
                boolean zA04 = dm.A04();
                if (A01[7].charAt(17) == '3') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[1] = "2d5iZcFzMvct5JxqCcZ0JFUoYSVZwGiZ";
                strArr[0] = "NTut6iZFc5ITOEQfsc6CPFa8BEeWuqD1";
                if (zA04) {
                    int iA05 = dm.A02(8) + 1;
                    for (int i2 = 0; i2 < iA05; i2++) {
                        int i3 = mappingsCount - 1;
                        dm.A03(A00(i3));
                        int i4 = mappingsCount - 1;
                        dm.A03(A00(i4));
                    }
                }
                int i5 = dm.A02(2);
                if (i5 == 0) {
                    if (iA02 > 1) {
                        for (int i6 = 0; i6 < mappingsCount; i6++) {
                            dm.A03(4);
                        }
                    }
                    for (int i7 = 0; i7 < iA02; i7++) {
                        dm.A03(8);
                        dm.A03(8);
                        dm.A03(8);
                    }
                } else {
                    throw new AS(A05(406, 58, 50));
                }
            }
        }
    }

    public static void A08(DM dm) throws AS {
        int iA02 = dm.A02(6) + 1;
        for (int floorType = 0; floorType < iA02; floorType++) {
            int iA03 = dm.A02(16);
            if (iA03 == 0) {
                dm.A03(8);
                dm.A03(16);
                dm.A03(16);
                dm.A03(6);
                dm.A03(8);
                int iA04 = dm.A02(4) + 1;
                for (int rangeBits = 0; rangeBits < iA04; rangeBits++) {
                    dm.A03(8);
                }
            } else {
                if (iA03 != 1) {
                    throw new AS(A05(114, 41, 126) + iA03);
                }
                int j = dm.A02(5);
                int i = -1;
                int[] iArr = new int[j];
                for (int i2 = 0; i2 < j; i2++) {
                    iArr[i2] = dm.A02(4);
                    if (iArr[i2] > i) {
                        i = iArr[i2];
                    }
                }
                int[] iArr2 = new int[i + 1];
                int i3 = 0;
                while (true) {
                    int length = iArr2.length;
                    String[] strArr = A01;
                    if (strArr[1].charAt(17) != strArr[0].charAt(17)) {
                        throw new RuntimeException();
                    }
                    A01[5] = "G5LXKc5ovtw5smiaOglq2UN4xBS1bXIF";
                    if (i3 < length) {
                        iArr2[i3] = dm.A02(3) + 1;
                        int classSubclasses = dm.A02(2);
                        if (classSubclasses > 0) {
                            dm.A03(8);
                        }
                        for (int i4 = 0; i4 < (1 << classSubclasses); i4++) {
                            dm.A03(8);
                        }
                        i3++;
                    } else {
                        dm.A03(2);
                        int count = dm.A02(4);
                        int i5 = 0;
                        int i6 = 0;
                        for (int k = 0; k < j; k++) {
                            int rangeBits2 = iArr[k];
                            i5 += iArr2[rangeBits2];
                            while (i6 < i5) {
                                dm.A03(count);
                                i6++;
                            }
                        }
                        break;
                    }
                }
            }
        }
    }

    public static void A09(DM dm) throws AS {
        int iA02 = dm.A02(6) + 1;
        for (int classifications = 0; classifications < iA02; classifications++) {
            if (dm.A02(16) <= 2) {
                dm.A03(24);
                dm.A03(24);
                dm.A03(24);
                int iA03 = dm.A02(6) + 1;
                dm.A03(8);
                int[] iArr = new int[iA03];
                for (int i = 0; i < iA03; i++) {
                    int iA04 = 0;
                    int iA05 = dm.A02(3);
                    if (dm.A04()) {
                        iA04 = dm.A02(5);
                    }
                    int highBits = iA04 * 8;
                    iArr[i] = highBits + iA05;
                }
                for (int i2 = 0; i2 < iA03; i2++) {
                    for (int i3 = 0; i3 < 8; i3++) {
                        int k = 1 << i3;
                        if ((iArr[i2] & k) != 0) {
                            dm.A03(8);
                        }
                    }
                }
            } else {
                throw new AS(A05(363, 43, 17));
            }
        }
    }

    public static boolean A0A(int i, IV iv, boolean z) throws AS {
        if (iv.A04() < 7) {
            if (z) {
                return false;
            }
            throw new AS(A05(464, 18, 64) + iv.A04());
        }
        if (iv.A0E() != i) {
            if (z) {
                return false;
            }
            throw new AS(A05(93, 21, 10) + Integer.toHexString(i));
        }
        if (iv.A0E() != 118 || iv.A0E() != 111 || iv.A0E() != 114 || iv.A0E() != 98 || iv.A0E() != 105 || iv.A0E() != 115) {
            if (z) {
                return false;
            }
            throw new AS(A05(10, 28, 24));
        }
        if (A01[6].length() != 22) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "3PFcydRg4Lp36gDWvcJwdxiXGhHOWBjb";
        strArr[0] = "aGBtdcQRGSwkEsynEcaJAL8zRbeII6kr";
        return true;
    }

    public static DQ[] A0B(DM dm) {
        int iA02 = dm.A02(6) + 1;
        DQ[] dqArr = new DQ[iA02];
        for (int windowType = 0; windowType < iA02; windowType++) {
            dqArr[windowType] = new DQ(dm.A04(), dm.A02(16), dm.A02(16), dm.A02(8));
        }
        return dqArr;
    }

    public static DQ[] A0C(IV iv, int i) throws AS {
        A0A(5, iv, false);
        int i2 = iv.A0E() + 1;
        DM dm = new DM(iv.A00);
        dm.A03(iv.A06() * 8);
        for (int i3 = 0; i3 < i2; i3++) {
            A02(dm);
        }
        int iA02 = dm.A02(6) + 1;
        for (int timeCount = 0; timeCount < iA02; timeCount++) {
            int i4 = dm.A02(16);
            if (i4 != 0) {
                throw new AS(A05(311, 52, 110));
            }
        }
        A08(dm);
        A09(dm);
        A07(i, dm);
        DQ[] dqArrA0B = A0B(dm);
        if (dm.A04()) {
            return dqArrA0B;
        }
        throw new AS(A05(155, 43, 69));
    }
}
