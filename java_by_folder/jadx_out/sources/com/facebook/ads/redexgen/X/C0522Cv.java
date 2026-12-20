package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0522Cv {
    public static byte[] A00;
    public static String[] A01 = {"vNU1Clptty9spXV3rmNWKqfECA0GCDno", "yQl7wYGB6utTXxK398wXXYrAeYZNPLId", "BVcq1q5Q", "NihUY4HxpsM0GkJJgFchlTfxDOIJFYzw", "lx4TwpHGLs68", "XI1Xq2FkjwcQfgB5bw70GFmYpaxAyyjl", "uRZmXRdJsodI", "Cygx2J1H2ENb6XLRYlHXnR1vUW4XHHOP"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A00 = new byte[]{49, 37, 119, 106, 114, 102, 110, 115, 110, 115, 108, 88, 102, 114, 117, 113, 106, 120, 70, 121, 89, 110, 114, 106, 120, 121, 102, 114, 117, 73, 106, 113, 121, 102, 37, -112, -124, -42, -55, -47, -59, -51, -46, -51, -46, -53, -73, -59, -47, -44, -48, -55, -41, -83, -46, -89, -52, -39, -46, -49, -124, 71, 59, -115, -128, -120, 124, -124, -119, -124, -119, -126, 111, -124, -120, -128, -114, -113, 124, -120, -117, 95, -128, -121, -113, 124, 94, -125, 124, -119, -126, -128, -114, 59, -110, 120, -54, -67, -59, -71, -63, -58, -63, -58, -65, -85, -47, -58, -69, -64, -54, -57, -58, -63, -46, -71, -52, -63, -57, -58, -85, -71, -59, -56, -60, -67, -53, 120, 100, -105, -110, -112, 115, -124, -107, -106, -120, -107, -106, -76, -46, -39, -38, -35, -44, -39, -46, -117, -48, -49, -44, -33, -117, -41, -44, -34, -33, -91, -117, -48, -49, -44, -33, -117, -49, -38, -48, -34, -117, -39, -38, -33, -117, -34, -33, -52, -35, -33, -117, -30, -44, -33, -45, -117, -52, -117, -34, -28, -39, -50, -117, -34, -52, -40, -37, -41, -48, -103, -110, -73, -84, -72, -73, -68, -78, -68, -67, -82, -73, -67, 105, -68, -67, -85, -75, 105, -85, -72, -63, 105, -81, -72, -69, 105, -67, -69, -86, -84, -76, 105, 117, -109, -126, -124, -116, 65, -119, -126, -108, 65, -113, -112, 65, -108, -126, -114, -111, -115, -122, 65, -107, -126, -125, -115, -122, 65, -108, -118, -101, -122, 65, -118, -113, -121, -112, -109, -114, -126, -107, -118, -112, -113, -120, -95, -90, -88, -93, -93, -94, -91, -89, -104, -105, 83, -96, -104, -105, -100, -108, 83, -91, -108, -89, -104, 97, -32, -17, -17, -21, -24, -30, -32, -13, -24, -18, -19, -82, -13, -13, -20, -21, -86, -9, -20, -21, -90, -75, -75, -79, -82, -88, -90, -71, -82, -76, -77, 116, -67, 114, -88, -90, -78, -86, -73, -90, 114, -78, -76, -71, -82, -76, -77, -78, -63, -63, -67, -70, -76, -78, -59, -70, -64, -65, -128, -55, 126, -66, -63, -123, 126, -76, -74, -78, 126, -121, -127, -119, -89, -74, -74, -78, -81, -87, -89, -70, -81, -75, -76, 117, -66, 115, -77, -74, 122, 115, -68, -70, -70, -101, -86, -86, -90, -93, -99, -101, -82, -93, -87, -88, 105, -78, 103, -85, -81, -93, -99, -91, -82, -93, -89, -97, 103, -82, -78, 109, -95, 124, -112, 127, -124, -118, 74, 78, -126, -117, -117, -126, -106, -123, -118, -112, 80, -126, -124, 84, -69, -49, -66, -61, -55, -119, -69, -58, -69, -67, -33, -13, -30, -25, -19, -83, -33, -21, -16, -85, -11, -32, 107, 127, 110, 115, 121, 57, 111, 107, 109, 61, -109, -89, -106, -101, -95, 97, -97, -94, 102, -109, 95, -98, -109, -90, -97, -65, -45, -62, -57, -51, -115, -53, -50, -61, -59, -68, -48, -65, -60, -54, -118, -51, -68, -46, -94, -74, -91, -86, -80, 112, -73, -81, -91, 111, -91, -75, -76, -87, -67, -84, -79, -73, 119, -66, -74, -84, 118, -84, -68, -69, 118, -80, -84, 109, -127, 112, 117, 123, 59, -126, 122, 112, 58, 112, -128, 127, 58, 116, 112, 71, 124, 126, 123, 114, 117, 120, 113, 73, 120, 110, 126, -119, -120, -119, 87, -32, -33, -32, -16, -124, -122, -113, -124, -43, -41, -32, -27, -110, -105, -104, -101, -109, 112, -93, -98, -100, -126, -104, -87, -108, 79, -94, -105, -98, -92, -101, -109, 79, -111, -108, 79, -97, -98, -94, -104, -93, -104, -91, -108, 101, 110, 101, 114, -119, -107, -112, -124, 67, -124, -105, -110, -112, 67, -116, -106, 67, -112, -124, -111, -121, -124, -105, -110, -107, -100, -50, -58, -43, -62, -100, -117, -99, -107, -99, -115, -110, -109, 74, -117, -98, -103, -105, 74, -109, -99, 74, -105, -117, -104, -114, -117, -98, -103, -100, -93, -51, -55, -49, -56, -108, -106, -125, -107, -59, -74, -65, -76, 113, -78, -59, -64, -66, 113, -70, -60, 113, -66, -78, -65, -75, -78, -59, -64, -61, -54, -48, -63, -44, -48, -39, -52, -57, -56, -77, -90, -95, -94, -84, 108, 112, -92, -83, -83, -52, -65, -70, -69, -59, -123, -73, -52, -71, -14, -27, -32, -31, -21, -85, -28, -31, -14, -33, -109, -122, -127, -126, -116, 76, -107, 74, -109, -117, -127, 75, -116, -117, 79, 75, -109, -115, 85, -86, -99, -104, -103, -93, 99, -84, 97, -86, -94, -104, 98, -93, -94, 102, 98, -86, -92, 109};
    }

    static {
        A0J();
        A08 = C0664Il.A08(A0I(696, 4, 97));
        A05 = C0664Il.A08(A0I(662, 4, 88));
        A07 = C0664Il.A08(A0I(692, 4, 90));
        A04 = C0664Il.A08(A0I(636, 4, 39));
        A06 = C0664Il.A08(A0I(TTAdConstant.STYLE_SIZE_RADIO_2_3, 4, 31));
        A02 = C0664Il.A08(A0I(606, 4, 0));
        A03 = C0664Il.A08(A0I(632, 4, 95));
    }

    public static float A00(IV iv, int i) {
        iv.A0Y(i + 8);
        return iv.A0H() / iv.A0H();
    }

    public static int A01(IV iv) {
        int size = iv.A0E();
        int i = size & 127;
        while ((size & 128) == 128) {
            size = iv.A0E();
            i = (i << 7) | (size & 127);
        }
        return i;
    }

    public static int A02(IV iv) {
        iv.A0Y(16);
        int iA08 = iv.A08();
        if (iA08 == A05) {
            return 1;
        }
        int trackType = A08;
        if (A01[2].length() != 8) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[0] = "sACqbdB9h4ZaSOP8RBXRhKf5pkODD9Ze";
        strArr[5] = "nfjFHkgcUdXk9ZZxpn0R0spMdbOfBjgH";
        if (iA08 == trackType) {
            return 2;
        }
        if (iA08 != A07 && iA08 != A04 && iA08 != A06 && iA08 != A02) {
            if (iA08 == A03) {
                return 4;
            }
            return -1;
        }
        String[] strArr2 = A01;
        if (strArr2[4].length() != strArr2[6].length()) {
            return 3;
        }
        String[] strArr3 = A01;
        strArr3[0] = "HjSYihfmO4Fjwo0SJsN86rpcIq24412o";
        strArr3[5] = "nDlBCf5sAdyqWE5fn1qZlgrWKnIrwKiA";
        return 3;
    }

    public static int A03(IV iv, int i, int i2) {
        int iA06 = iv.A06();
        while (iA06 - i < i2) {
            iv.A0Y(iA06);
            int iA08 = iv.A08();
            I6.A05(iA08 > 0, A0I(574, 32, 45));
            if (iv.A08() == AbstractC0517Cq.A0S) {
                return iA06;
            }
            iA06 += iA08;
        }
        return -1;
    }

    public static long A04(IV iv) {
        int fullAtom = 8;
        iv.A0Y(8);
        int version = AbstractC0517Cq.A01(iv.A08());
        if (version != 0) {
            fullAtom = 16;
        }
        iv.A0Z(fullAtom);
        return iv.A0M();
    }

    public static Pair<long[], long[]> A05(W7 w7) {
        W6 elst;
        long jA0L;
        if (w7 == null || (elst = w7.A07(AbstractC0517Cq.A0O)) == null) {
            return Pair.create(null, null);
        }
        IV iv = elst.A00;
        iv.A0Y(8);
        int fullAtom = iv.A08();
        int iA01 = AbstractC0517Cq.A01(fullAtom);
        int iA0H = iv.A0H();
        long[] jArr = new long[iA0H];
        long[] jArr2 = new long[iA0H];
        for (int i = 0; i < iA0H; i++) {
            if (A01[2].length() != 8) {
                throw new RuntimeException();
            }
            A01[3] = "n2Qu2qSRpGNWmL1w1m0Jsgn90j2APzEn";
            jArr[i] = iA01 == 1 ? iv.A0N() : iv.A0M();
            if (iA01 == 1) {
                jA0L = iv.A0L();
            } else {
                int i2 = iv.A08();
                jA0L = i2;
            }
            jArr2[i] = jA0L;
            int i3 = iv.A0U();
            if (i3 == 1) {
                iv.A0Z(2);
            } else {
                throw new IllegalArgumentException(A0I(272, 23, 49));
            }
        }
        Pair<long[], long[]> pairCreate = Pair.create(jArr, jArr2);
        String[] strArr = A01;
        if (strArr[1].charAt(19) == strArr[7].charAt(19)) {
            String[] strArr2 = A01;
            strArr2[0] = "0OgbcJvER11tVuU6ktzS5zcploLwLpnU";
            strArr2[5] = "Fpvfvil3v0kwqlJSCQAnqVBmdIeuMsHJ";
            return pairCreate;
        }
        throw new RuntimeException();
    }

    public static Pair<Long, String> A06(IV iv) {
        iv.A0Y(8);
        int iA01 = AbstractC0517Cq.A01(iv.A08());
        int version = iA01 == 0 ? 8 : 16;
        iv.A0Z(version);
        long jA0M = iv.A0M();
        int fullAtom = iA01 == 0 ? 4 : 8;
        iv.A0Z(fullAtom);
        int iA0I = iv.A0I();
        StringBuilder sb = new StringBuilder();
        sb.append(A0I(0, 0, 122));
        int version2 = iA0I >> 10;
        sb.append((char) ((version2 & 31) + 96));
        int version3 = iA0I >> 5;
        sb.append((char) ((version3 & 31) + 96));
        int version4 = iA0I & 31;
        sb.append((char) (version4 + 96));
        return Pair.create(Long.valueOf(jA0M), sb.toString());
    }

    public static Pair<String, byte[]> A07(IV iv, int i) {
        iv.A0Y(i + 8 + 4);
        iv.A0Z(1);
        A01(iv);
        iv.A0Z(2);
        int iA0E = iv.A0E();
        int flags = iA0E & 128;
        if (flags != 0) {
            iv.A0Z(2);
        }
        int flags2 = iA0E & 64;
        if (flags2 != 0) {
            int flags3 = iv.A0I();
            iv.A0Z(flags3);
        }
        int flags4 = iA0E & 32;
        if (flags4 != 0) {
            iv.A0Z(2);
        }
        iv.A0Z(1);
        A01(iv);
        int iA0E2 = iv.A0E();
        String[] strArr = A01;
        String str = strArr[0];
        String str2 = strArr[5];
        int iCharAt = str.charAt(2);
        int flags5 = str2.charAt(2);
        if (iCharAt == flags5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[4] = "ipSJ7rerSzX8";
        strArr2[6] = "rVXKHnYgOQNY";
        String strA03 = IO.A03(iA0E2);
        String mimeType = A0I(482, 10, 92);
        if (!mimeType.equals(strA03)) {
            String mimeType2 = A0I(IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE, 13, 63);
            if (!mimeType2.equals(strA03)) {
                String mimeType3 = A0I(IronSourceConstants.INIT_COMPLETE, 16, 70);
                if (!mimeType3.equals(strA03)) {
                    iv.A0Z(12);
                    iv.A0Z(1);
                    int iA01 = A01(iv);
                    byte[] bArr = new byte[iA01];
                    iv.A0c(bArr, 0, iA01);
                    return Pair.create(strA03, bArr);
                }
            }
        }
        Pair<String, byte[]> pairCreate = Pair.create(strA03, null);
        if (A01[3].charAt(8) != 'p') {
            return pairCreate;
        }
        String[] strArr3 = A01;
        strArr3[1] = "09LVPMUcXpQFix5jag1XMCG3MLP6JHGE";
        strArr3[7] = "l6DCOVwnZaQMuPJJN9SXx5QHr45WFHuE";
        return pairCreate;
    }

    public static Pair<Integer, DC> A08(IV iv, int schemeInformationBoxPosition, int schemeInformationBoxSize) {
        int i = schemeInformationBoxPosition + 8;
        int i2 = -1;
        int childAtomSize = 0;
        String strA0S = null;
        Integer numValueOf = null;
        while (true) {
            int i3 = i - schemeInformationBoxPosition;
            if (A01[3].charAt(8) != 'p') {
                throw new RuntimeException();
            }
            A01[2] = "AMwqROlZ";
            if (i3 < schemeInformationBoxSize) {
                iv.A0Y(i);
                int iA08 = iv.A08();
                int iA09 = iv.A08();
                if (iA09 == AbstractC0517Cq.A0T) {
                    numValueOf = Integer.valueOf(iv.A08());
                } else if (iA09 == AbstractC0517Cq.A0z) {
                    iv.A0Z(4);
                    strA0S = iv.A0S(4);
                } else if (iA09 == AbstractC0517Cq.A0y) {
                    i2 = i;
                    childAtomSize = iA08;
                }
                i += iA08;
            } else {
                if (A0I(566, 4, 31).equals(strA0S) || A0I(558, 4, 36).equals(strA0S) || A0I(570, 4, 112).equals(strA0S) || A0I(TTAdConstant.STYLE_SIZE_RADIO_9_16, 4, 123).equals(strA0S)) {
                    boolean z = true;
                    I6.A05(numValueOf != null, A0I(610, 22, 33));
                    I6.A05(i2 != -1, A0I(640, 22, 40));
                    DC dcA0D = A0D(iv, i2, childAtomSize, strA0S);
                    if (dcA0D == null) {
                        z = false;
                    }
                    I6.A05(z, A0I(670, 22, 79));
                    return Pair.create(numValueOf, dcA0D);
                }
                return null;
            }
        }
    }

    public static Pair<Integer, DC> A09(IV iv, int i, int i2) {
        Pair<Integer, DC> pairA08;
        int iA06 = iv.A06();
        while (iA06 - i < i2) {
            iv.A0Y(iA06);
            int iA08 = iv.A08();
            I6.A05(iA08 > 0, A0I(574, 32, 45));
            if (iv.A08() == AbstractC0517Cq.A13 && (pairA08 = A08(iv, iA06, iA08)) != null) {
                return pairA08;
            }
            iA06 += iA08;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:98:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x015d A[SYNTHETIC] */
    public static C0520Ct A0A(IV iv, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws AS {
        int i3;
        int i4;
        String[] strArr;
        IV iv2 = iv;
        iv2.A0Y(12);
        int iA08 = iv2.A08();
        C0520Ct c0520Ct = new C0520Ct(iA08);
        for (int numberOfEntries = 0; numberOfEntries < iA08; numberOfEntries++) {
            int i5 = iv2.A06();
            int childStartPosition = iv2.A08();
            I6.A05(childStartPosition > 0, A0I(574, 32, 45));
            int iA09 = iv2.A08();
            if (iA09 == AbstractC0517Cq.A06 || iA09 == AbstractC0517Cq.A07 || iA09 == AbstractC0517Cq.A0R || iA09 == AbstractC0517Cq.A0l || iA09 == AbstractC0517Cq.A0X || iA09 == AbstractC0517Cq.A0W || iA09 == AbstractC0517Cq.A0s || iA09 == AbstractC0517Cq.A1S || iA09 == AbstractC0517Cq.A1T) {
                A0K(iv2, iA09, i5, childStartPosition, i, i2, drmInitData, c0520Ct, numberOfEntries);
            } else {
                if (iA09 == AbstractC0517Cq.A0k || iA09 == AbstractC0517Cq.A0Q || iA09 == AbstractC0517Cq.A04 || iA09 == AbstractC0517Cq.A0M || iA09 == AbstractC0517Cq.A0I || iA09 == AbstractC0517Cq.A0J || iA09 == AbstractC0517Cq.A0K) {
                    iv2 = iv2;
                    A0M(iv2, iA09, i5, childStartPosition, i, str, z, drmInitData, c0520Ct, numberOfEntries);
                } else {
                    int i6 = AbstractC0517Cq.A0L;
                    String[] strArr2 = A01;
                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                        String[] strArr3 = A01;
                        strArr3[1] = "aFNChY2Gp5UEShUqI2ZXHXvlMwnckVls";
                        strArr3[7] = "ICAWmHz3ZpXYA3N9yykXLnBWwAg7HORp";
                        if (iA09 != i6) {
                            if (iA09 == AbstractC0517Cq.A0v && iA09 != AbstractC0517Cq.A0w && iA09 != AbstractC0517Cq.A0a && iA09 != AbstractC0517Cq.A14 && iA09 != AbstractC0517Cq.A03) {
                                int i7 = AbstractC0517Cq.A05;
                                if (A01[3].charAt(8) != 'p') {
                                    A01[2] = "qFwSWgIL";
                                    if (iA09 != i7) {
                                        i3 = AbstractC0517Cq.A02;
                                        if (A01[2].length() != 8) {
                                            String[] strArr4 = A01;
                                            strArr4[0] = "Ao0TD4kH2iK3OLyPM25FC6RmFi2h7I9b";
                                            strArr4[5] = "OuNutSfPZXXgacWVKzm9oLRb1otwM5q4";
                                            if (iA09 != i3) {
                                                i4 = AbstractC0517Cq.A1O;
                                                strArr = A01;
                                                if (strArr[1].charAt(19) != strArr[7].charAt(19)) {
                                                    throw new RuntimeException();
                                                }
                                                String[] strArr5 = A01;
                                                strArr5[0] = "AIk7lRaJ8E5MijNPplfsCP53DjqDD31L";
                                                strArr5[5] = "UZtf95QrnIyEi2GPpmv3pYGFcGVBr3II";
                                                if (iA09 != i4 || iA09 == AbstractC0517Cq.A1W || iA09 == AbstractC0517Cq.A18 || iA09 == AbstractC0517Cq.A09) {
                                                    iv2 = iv2;
                                                    i5 = i5;
                                                    childStartPosition = childStartPosition;
                                                    A0L(iv2, iA09, i5, childStartPosition, i, str, c0520Ct);
                                                } else if (iA09 == AbstractC0517Cq.A0A) {
                                                    String string = Integer.toString(i);
                                                    if (A01[2].length() != 8) {
                                                        c0520Ct.A02 = Format.A0B(string, A0I(315, 27, 67), null, -1, null);
                                                    } else {
                                                        String[] strArr6 = A01;
                                                        strArr6[4] = "I4VfvCwCFlYX";
                                                        strArr6[6] = "JqrGNuQTdpXg";
                                                        c0520Ct.A02 = Format.A0B(string, A0I(315, 27, 67), null, -1, null);
                                                    }
                                                }
                                            } else {
                                                iv2 = iv2;
                                                i5 = i5;
                                                childStartPosition = childStartPosition;
                                                A0L(iv2, iA09, i5, childStartPosition, i, str, c0520Ct);
                                            }
                                        }
                                    }
                                } else {
                                    A01[3] = "CalJSZVBpFQrcbMBJJxLaxIn8rHUlaUl";
                                    if (iA09 != i7) {
                                        i3 = AbstractC0517Cq.A02;
                                        if (A01[2].length() != 8) {
                                            String[] strArr7 = A01;
                                            strArr7[0] = "Ao0TD4kH2iK3OLyPM25FC6RmFi2h7I9b";
                                            strArr7[5] = "OuNutSfPZXXgacWVKzm9oLRb1otwM5q4";
                                            if (iA09 != i3) {
                                                i4 = AbstractC0517Cq.A1O;
                                                strArr = A01;
                                                if (strArr[1].charAt(19) != strArr[7].charAt(19)) {
                                                    throw new RuntimeException();
                                                }
                                                String[] strArr8 = A01;
                                                strArr8[0] = "AIk7lRaJ8E5MijNPplfsCP53DjqDD31L";
                                                strArr8[5] = "UZtf95QrnIyEi2GPpmv3pYGFcGVBr3II";
                                                if (iA09 != i4) {
                                                    iv2 = iv2;
                                                    i5 = i5;
                                                    childStartPosition = childStartPosition;
                                                    A0L(iv2, iA09, i5, childStartPosition, i, str, c0520Ct);
                                                } else {
                                                    iv2 = iv2;
                                                    i5 = i5;
                                                    childStartPosition = childStartPosition;
                                                    A0L(iv2, iA09, i5, childStartPosition, i, str, c0520Ct);
                                                }
                                            } else {
                                                iv2 = iv2;
                                                i5 = i5;
                                                childStartPosition = childStartPosition;
                                                A0L(iv2, iA09, i5, childStartPosition, i, str, c0520Ct);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        String[] strArr9 = A01;
                        strArr9[4] = "Sa7AXdU7dVgi";
                        strArr9[6] = "cU1MdBqtKcjZ";
                        if (iA09 != i6) {
                            if (iA09 == AbstractC0517Cq.A0v) {
                            }
                        }
                    }
                    iv2 = iv2;
                    A0M(iv2, iA09, i5, childStartPosition, i, str, z, drmInitData, c0520Ct, numberOfEntries);
                }
                throw new RuntimeException();
            }
            int i8 = i5 + childStartPosition;
            String[] strArr10 = A01;
            if (strArr10[4].length() != strArr10[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr11 = A01;
            strArr11[4] = "IGv93Dj7KDTv";
            strArr11[6] = "6A1iIS8N9vp3";
            iv2.A0Y(i8);
        }
        return c0520Ct;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    public static C0521Cu A0B(IV iv) {
        long jA0M;
        int fixedOne;
        int a11;
        int durationByteCount;
        int length;
        int fixedOne2;
        iv.A0Y(8);
        int a00 = AbstractC0517Cq.A01(iv.A08());
        int version = a00 == 0 ? 8 : 16;
        iv.A0Z(version);
        int iA08 = iv.A08();
        iv.A0Z(4);
        int i = 1;
        int iA06 = iv.A06();
        int fullAtom = a00 == 0 ? 4 : 8;
        for (int a01 = 0; a01 < fullAtom; a01++) {
            int version2 = iA06 + a01;
            if (iv.A00[version2] != -1) {
                i = 0;
                break;
            }
        }
        if (i != 0) {
            iv.A0Z(fullAtom);
            jA0M = C.TIME_UNSET;
        } else {
            jA0M = a00 == 0 ? iv.A0M() : iv.A0N();
            if (jA0M == 0) {
                jA0M = C.TIME_UNSET;
            }
        }
        iv.A0Z(16);
        int fullAtom2 = iv.A08();
        int a02 = iv.A08();
        iv.A0Z(4);
        int trackId = iv.A08();
        int durationPosition = iv.A08();
        if (fullAtom2 == 0 && a02 == 65536) {
            int fixedOne3 = -65536;
            if (trackId == fixedOne3 && durationPosition == 0) {
                a11 = 90;
            } else if (fullAtom2 == 0) {
                durationByteCount = -65536;
                String[] strArr = A01;
                String str = strArr[4];
                String str2 = strArr[6];
                length = str.length();
                fixedOne2 = str2.length();
                if (length != fixedOne2) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[4] = "i5DrkfhddIOc";
                strArr2[6] = "TqiRE9mqRyND";
                if (a02 != durationByteCount) {
                    fixedOne = -65536;
                    if (fullAtom2 != fixedOne) {
                        a11 = 0;
                    } else {
                        a11 = 0;
                    }
                } else {
                    fixedOne = -65536;
                    if (fullAtom2 != fixedOne) {
                        a11 = 0;
                    } else {
                        a11 = 0;
                    }
                }
            } else {
                fixedOne = -65536;
                if (fullAtom2 != fixedOne) {
                    a11 = 0;
                } else {
                    a11 = 0;
                }
            }
        } else if (fullAtom2 == 0) {
            durationByteCount = -65536;
            String[] strArr3 = A01;
            String str3 = strArr3[4];
            String str4 = strArr3[6];
            length = str3.length();
            fixedOne2 = str4.length();
            if (length != fixedOne2) {
                throw new RuntimeException();
            }
            String[] strArr4 = A01;
            strArr4[4] = "i5DrkfhddIOc";
            strArr4[6] = "TqiRE9mqRyND";
            if (a02 != durationByteCount && trackId == 65536 && durationPosition == 0) {
                a11 = 270;
            } else {
                fixedOne = -65536;
                if (fullAtom2 != fixedOne && a02 == 0 && trackId == 0) {
                    int fixedOne4 = -65536;
                    if (durationPosition == fixedOne4) {
                        a11 = 180;
                    } else {
                        a11 = 0;
                    }
                } else {
                    a11 = 0;
                }
            }
        } else {
            fixedOne = -65536;
            if (fullAtom2 != fixedOne) {
                a11 = 0;
            } else {
                a11 = 0;
            }
        }
        return new C0521Cu(iA08, jA0M, a11);
    }

    public static DB A0C(W7 w7, W6 w6, long j, DrmInitData drmInitData, boolean z, boolean z2) throws AS {
        long jA0F;
        long j2 = j;
        W7 w7A06 = w7.A06(AbstractC0517Cq.A0d);
        int iA02 = A02(w7A06.A07(AbstractC0517Cq.A0V).A00);
        if (iA02 == -1) {
            return null;
        }
        W6 w6A07 = w7.A07(AbstractC0517Cq.A1J);
        if (A01[3].charAt(8) != 'p') {
            throw new RuntimeException();
        }
        A01[2] = "QWUsjPBg";
        C0521Cu c0521CuA0B = A0B(w6A07.A00);
        if (j2 == C.TIME_UNSET) {
            j2 = c0521CuA0B.A02;
        }
        long jA04 = A04(w6.A00);
        if (j2 == C.TIME_UNSET) {
            jA0F = C.TIME_UNSET;
        } else {
            jA0F = C0664Il.A0F(j2, 1000000L, jA04);
        }
        W7 w7A07 = w7A06.A06(AbstractC0517Cq.A0h).A06(AbstractC0517Cq.A16);
        Pair<Long, String> pairA06 = A06(w7A06.A07(AbstractC0517Cq.A0c).A00);
        C0520Ct c0520CtA0A = A0A(w7A07.A07(AbstractC0517Cq.A1A).A00, c0521CuA0B.A00, c0521CuA0B.A01, (String) pairA06.second, drmInitData, z2);
        long[] editListDurations = null;
        long[] jArr = null;
        if (!z) {
            Pair<long[], long[]> pairA05 = A05(w7.A06(AbstractC0517Cq.A0N));
            editListDurations = (long[]) pairA05.first;
            jArr = (long[]) pairA05.second;
        }
        if (c0520CtA0A.A02 == null) {
            return null;
        }
        return new DB(c0521CuA0B.A00, iA02, ((Long) pairA06.first).longValue(), jA04, jA0F, c0520CtA0A.A02, c0520CtA0A.A01, c0520CtA0A.A03, c0520CtA0A.A00, editListDurations, jArr);
    }

    public static DC A0D(IV iv, int childPosition, int i, String str) {
        int constantIvSize = childPosition + 8;
        while (constantIvSize - childPosition < i) {
            iv.A0Y(constantIvSize);
            int defaultCryptByteBlock = iv.A08();
            if (iv.A08() == AbstractC0517Cq.A1G) {
                int version = AbstractC0517Cq.A01(iv.A08());
                boolean z = true;
                iv.A0Z(1);
                int i2 = 0;
                int i3 = 0;
                if (version == 0) {
                    iv.A0Z(1);
                } else {
                    int defaultSkipByteBlock = iv.A0E();
                    int patternByte = defaultSkipByteBlock & PsExtractor.VIDEO_STREAM_MASK;
                    i2 = patternByte >> 4;
                    i3 = defaultSkipByteBlock & 15;
                }
                int version2 = iv.A0E();
                if (version2 != 1) {
                    z = false;
                }
                int iA0E = iv.A0E();
                byte[] bArr = new byte[16];
                int defaultPerSampleIvSize = bArr.length;
                iv.A0c(bArr, 0, defaultPerSampleIvSize);
                byte[] bArr2 = null;
                if (z && iA0E == 0) {
                    int iA0E2 = iv.A0E();
                    bArr2 = new byte[iA0E2];
                    iv.A0c(bArr2, 0, iA0E2);
                    if (A01[2].length() != 8) {
                        throw new RuntimeException();
                    }
                    A01[2] = "N18HcU44";
                }
                return new DC(z, str, iA0E, bArr, i2, i3, bArr2);
            }
            constantIvSize += defaultCryptByteBlock;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:109:0x0308  */
    /* JADX WARN: Code duplicated, block: B:111:0x0318  */
    /* JADX WARN: Code duplicated, block: B:113:0x0320  */
    /* JADX WARN: Code duplicated, block: B:119:0x0349  */
    /* JADX WARN: Code duplicated, block: B:121:0x0374  */
    /* JADX WARN: Code duplicated, block: B:123:0x0385 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0387  */
    /* JADX WARN: Code duplicated, block: B:126:0x039f  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:130:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:132:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:140:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:148:0x0415  */
    /* JADX WARN: Code duplicated, block: B:152:0x0422  */
    /* JADX WARN: Code duplicated, block: B:154:0x042a  */
    /* JADX WARN: Code duplicated, block: B:156:0x044a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0451  */
    /* JADX WARN: Code duplicated, block: B:160:0x0453  */
    /* JADX WARN: Code duplicated, block: B:163:0x0459  */
    /* JADX WARN: Code duplicated, block: B:166:0x046f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0478  */
    /* JADX WARN: Code duplicated, block: B:170:0x047e  */
    /* JADX WARN: Code duplicated, block: B:174:0x048f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0492  */
    /* JADX WARN: Code duplicated, block: B:176:0x0495  */
    /* JADX WARN: Code duplicated, block: B:179:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:181:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:187:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:189:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:191:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:193:0x0526  */
    /* JADX WARN: Code duplicated, block: B:196:0x052e  */
    /* JADX WARN: Code duplicated, block: B:198:0x054d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0553  */
    /* JADX WARN: Code duplicated, block: B:203:0x0560  */
    /* JADX WARN: Code duplicated, block: B:212:0x01d8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:223:0x044e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x055a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0555 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0555 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0114  */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX WARN: Code duplicated, block: B:41:0x011d A[PHI: r8 r11 r14
      0x011d: PHI (r8v1 'sampleCount' int) = (r8v0 'sampleCount' int), (r8v26 'sampleCount' int), (r8v26 'sampleCount' int) binds: [B:31:0x00d9, B:40:0x011c, B:39:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x011d: PHI (r11v2 com.facebook.ads.redexgen.X.IV) = (r11v1 com.facebook.ads.redexgen.X.IV), (r11v9 com.facebook.ads.redexgen.X.IV), (r11v1 com.facebook.ads.redexgen.X.IV) binds: [B:31:0x00d9, B:40:0x011c, B:39:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x011d: PHI (r14v1 int) = (r14v0 int), (r14v0 int), (r14v8 int) binds: [B:31:0x00d9, B:40:0x011c, B:39:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e A[ADDED_TO_REGION, LOOP:1: B:54:0x016e->B:55:0x0170, LOOP_START, PHI: r5 r7
      0x016e: PHI (r5v26 'timestampTimeUnits' long) = (r5v24 'timestampTimeUnits' long), (r5v28 'timestampTimeUnits' long) binds: [B:53:0x016c, B:55:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r7v23 int) = (r7v22 int), (r7v25 int) binds: [B:53:0x016c, B:55:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0170 A[LOOP:1: B:54:0x016e->B:55:0x0170, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x017e A[ADDED_TO_REGION, LOOP:2: B:57:0x017e->B:59:0x0182, LOOP_START, PHI: r24 r25 r26
      0x017e: PHI (r24v10 int) = (r24v8 int), (r24v11 int) binds: [B:56:0x017c, B:59:0x0182] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r25v11 int) = (r25v7 int), (r25v12 int) binds: [B:56:0x017c, B:59:0x0182] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r26v10 int) = (r26v8 int), (r26v12 int) binds: [B:56:0x017c, B:59:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x019e  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0205  */
    /* JADX WARN: Code duplicated, block: B:89:0x0207  */
    /* JADX WARN: Code duplicated, block: B:90:0x0209  */
    /* JADX WARN: Code duplicated, block: B:93:0x0219 A[LOOP:8: B:91:0x0213->B:93:0x0219, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0256  */
    public static DE A0E(DB db, W7 w7, CT ct) throws AS {
        InterfaceC0519Cs w4;
        W6 w6A07;
        IV iv;
        IV iv2;
        C0518Cr c0518Cr;
        int iA0H;
        int iA0H2;
        int iA0H3;
        int iA0H4;
        int iA0H5;
        int iA08;
        int i;
        int sampleCount;
        boolean z;
        int remainingTimestampOffsetChanges;
        long j;
        String strA0I;
        DB db2;
        long[] jArr;
        int[] chunkSampleCounts;
        long[] jArr2;
        int[] iArr;
        long[] jArr3;
        int[] iArr2;
        long j2;
        long jA0F;
        boolean z2;
        int endIndex;
        int i2;
        boolean z3;
        int nextSampleIndex;
        boolean z4;
        boolean z5;
        String[] strArr;
        long[] jArr4;
        int[] iArr3;
        int[] editedFlags;
        long[] jArr5;
        long j3;
        int i3;
        int i4;
        long j4;
        long editDuration;
        int iA0A;
        int iA0A2;
        int editedMaximumSize;
        long j5;
        int iA0A3;
        boolean z6;
        long j6;
        long jA0F2;
        long jA0F3;
        long timestampTimeUnits;
        String[] strArr2;
        String[] strArr3;
        long timestampTimeUnits2;
        int i5;
        int remainingTimestampDeltaChanges;
        boolean z7;
        boolean z8;
        int timestampDeltaInTimeUnits;
        int nextSynchronizationSampleIndex;
        int timestampDeltaInTimeUnits2;
        int length;
        int nextSynchronizationSampleIndex2;
        W6 w6A08 = w7.A07(AbstractC0517Cq.A1C);
        if (w6A08 != null) {
            w4 = new W5(w6A08);
        } else {
            W6 w6A09 = w7.A07(AbstractC0517Cq.A1E);
            if (w6A09 != null) {
                w4 = new W4(w6A09);
            } else {
                throw new AS(A0I(230, 42, 31));
            }
        }
        int maximumSize = w4.A7D();
        if (maximumSize == 0) {
            return new DE(db, new long[0], new int[0], 0, new long[0], new int[0], C.TIME_UNSET);
        }
        boolean z9 = false;
        W6 w6A010 = w7.A07(AbstractC0517Cq.A17);
        if (w6A010 == null) {
            z9 = true;
            int i6 = AbstractC0517Cq.A0B;
            if (A01[2].length() == 8) {
                String[] strArr4 = A01;
                strArr4[4] = "tAZ8kw98eWsC";
                strArr4[6] = "j06huWSmFoSN";
                w6A010 = w7.A07(i6);
                IV iv3 = w6A010.A00;
                IV iv4 = w7.A07(AbstractC0517Cq.A19).A00;
                IV stsc = w7.A07(AbstractC0517Cq.A1D).A00;
                w6A07 = w7.A07(AbstractC0517Cq.A1B);
                if (w6A07 != null) {
                    iv = w6A07.A00;
                } else {
                    iv = null;
                }
                W6 w6A011 = w7.A07(AbstractC0517Cq.A0C);
                iv2 = w6A011 != null ? w6A011.A00 : null;
                c0518Cr = new C0518Cr(iv4, iv3, z9);
                stsc.A0Y(12);
                iA0H = stsc.A0H() - 1;
                iA0H2 = stsc.A0H();
                iA0H3 = stsc.A0H();
                iA0H4 = 0;
                iA0H5 = 0;
                iA08 = 0;
                if (iv2 != null) {
                    iv2.A0Y(12);
                    if (A01[2].length() != 8) {
                        A01[3] = "L0AwLnMzpUVZw0eA5xJMrWaPTFyNZJ4l";
                        iA0H5 = iv2.A0H();
                    } else {
                        String[] strArr5 = A01;
                        strArr5[0] = "QSMsFg5SqZ0MdGMo2pjKfVLErbdATzfM";
                        strArr5[5] = "0ZxnaUDgpQuXguOXfTzNI5lEB6qL53xV";
                        iA0H5 = iv2.A0H();
                    }
                }
                i = -1;
                sampleCount = 0;
                if (iv != null) {
                    iv.A0Y(12);
                    sampleCount = iv.A0H();
                    if (sampleCount > 0) {
                        int nextSynchronizationSampleIndex3 = iv.A0H();
                        i = nextSynchronizationSampleIndex3 - 1;
                        String[] strArr6 = A01;
                        String str = strArr6[4];
                        String str2 = strArr6[6];
                        length = str.length();
                        nextSynchronizationSampleIndex2 = str2.length();
                        if (length == nextSynchronizationSampleIndex2) {
                            A01[2] = "faWOqNa6";
                        }
                    } else {
                        iv = null;
                    }
                    if (w4.A8M()) {
                        if (!A0I(492, 9, 89).equals(db.A07.A0O) && iA0H == 0 && iA0H5 == 0 && sampleCount == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    remainingTimestampOffsetChanges = 0;
                    j = 0;
                    strA0I = A0I(128, 11, 33);
                    if (!z) {
                        jArr2 = new long[maximumSize];
                        iArr = new int[maximumSize];
                        jArr3 = new long[maximumSize];
                        iArr2 = new int[maximumSize];
                        timestampTimeUnits2 = 0;
                        i5 = 0;
                        for (remainingTimestampDeltaChanges = 0; remainingTimestampDeltaChanges < maximumSize; remainingTimestampDeltaChanges++) {
                            while (i5 == 0) {
                                I6.A04(c0518Cr.A02());
                                timestampTimeUnits2 = c0518Cr.A02;
                                i5 = c0518Cr.A01;
                            }
                            if (iv2 != null) {
                                while (iA0H4 == 0 && iA0H5 > 0) {
                                    iA0H4 = iv2.A0H();
                                    iA08 = iv2.A08();
                                    iA0H5--;
                                }
                                iA0H4--;
                            }
                            jArr2[remainingTimestampDeltaChanges] = timestampTimeUnits2;
                            int timestampDeltaInTimeUnits3 = w4.ADJ();
                            iArr[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits3;
                            timestampDeltaInTimeUnits = iArr[remainingTimestampDeltaChanges];
                            nextSynchronizationSampleIndex = remainingTimestampOffsetChanges;
                            if (timestampDeltaInTimeUnits > nextSynchronizationSampleIndex) {
                                remainingTimestampOffsetChanges = iArr[remainingTimestampDeltaChanges];
                            }
                            int timestampDeltaInTimeUnits4 = iA08;
                            jArr3[remainingTimestampDeltaChanges] = j + ((long) timestampDeltaInTimeUnits4);
                            if (iv == null) {
                                timestampDeltaInTimeUnits2 = 1;
                            } else {
                                timestampDeltaInTimeUnits2 = 0;
                            }
                            iArr2[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits2;
                            if (remainingTimestampDeltaChanges == i) {
                                iArr2[remainingTimestampDeltaChanges] = 1;
                                sampleCount--;
                                if (sampleCount > 0) {
                                    int timestampDeltaInTimeUnits5 = iv.A0H();
                                    i = timestampDeltaInTimeUnits5 - 1;
                                }
                            }
                            int timestampDeltaInTimeUnits6 = iA0H3;
                            j += (long) timestampDeltaInTimeUnits6;
                            iA0H2--;
                            if (iA0H2 != 0 && iA0H > 0) {
                                iA0H2 = stsc.A0H();
                                iA0H3 = stsc.A08();
                                iA0H--;
                            }
                            int timestampDeltaInTimeUnits7 = iArr[remainingTimestampDeltaChanges];
                            timestampTimeUnits2 += (long) timestampDeltaInTimeUnits7;
                            i5--;
                        }
                        j2 = j + ((long) iA08);
                        if (iA0H4 == 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        I6.A03(z7);
                        while (iA0H5 > 0) {
                            if (iv2.A0H() == 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            I6.A03(z8);
                            iv2.A08();
                            iA0H5--;
                        }
                        if (sampleCount == 0 || iA0H2 != 0 || i5 != 0 || iA0H != 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(A0I(198, 32, 71));
                            db2 = db;
                            sb.append(db2.A00);
                            sb.append(A0I(94, 34, 86));
                            sb.append(sampleCount);
                            sb.append(A0I(0, 35, 3));
                            sb.append(iA0H2);
                            sb.append(A0I(35, 26, 98));
                            sb.append(i5);
                            sb.append(A0I(61, 33, 25));
                            sb.append(iA0H);
                            Log.w(strA0I, sb.toString());
                        } else {
                            db2 = db;
                        }
                    } else {
                        db2 = db;
                        jArr = new long[c0518Cr.A05];
                        chunkSampleCounts = new int[c0518Cr.A05];
                        while (c0518Cr.A02()) {
                            jArr[c0518Cr.A00] = c0518Cr.A02;
                            chunkSampleCounts[c0518Cr.A00] = c0518Cr.A01;
                        }
                        C0525Cy c0525CyA00 = C0526Cz.A00(C0664Il.A05(db2.A07.A0A, db2.A07.A05), jArr, chunkSampleCounts, iA0H3);
                        jArr2 = c0525CyA00.A04;
                        iArr = c0525CyA00.A03;
                        remainingTimestampOffsetChanges = c0525CyA00.A00;
                        jArr3 = c0525CyA00.A05;
                        iArr2 = c0525CyA00.A02;
                        j2 = c0525CyA00.A01;
                    }
                    long timestampTimeUnits3 = j2;
                    jA0F = C0664Il.A0F(timestampTimeUnits3, 1000000L, db2.A06);
                    if (db2.A08 != null) {
                        if (ct.A03()) {
                            strArr3 = A01;
                            if (strArr3[0].charAt(2) != strArr3[5].charAt(2)) {
                                String[] strArr7 = A01;
                                strArr7[1] = "0WQDc4By6ZKUv50MYhDXaKvo73wTc1oJ";
                                strArr7[7] = "m7R3atyNmMw0aUGXjhmXWAr036NwYgBK";
                            } else {
                                String[] strArr8 = A01;
                                strArr8[4] = "jqrwPGYejRDY";
                                strArr8[6] = "OhyeZO60DlaV";
                            }
                        } else {
                            if (db2.A08.length == 1 && db2.A03 == 1 && jArr3.length >= 2) {
                                j6 = db2.A09[0];
                                long j7 = db2.A08[0];
                                long timestampTimeUnits4 = db2.A06;
                                jA0F2 = j6 + C0664Il.A0F(j7, timestampTimeUnits4, db2.A05);
                                if (A0N(jArr3, j2, j6, jA0F2)) {
                                    long j8 = j6 - jArr3[0];
                                    long timestampTimeUnits5 = db2.A07.A0C;
                                    jA0F3 = C0664Il.A0F(j8, timestampTimeUnits5, db2.A06);
                                    long j9 = db2.A07.A0C;
                                    long timestampTimeUnits6 = db2.A06;
                                    timestampTimeUnits = C0664Il.A0F(j2 - jA0F2, j9, timestampTimeUnits6);
                                    if (jA0F3 != 0) {
                                        strArr2 = A01;
                                        if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                            A01[2] = "QK1vfch0";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits8 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits8;
                                                    int timestampDeltaInTimeUnits9 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits9;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        } else {
                                            A01[2] = "tECeEFHQ";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits10 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits10;
                                                    int timestampDeltaInTimeUnits11 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits11;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        }
                                    } else if (A01[3].charAt(8) != 'p') {
                                        String[] strArr9 = A01;
                                        strArr9[0] = "GiUyKgvb1y07kiuWm4Sv6lyFuYOGmq6U";
                                        strArr9[5] = "fYJ91Mt5TVtKF5bzm86egGGGI715VMxk";
                                        if (timestampTimeUnits != 0) {
                                            strArr2 = A01;
                                            if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                                A01[2] = "QK1vfch0";
                                                if (jA0F3 <= 2147483647L) {
                                                    if (timestampTimeUnits <= 2147483647L) {
                                                        int timestampDeltaInTimeUnits12 = (int) jA0F3;
                                                        ct.A00 = timestampDeltaInTimeUnits12;
                                                        int timestampDeltaInTimeUnits13 = (int) timestampTimeUnits;
                                                        ct.A01 = timestampDeltaInTimeUnits13;
                                                        C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                        return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                    }
                                                }
                                            } else {
                                                A01[2] = "tECeEFHQ";
                                                if (jA0F3 <= 2147483647L) {
                                                    if (timestampTimeUnits <= 2147483647L) {
                                                        int timestampDeltaInTimeUnits14 = (int) jA0F3;
                                                        ct.A00 = timestampDeltaInTimeUnits14;
                                                        int timestampDeltaInTimeUnits15 = (int) timestampTimeUnits;
                                                        ct.A01 = timestampDeltaInTimeUnits15;
                                                        C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                        return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (timestampTimeUnits != 0) {
                                        strArr2 = A01;
                                        if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                            A01[2] = "QK1vfch0";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits16 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits16;
                                                    int timestampDeltaInTimeUnits17 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits17;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        } else {
                                            A01[2] = "tECeEFHQ";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits18 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits18;
                                                    int timestampDeltaInTimeUnits19 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits19;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (db2.A08.length != 1 && db2.A08[0] == 0) {
                                long j10 = db2.A09[0];
                                for (int i7 = 0; i7 < jArr3.length; i7++) {
                                    jArr3[i7] = C0664Il.A0F(jArr3[i7] - j10, 1000000L, db2.A06);
                                }
                                int sampleCount2 = remainingTimestampOffsetChanges;
                                return new DE(db, jArr2, iArr, sampleCount2, jArr3, iArr2, C0664Il.A0F(j2 - j10, 1000000L, db2.A06));
                            }
                            if (db2.A03 == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            endIndex = 0;
                            i2 = 0;
                            z3 = false;
                            for (nextSampleIndex = 0; nextSampleIndex < db2.A08.length; nextSampleIndex++) {
                                j5 = db2.A09[nextSampleIndex];
                                if (j5 != -1) {
                                    long j11 = db2.A08[nextSampleIndex];
                                    long timestampTimeUnits7 = db2.A06;
                                    long jA0F4 = C0664Il.A0F(j11, timestampTimeUnits7, db2.A05);
                                    iA0A3 = C0664Il.A0A(jArr3, j5, true, true);
                                    int iA0A4 = C0664Il.A0A(jArr3, j5 + jA0F4, z2, false);
                                    endIndex += iA0A4 - iA0A3;
                                    if (i2 != iA0A3) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    z3 |= z6;
                                    i2 = iA0A4;
                                }
                            }
                            if (endIndex != maximumSize) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z3 | z4;
                            strArr = A01;
                            if (strArr[0].charAt(2) != strArr[5].charAt(2)) {
                                A01[2] = "orK8SNX8";
                                if (z5) {
                                    long[] offsets = new long[endIndex];
                                    jArr4 = offsets;
                                } else {
                                    jArr4 = jArr2;
                                }
                                if (z5) {
                                    iArr3 = new int[endIndex];
                                } else {
                                    iArr3 = iArr;
                                }
                                if (A01[2].length() == 8) {
                                    String[] strArr10 = A01;
                                    strArr10[4] = "JgZNmdNdmpUD";
                                    strArr10[6] = "PBu5Yw4SG2Bu";
                                    if (z5) {
                                        remainingTimestampOffsetChanges = 0;
                                    }
                                    if (z5) {
                                        editedFlags = new int[endIndex];
                                    } else {
                                        editedFlags = iArr2;
                                    }
                                    jArr5 = new long[endIndex];
                                    j3 = 0;
                                    i3 = 0;
                                    for (i4 = 0; i4 < db2.A08.length; i4++) {
                                        j4 = db2.A09[i4];
                                        editDuration = db2.A08[i4];
                                        if (j4 != -1) {
                                            long jA0F5 = C0664Il.A0F(editDuration, db2.A06, db2.A05) + j4;
                                            iA0A = C0664Il.A0A(jArr3, j4, true, true);
                                            iA0A2 = C0664Il.A0A(jArr3, jA0F5, z2, false);
                                            if (z5) {
                                                int count = iA0A2 - iA0A;
                                                long[] timestamps = jArr2;
                                                System.arraycopy(timestamps, iA0A, jArr4, i3, count);
                                                long[] timestamps2 = iArr;
                                                int[] editedFlags2 = iArr3;
                                                System.arraycopy(timestamps2, iA0A, editedFlags2, i3, count);
                                                long[] timestamps3 = iArr2;
                                                System.arraycopy(timestamps3, iA0A, editedFlags, i3, count);
                                            }
                                            if (iA0A < iA0A2 || (editedFlags[i3] & 1) != 0) {
                                                while (iA0A < iA0A2) {
                                                    jArr5[i3] = C0664Il.A0F(j3, 1000000L, db2.A05) + C0664Il.A0F(jArr3[iA0A] - j4, 1000000L, db2.A06);
                                                    if (z5) {
                                                        editedMaximumSize = remainingTimestampOffsetChanges;
                                                        if (iArr3[i3] > editedMaximumSize) {
                                                            remainingTimestampOffsetChanges = iArr[iA0A];
                                                        }
                                                    }
                                                    i3++;
                                                    iA0A++;
                                                }
                                            } else {
                                                Log.w(strA0I, A0I(139, 59, 105));
                                                throw new W3();
                                            }
                                        }
                                        j3 += editDuration;
                                    }
                                    return new DE(db, jArr4, iArr3, remainingTimestampOffsetChanges, jArr5, editedFlags, C0664Il.A0F(j3, 1000000L, db2.A06));
                                }
                            }
                        }
                    }
                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                }
                if (w4.A8M()) {
                    if (!A0I(492, 9, 89).equals(db.A07.A0O)) {
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                remainingTimestampOffsetChanges = 0;
                j = 0;
                strA0I = A0I(128, 11, 33);
                if (!z) {
                    jArr2 = new long[maximumSize];
                    iArr = new int[maximumSize];
                    jArr3 = new long[maximumSize];
                    iArr2 = new int[maximumSize];
                    timestampTimeUnits2 = 0;
                    i5 = 0;
                    while (remainingTimestampDeltaChanges < maximumSize) {
                        while (i5 == 0) {
                            I6.A04(c0518Cr.A02());
                            timestampTimeUnits2 = c0518Cr.A02;
                            i5 = c0518Cr.A01;
                        }
                        if (iv2 != null) {
                            while (iA0H4 == 0) {
                                iA0H4 = iv2.A0H();
                                iA08 = iv2.A08();
                                iA0H5--;
                            }
                            iA0H4--;
                        }
                        jArr2[remainingTimestampDeltaChanges] = timestampTimeUnits2;
                        int timestampDeltaInTimeUnits20 = w4.ADJ();
                        iArr[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits20;
                        timestampDeltaInTimeUnits = iArr[remainingTimestampDeltaChanges];
                        nextSynchronizationSampleIndex = remainingTimestampOffsetChanges;
                        if (timestampDeltaInTimeUnits > nextSynchronizationSampleIndex) {
                            remainingTimestampOffsetChanges = iArr[remainingTimestampDeltaChanges];
                        }
                        int timestampDeltaInTimeUnits21 = iA08;
                        jArr3[remainingTimestampDeltaChanges] = j + ((long) timestampDeltaInTimeUnits21);
                        if (iv == null) {
                            timestampDeltaInTimeUnits2 = 1;
                        } else {
                            timestampDeltaInTimeUnits2 = 0;
                        }
                        iArr2[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits2;
                        if (remainingTimestampDeltaChanges == i) {
                            iArr2[remainingTimestampDeltaChanges] = 1;
                            sampleCount--;
                            if (sampleCount > 0) {
                                int timestampDeltaInTimeUnits22 = iv.A0H();
                                i = timestampDeltaInTimeUnits22 - 1;
                            }
                        }
                        int timestampDeltaInTimeUnits23 = iA0H3;
                        j += (long) timestampDeltaInTimeUnits23;
                        iA0H2--;
                        if (iA0H2 != 0) {
                        }
                        int timestampDeltaInTimeUnits24 = iArr[remainingTimestampDeltaChanges];
                        timestampTimeUnits2 += (long) timestampDeltaInTimeUnits24;
                        i5--;
                    }
                    j2 = j + ((long) iA08);
                    if (iA0H4 == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I6.A03(z7);
                    while (iA0H5 > 0) {
                        if (iv2.A0H() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        I6.A03(z8);
                        iv2.A08();
                        iA0H5--;
                    }
                    if (sampleCount == 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(A0I(198, 32, 71));
                        db2 = db;
                        sb2.append(db2.A00);
                        sb2.append(A0I(94, 34, 86));
                        sb2.append(sampleCount);
                        sb2.append(A0I(0, 35, 3));
                        sb2.append(iA0H2);
                        sb2.append(A0I(35, 26, 98));
                        sb2.append(i5);
                        sb2.append(A0I(61, 33, 25));
                        sb2.append(iA0H);
                        Log.w(strA0I, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(A0I(198, 32, 71));
                        db2 = db;
                        sb3.append(db2.A00);
                        sb3.append(A0I(94, 34, 86));
                        sb3.append(sampleCount);
                        sb3.append(A0I(0, 35, 3));
                        sb3.append(iA0H2);
                        sb3.append(A0I(35, 26, 98));
                        sb3.append(i5);
                        sb3.append(A0I(61, 33, 25));
                        sb3.append(iA0H);
                        Log.w(strA0I, sb3.toString());
                    }
                } else {
                    db2 = db;
                    jArr = new long[c0518Cr.A05];
                    chunkSampleCounts = new int[c0518Cr.A05];
                    while (c0518Cr.A02()) {
                        jArr[c0518Cr.A00] = c0518Cr.A02;
                        chunkSampleCounts[c0518Cr.A00] = c0518Cr.A01;
                    }
                    C0525Cy c0525CyA01 = C0526Cz.A00(C0664Il.A05(db2.A07.A0A, db2.A07.A05), jArr, chunkSampleCounts, iA0H3);
                    jArr2 = c0525CyA01.A04;
                    iArr = c0525CyA01.A03;
                    remainingTimestampOffsetChanges = c0525CyA01.A00;
                    jArr3 = c0525CyA01.A05;
                    iArr2 = c0525CyA01.A02;
                    j2 = c0525CyA01.A01;
                }
                long timestampTimeUnits8 = j2;
                jA0F = C0664Il.A0F(timestampTimeUnits8, 1000000L, db2.A06);
                if (db2.A08 != null) {
                    if (ct.A03()) {
                        strArr3 = A01;
                        if (strArr3[0].charAt(2) != strArr3[5].charAt(2)) {
                            String[] strArr11 = A01;
                            strArr11[1] = "0WQDc4By6ZKUv50MYhDXaKvo73wTc1oJ";
                            strArr11[7] = "m7R3atyNmMw0aUGXjhmXWAr036NwYgBK";
                        } else {
                            String[] strArr12 = A01;
                            strArr12[4] = "jqrwPGYejRDY";
                            strArr12[6] = "OhyeZO60DlaV";
                        }
                    } else {
                        if (db2.A08.length == 1) {
                            j6 = db2.A09[0];
                            long j12 = db2.A08[0];
                            long timestampTimeUnits9 = db2.A06;
                            jA0F2 = j6 + C0664Il.A0F(j12, timestampTimeUnits9, db2.A05);
                            if (A0N(jArr3, j2, j6, jA0F2)) {
                                long j13 = j6 - jArr3[0];
                                long timestampTimeUnits10 = db2.A07.A0C;
                                jA0F3 = C0664Il.A0F(j13, timestampTimeUnits10, db2.A06);
                                long j14 = db2.A07.A0C;
                                long timestampTimeUnits11 = db2.A06;
                                timestampTimeUnits = C0664Il.A0F(j2 - jA0F2, j14, timestampTimeUnits11);
                                if (jA0F3 != 0) {
                                    strArr2 = A01;
                                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                        A01[2] = "QK1vfch0";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits110 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits110;
                                                int timestampDeltaInTimeUnits111 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits111;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    } else {
                                        A01[2] = "tECeEFHQ";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits112 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits112;
                                                int timestampDeltaInTimeUnits113 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits113;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    }
                                } else if (A01[3].charAt(8) != 'p') {
                                    String[] strArr13 = A01;
                                    strArr13[0] = "GiUyKgvb1y07kiuWm4Sv6lyFuYOGmq6U";
                                    strArr13[5] = "fYJ91Mt5TVtKF5bzm86egGGGI715VMxk";
                                    if (timestampTimeUnits != 0) {
                                        strArr2 = A01;
                                        if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                            A01[2] = "QK1vfch0";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits114 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits114;
                                                    int timestampDeltaInTimeUnits115 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits115;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        } else {
                                            A01[2] = "tECeEFHQ";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits116 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits116;
                                                    int timestampDeltaInTimeUnits117 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits117;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        }
                                    }
                                } else if (timestampTimeUnits != 0) {
                                    strArr2 = A01;
                                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                        A01[2] = "QK1vfch0";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits118 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits118;
                                                int timestampDeltaInTimeUnits119 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits119;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    } else {
                                        A01[2] = "tECeEFHQ";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits1110 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits1110;
                                                int timestampDeltaInTimeUnits1111 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits1111;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (db2.A08.length != 1) {
                        }
                        if (db2.A03 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        endIndex = 0;
                        i2 = 0;
                        z3 = false;
                        while (nextSampleIndex < db2.A08.length) {
                            j5 = db2.A09[nextSampleIndex];
                            if (j5 != -1) {
                                long j15 = db2.A08[nextSampleIndex];
                                long timestampTimeUnits12 = db2.A06;
                                long jA0F6 = C0664Il.A0F(j15, timestampTimeUnits12, db2.A05);
                                iA0A3 = C0664Il.A0A(jArr3, j5, true, true);
                                int iA0A5 = C0664Il.A0A(jArr3, j5 + jA0F6, z2, false);
                                endIndex += iA0A5 - iA0A3;
                                if (i2 != iA0A3) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                z3 |= z6;
                                i2 = iA0A5;
                            }
                        }
                        if (endIndex != maximumSize) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z3 | z4;
                        strArr = A01;
                        if (strArr[0].charAt(2) != strArr[5].charAt(2)) {
                            A01[2] = "orK8SNX8";
                            if (z5) {
                                long[] offsets2 = new long[endIndex];
                                jArr4 = offsets2;
                            } else {
                                jArr4 = jArr2;
                            }
                            if (z5) {
                                iArr3 = new int[endIndex];
                            } else {
                                iArr3 = iArr;
                            }
                            if (A01[2].length() == 8) {
                                String[] strArr14 = A01;
                                strArr14[4] = "JgZNmdNdmpUD";
                                strArr14[6] = "PBu5Yw4SG2Bu";
                                if (z5) {
                                    remainingTimestampOffsetChanges = 0;
                                }
                                if (z5) {
                                    editedFlags = new int[endIndex];
                                } else {
                                    editedFlags = iArr2;
                                }
                                jArr5 = new long[endIndex];
                                j3 = 0;
                                i3 = 0;
                                while (i4 < db2.A08.length) {
                                    j4 = db2.A09[i4];
                                    editDuration = db2.A08[i4];
                                    if (j4 != -1) {
                                        long jA0F7 = C0664Il.A0F(editDuration, db2.A06, db2.A05) + j4;
                                        iA0A = C0664Il.A0A(jArr3, j4, true, true);
                                        iA0A2 = C0664Il.A0A(jArr3, jA0F7, z2, false);
                                        if (z5) {
                                            int count2 = iA0A2 - iA0A;
                                            long[] timestamps4 = jArr2;
                                            System.arraycopy(timestamps4, iA0A, jArr4, i3, count2);
                                            long[] timestamps5 = iArr;
                                            int[] editedFlags3 = iArr3;
                                            System.arraycopy(timestamps5, iA0A, editedFlags3, i3, count2);
                                            long[] timestamps6 = iArr2;
                                            System.arraycopy(timestamps6, iA0A, editedFlags, i3, count2);
                                        }
                                        if (iA0A < iA0A2) {
                                        }
                                        while (iA0A < iA0A2) {
                                            jArr5[i3] = C0664Il.A0F(j3, 1000000L, db2.A05) + C0664Il.A0F(jArr3[iA0A] - j4, 1000000L, db2.A06);
                                            if (z5) {
                                                editedMaximumSize = remainingTimestampOffsetChanges;
                                                if (iArr3[i3] > editedMaximumSize) {
                                                    remainingTimestampOffsetChanges = iArr[iA0A];
                                                }
                                            }
                                            i3++;
                                            iA0A++;
                                        }
                                    }
                                    j3 += editDuration;
                                }
                                return new DE(db, jArr4, iArr3, remainingTimestampOffsetChanges, jArr5, editedFlags, C0664Il.A0F(j3, 1000000L, db2.A06));
                            }
                        }
                    }
                }
                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
            }
        } else {
            IV iv5 = w6A010.A00;
            IV iv6 = w7.A07(AbstractC0517Cq.A19).A00;
            IV stsc2 = w7.A07(AbstractC0517Cq.A1D).A00;
            w6A07 = w7.A07(AbstractC0517Cq.A1B);
            if (w6A07 != null) {
                iv = w6A07.A00;
            } else {
                iv = null;
            }
            W6 w6A012 = w7.A07(AbstractC0517Cq.A0C);
            if (w6A012 != null) {
            }
            c0518Cr = new C0518Cr(iv6, iv5, z9);
            stsc2.A0Y(12);
            iA0H = stsc2.A0H() - 1;
            iA0H2 = stsc2.A0H();
            iA0H3 = stsc2.A0H();
            iA0H4 = 0;
            iA0H5 = 0;
            iA08 = 0;
            if (iv2 != null) {
                iv2.A0Y(12);
                if (A01[2].length() != 8) {
                    A01[3] = "L0AwLnMzpUVZw0eA5xJMrWaPTFyNZJ4l";
                    iA0H5 = iv2.A0H();
                } else {
                    String[] strArr15 = A01;
                    strArr15[0] = "QSMsFg5SqZ0MdGMo2pjKfVLErbdATzfM";
                    strArr15[5] = "0ZxnaUDgpQuXguOXfTzNI5lEB6qL53xV";
                    iA0H5 = iv2.A0H();
                }
            }
            i = -1;
            sampleCount = 0;
            if (iv != null) {
                iv.A0Y(12);
                sampleCount = iv.A0H();
                if (sampleCount > 0) {
                    int nextSynchronizationSampleIndex4 = iv.A0H();
                    i = nextSynchronizationSampleIndex4 - 1;
                    String[] strArr16 = A01;
                    String str3 = strArr16[4];
                    String str4 = strArr16[6];
                    length = str3.length();
                    nextSynchronizationSampleIndex2 = str4.length();
                    if (length == nextSynchronizationSampleIndex2) {
                        A01[2] = "faWOqNa6";
                    }
                } else {
                    iv = null;
                }
                if (w4.A8M()) {
                    if (!A0I(492, 9, 89).equals(db.A07.A0O)) {
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                remainingTimestampOffsetChanges = 0;
                j = 0;
                strA0I = A0I(128, 11, 33);
                if (!z) {
                    jArr2 = new long[maximumSize];
                    iArr = new int[maximumSize];
                    jArr3 = new long[maximumSize];
                    iArr2 = new int[maximumSize];
                    timestampTimeUnits2 = 0;
                    i5 = 0;
                    while (remainingTimestampDeltaChanges < maximumSize) {
                        while (i5 == 0) {
                            I6.A04(c0518Cr.A02());
                            timestampTimeUnits2 = c0518Cr.A02;
                            i5 = c0518Cr.A01;
                        }
                        if (iv2 != null) {
                            while (iA0H4 == 0) {
                                iA0H4 = iv2.A0H();
                                iA08 = iv2.A08();
                                iA0H5--;
                            }
                            iA0H4--;
                        }
                        jArr2[remainingTimestampDeltaChanges] = timestampTimeUnits2;
                        int timestampDeltaInTimeUnits25 = w4.ADJ();
                        iArr[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits25;
                        timestampDeltaInTimeUnits = iArr[remainingTimestampDeltaChanges];
                        nextSynchronizationSampleIndex = remainingTimestampOffsetChanges;
                        if (timestampDeltaInTimeUnits > nextSynchronizationSampleIndex) {
                            remainingTimestampOffsetChanges = iArr[remainingTimestampDeltaChanges];
                        }
                        int timestampDeltaInTimeUnits26 = iA08;
                        jArr3[remainingTimestampDeltaChanges] = j + ((long) timestampDeltaInTimeUnits26);
                        if (iv == null) {
                            timestampDeltaInTimeUnits2 = 1;
                        } else {
                            timestampDeltaInTimeUnits2 = 0;
                        }
                        iArr2[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits2;
                        if (remainingTimestampDeltaChanges == i) {
                            iArr2[remainingTimestampDeltaChanges] = 1;
                            sampleCount--;
                            if (sampleCount > 0) {
                                int timestampDeltaInTimeUnits27 = iv.A0H();
                                i = timestampDeltaInTimeUnits27 - 1;
                            }
                        }
                        int timestampDeltaInTimeUnits28 = iA0H3;
                        j += (long) timestampDeltaInTimeUnits28;
                        iA0H2--;
                        if (iA0H2 != 0) {
                        }
                        int timestampDeltaInTimeUnits29 = iArr[remainingTimestampDeltaChanges];
                        timestampTimeUnits2 += (long) timestampDeltaInTimeUnits29;
                        i5--;
                    }
                    j2 = j + ((long) iA08);
                    if (iA0H4 == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I6.A03(z7);
                    while (iA0H5 > 0) {
                        if (iv2.A0H() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        I6.A03(z8);
                        iv2.A08();
                        iA0H5--;
                    }
                    if (sampleCount == 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(A0I(198, 32, 71));
                        db2 = db;
                        sb4.append(db2.A00);
                        sb4.append(A0I(94, 34, 86));
                        sb4.append(sampleCount);
                        sb4.append(A0I(0, 35, 3));
                        sb4.append(iA0H2);
                        sb4.append(A0I(35, 26, 98));
                        sb4.append(i5);
                        sb4.append(A0I(61, 33, 25));
                        sb4.append(iA0H);
                        Log.w(strA0I, sb4.toString());
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(A0I(198, 32, 71));
                        db2 = db;
                        sb5.append(db2.A00);
                        sb5.append(A0I(94, 34, 86));
                        sb5.append(sampleCount);
                        sb5.append(A0I(0, 35, 3));
                        sb5.append(iA0H2);
                        sb5.append(A0I(35, 26, 98));
                        sb5.append(i5);
                        sb5.append(A0I(61, 33, 25));
                        sb5.append(iA0H);
                        Log.w(strA0I, sb5.toString());
                    }
                } else {
                    db2 = db;
                    jArr = new long[c0518Cr.A05];
                    chunkSampleCounts = new int[c0518Cr.A05];
                    while (c0518Cr.A02()) {
                        jArr[c0518Cr.A00] = c0518Cr.A02;
                        chunkSampleCounts[c0518Cr.A00] = c0518Cr.A01;
                    }
                    C0525Cy c0525CyA02 = C0526Cz.A00(C0664Il.A05(db2.A07.A0A, db2.A07.A05), jArr, chunkSampleCounts, iA0H3);
                    jArr2 = c0525CyA02.A04;
                    iArr = c0525CyA02.A03;
                    remainingTimestampOffsetChanges = c0525CyA02.A00;
                    jArr3 = c0525CyA02.A05;
                    iArr2 = c0525CyA02.A02;
                    j2 = c0525CyA02.A01;
                }
                long timestampTimeUnits13 = j2;
                jA0F = C0664Il.A0F(timestampTimeUnits13, 1000000L, db2.A06);
                if (db2.A08 != null) {
                    if (ct.A03()) {
                        strArr3 = A01;
                        if (strArr3[0].charAt(2) != strArr3[5].charAt(2)) {
                            String[] strArr17 = A01;
                            strArr17[1] = "0WQDc4By6ZKUv50MYhDXaKvo73wTc1oJ";
                            strArr17[7] = "m7R3atyNmMw0aUGXjhmXWAr036NwYgBK";
                        } else {
                            String[] strArr18 = A01;
                            strArr18[4] = "jqrwPGYejRDY";
                            strArr18[6] = "OhyeZO60DlaV";
                        }
                    } else {
                        if (db2.A08.length == 1) {
                            j6 = db2.A09[0];
                            long j16 = db2.A08[0];
                            long timestampTimeUnits14 = db2.A06;
                            jA0F2 = j6 + C0664Il.A0F(j16, timestampTimeUnits14, db2.A05);
                            if (A0N(jArr3, j2, j6, jA0F2)) {
                                long j17 = j6 - jArr3[0];
                                long timestampTimeUnits15 = db2.A07.A0C;
                                jA0F3 = C0664Il.A0F(j17, timestampTimeUnits15, db2.A06);
                                long j18 = db2.A07.A0C;
                                long timestampTimeUnits16 = db2.A06;
                                timestampTimeUnits = C0664Il.A0F(j2 - jA0F2, j18, timestampTimeUnits16);
                                if (jA0F3 != 0) {
                                    strArr2 = A01;
                                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                        A01[2] = "QK1vfch0";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits1112 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits1112;
                                                int timestampDeltaInTimeUnits1113 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits1113;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    } else {
                                        A01[2] = "tECeEFHQ";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits1114 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits1114;
                                                int timestampDeltaInTimeUnits1115 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits1115;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    }
                                } else if (A01[3].charAt(8) != 'p') {
                                    String[] strArr19 = A01;
                                    strArr19[0] = "GiUyKgvb1y07kiuWm4Sv6lyFuYOGmq6U";
                                    strArr19[5] = "fYJ91Mt5TVtKF5bzm86egGGGI715VMxk";
                                    if (timestampTimeUnits != 0) {
                                        strArr2 = A01;
                                        if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                            A01[2] = "QK1vfch0";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits1116 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits1116;
                                                    int timestampDeltaInTimeUnits1117 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits1117;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        } else {
                                            A01[2] = "tECeEFHQ";
                                            if (jA0F3 <= 2147483647L) {
                                                if (timestampTimeUnits <= 2147483647L) {
                                                    int timestampDeltaInTimeUnits1118 = (int) jA0F3;
                                                    ct.A00 = timestampDeltaInTimeUnits1118;
                                                    int timestampDeltaInTimeUnits1119 = (int) timestampTimeUnits;
                                                    ct.A01 = timestampDeltaInTimeUnits1119;
                                                    C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                    return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                                }
                                            }
                                        }
                                    }
                                } else if (timestampTimeUnits != 0) {
                                    strArr2 = A01;
                                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                        A01[2] = "QK1vfch0";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits11110 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits11110;
                                                int timestampDeltaInTimeUnits11111 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits11111;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    } else {
                                        A01[2] = "tECeEFHQ";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits11112 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits11112;
                                                int timestampDeltaInTimeUnits11113 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits11113;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (db2.A08.length != 1) {
                        }
                        if (db2.A03 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        endIndex = 0;
                        i2 = 0;
                        z3 = false;
                        while (nextSampleIndex < db2.A08.length) {
                            j5 = db2.A09[nextSampleIndex];
                            if (j5 != -1) {
                                long j19 = db2.A08[nextSampleIndex];
                                long timestampTimeUnits17 = db2.A06;
                                long jA0F8 = C0664Il.A0F(j19, timestampTimeUnits17, db2.A05);
                                iA0A3 = C0664Il.A0A(jArr3, j5, true, true);
                                int iA0A6 = C0664Il.A0A(jArr3, j5 + jA0F8, z2, false);
                                endIndex += iA0A6 - iA0A3;
                                if (i2 != iA0A3) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                z3 |= z6;
                                i2 = iA0A6;
                            }
                        }
                        if (endIndex != maximumSize) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z3 | z4;
                        strArr = A01;
                        if (strArr[0].charAt(2) != strArr[5].charAt(2)) {
                            A01[2] = "orK8SNX8";
                            if (z5) {
                                long[] offsets3 = new long[endIndex];
                                jArr4 = offsets3;
                            } else {
                                jArr4 = jArr2;
                            }
                            if (z5) {
                                iArr3 = new int[endIndex];
                            } else {
                                iArr3 = iArr;
                            }
                            if (A01[2].length() == 8) {
                                String[] strArr110 = A01;
                                strArr110[4] = "JgZNmdNdmpUD";
                                strArr110[6] = "PBu5Yw4SG2Bu";
                                if (z5) {
                                    remainingTimestampOffsetChanges = 0;
                                }
                                if (z5) {
                                    editedFlags = new int[endIndex];
                                } else {
                                    editedFlags = iArr2;
                                }
                                jArr5 = new long[endIndex];
                                j3 = 0;
                                i3 = 0;
                                while (i4 < db2.A08.length) {
                                    j4 = db2.A09[i4];
                                    editDuration = db2.A08[i4];
                                    if (j4 != -1) {
                                        long jA0F9 = C0664Il.A0F(editDuration, db2.A06, db2.A05) + j4;
                                        iA0A = C0664Il.A0A(jArr3, j4, true, true);
                                        iA0A2 = C0664Il.A0A(jArr3, jA0F9, z2, false);
                                        if (z5) {
                                            int count3 = iA0A2 - iA0A;
                                            long[] timestamps7 = jArr2;
                                            System.arraycopy(timestamps7, iA0A, jArr4, i3, count3);
                                            long[] timestamps8 = iArr;
                                            int[] editedFlags4 = iArr3;
                                            System.arraycopy(timestamps8, iA0A, editedFlags4, i3, count3);
                                            long[] timestamps9 = iArr2;
                                            System.arraycopy(timestamps9, iA0A, editedFlags, i3, count3);
                                        }
                                        if (iA0A < iA0A2) {
                                        }
                                        while (iA0A < iA0A2) {
                                            jArr5[i3] = C0664Il.A0F(j3, 1000000L, db2.A05) + C0664Il.A0F(jArr3[iA0A] - j4, 1000000L, db2.A06);
                                            if (z5) {
                                                editedMaximumSize = remainingTimestampOffsetChanges;
                                                if (iArr3[i3] > editedMaximumSize) {
                                                    remainingTimestampOffsetChanges = iArr[iA0A];
                                                }
                                            }
                                            i3++;
                                            iA0A++;
                                        }
                                    }
                                    j3 += editDuration;
                                }
                                return new DE(db, jArr4, iArr3, remainingTimestampOffsetChanges, jArr5, editedFlags, C0664Il.A0F(j3, 1000000L, db2.A06));
                            }
                        }
                    }
                }
                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
            }
            if (w4.A8M()) {
                if (!A0I(492, 9, 89).equals(db.A07.A0O)) {
                    z = false;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            remainingTimestampOffsetChanges = 0;
            j = 0;
            strA0I = A0I(128, 11, 33);
            if (!z) {
                jArr2 = new long[maximumSize];
                iArr = new int[maximumSize];
                jArr3 = new long[maximumSize];
                iArr2 = new int[maximumSize];
                timestampTimeUnits2 = 0;
                i5 = 0;
                while (remainingTimestampDeltaChanges < maximumSize) {
                    while (i5 == 0) {
                        I6.A04(c0518Cr.A02());
                        timestampTimeUnits2 = c0518Cr.A02;
                        i5 = c0518Cr.A01;
                    }
                    if (iv2 != null) {
                        while (iA0H4 == 0) {
                            iA0H4 = iv2.A0H();
                            iA08 = iv2.A08();
                            iA0H5--;
                        }
                        iA0H4--;
                    }
                    jArr2[remainingTimestampDeltaChanges] = timestampTimeUnits2;
                    int timestampDeltaInTimeUnits210 = w4.ADJ();
                    iArr[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits210;
                    timestampDeltaInTimeUnits = iArr[remainingTimestampDeltaChanges];
                    nextSynchronizationSampleIndex = remainingTimestampOffsetChanges;
                    if (timestampDeltaInTimeUnits > nextSynchronizationSampleIndex) {
                        remainingTimestampOffsetChanges = iArr[remainingTimestampDeltaChanges];
                    }
                    int timestampDeltaInTimeUnits211 = iA08;
                    jArr3[remainingTimestampDeltaChanges] = j + ((long) timestampDeltaInTimeUnits211);
                    if (iv == null) {
                        timestampDeltaInTimeUnits2 = 1;
                    } else {
                        timestampDeltaInTimeUnits2 = 0;
                    }
                    iArr2[remainingTimestampDeltaChanges] = timestampDeltaInTimeUnits2;
                    if (remainingTimestampDeltaChanges == i) {
                        iArr2[remainingTimestampDeltaChanges] = 1;
                        sampleCount--;
                        if (sampleCount > 0) {
                            int timestampDeltaInTimeUnits212 = iv.A0H();
                            i = timestampDeltaInTimeUnits212 - 1;
                        }
                    }
                    int timestampDeltaInTimeUnits213 = iA0H3;
                    j += (long) timestampDeltaInTimeUnits213;
                    iA0H2--;
                    if (iA0H2 != 0) {
                    }
                    int timestampDeltaInTimeUnits214 = iArr[remainingTimestampDeltaChanges];
                    timestampTimeUnits2 += (long) timestampDeltaInTimeUnits214;
                    i5--;
                }
                j2 = j + ((long) iA08);
                if (iA0H4 == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                I6.A03(z7);
                while (iA0H5 > 0) {
                    if (iv2.A0H() == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    I6.A03(z8);
                    iv2.A08();
                    iA0H5--;
                }
                if (sampleCount == 0) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(A0I(198, 32, 71));
                    db2 = db;
                    sb6.append(db2.A00);
                    sb6.append(A0I(94, 34, 86));
                    sb6.append(sampleCount);
                    sb6.append(A0I(0, 35, 3));
                    sb6.append(iA0H2);
                    sb6.append(A0I(35, 26, 98));
                    sb6.append(i5);
                    sb6.append(A0I(61, 33, 25));
                    sb6.append(iA0H);
                    Log.w(strA0I, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(A0I(198, 32, 71));
                    db2 = db;
                    sb7.append(db2.A00);
                    sb7.append(A0I(94, 34, 86));
                    sb7.append(sampleCount);
                    sb7.append(A0I(0, 35, 3));
                    sb7.append(iA0H2);
                    sb7.append(A0I(35, 26, 98));
                    sb7.append(i5);
                    sb7.append(A0I(61, 33, 25));
                    sb7.append(iA0H);
                    Log.w(strA0I, sb7.toString());
                }
            } else {
                db2 = db;
                jArr = new long[c0518Cr.A05];
                chunkSampleCounts = new int[c0518Cr.A05];
                while (c0518Cr.A02()) {
                    jArr[c0518Cr.A00] = c0518Cr.A02;
                    chunkSampleCounts[c0518Cr.A00] = c0518Cr.A01;
                }
                C0525Cy c0525CyA03 = C0526Cz.A00(C0664Il.A05(db2.A07.A0A, db2.A07.A05), jArr, chunkSampleCounts, iA0H3);
                jArr2 = c0525CyA03.A04;
                iArr = c0525CyA03.A03;
                remainingTimestampOffsetChanges = c0525CyA03.A00;
                jArr3 = c0525CyA03.A05;
                iArr2 = c0525CyA03.A02;
                j2 = c0525CyA03.A01;
            }
            long timestampTimeUnits18 = j2;
            jA0F = C0664Il.A0F(timestampTimeUnits18, 1000000L, db2.A06);
            if (db2.A08 != null) {
                if (ct.A03()) {
                    strArr3 = A01;
                    if (strArr3[0].charAt(2) != strArr3[5].charAt(2)) {
                        String[] strArr111 = A01;
                        strArr111[1] = "0WQDc4By6ZKUv50MYhDXaKvo73wTc1oJ";
                        strArr111[7] = "m7R3atyNmMw0aUGXjhmXWAr036NwYgBK";
                    } else {
                        String[] strArr112 = A01;
                        strArr112[4] = "jqrwPGYejRDY";
                        strArr112[6] = "OhyeZO60DlaV";
                    }
                } else {
                    if (db2.A08.length == 1) {
                        j6 = db2.A09[0];
                        long j110 = db2.A08[0];
                        long timestampTimeUnits19 = db2.A06;
                        jA0F2 = j6 + C0664Il.A0F(j110, timestampTimeUnits19, db2.A05);
                        if (A0N(jArr3, j2, j6, jA0F2)) {
                            long j111 = j6 - jArr3[0];
                            long timestampTimeUnits110 = db2.A07.A0C;
                            jA0F3 = C0664Il.A0F(j111, timestampTimeUnits110, db2.A06);
                            long j112 = db2.A07.A0C;
                            long timestampTimeUnits111 = db2.A06;
                            timestampTimeUnits = C0664Il.A0F(j2 - jA0F2, j112, timestampTimeUnits111);
                            if (jA0F3 != 0) {
                                strArr2 = A01;
                                if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                    A01[2] = "QK1vfch0";
                                    if (jA0F3 <= 2147483647L) {
                                        if (timestampTimeUnits <= 2147483647L) {
                                            int timestampDeltaInTimeUnits11114 = (int) jA0F3;
                                            ct.A00 = timestampDeltaInTimeUnits11114;
                                            int timestampDeltaInTimeUnits11115 = (int) timestampTimeUnits;
                                            ct.A01 = timestampDeltaInTimeUnits11115;
                                            C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                            return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                        }
                                    }
                                } else {
                                    A01[2] = "tECeEFHQ";
                                    if (jA0F3 <= 2147483647L) {
                                        if (timestampTimeUnits <= 2147483647L) {
                                            int timestampDeltaInTimeUnits11116 = (int) jA0F3;
                                            ct.A00 = timestampDeltaInTimeUnits11116;
                                            int timestampDeltaInTimeUnits11117 = (int) timestampTimeUnits;
                                            ct.A01 = timestampDeltaInTimeUnits11117;
                                            C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                            return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                        }
                                    }
                                }
                            } else if (A01[3].charAt(8) != 'p') {
                                String[] strArr113 = A01;
                                strArr113[0] = "GiUyKgvb1y07kiuWm4Sv6lyFuYOGmq6U";
                                strArr113[5] = "fYJ91Mt5TVtKF5bzm86egGGGI715VMxk";
                                if (timestampTimeUnits != 0) {
                                    strArr2 = A01;
                                    if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                        A01[2] = "QK1vfch0";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits11118 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits11118;
                                                int timestampDeltaInTimeUnits11119 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits11119;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    } else {
                                        A01[2] = "tECeEFHQ";
                                        if (jA0F3 <= 2147483647L) {
                                            if (timestampTimeUnits <= 2147483647L) {
                                                int timestampDeltaInTimeUnits111110 = (int) jA0F3;
                                                ct.A00 = timestampDeltaInTimeUnits111110;
                                                int timestampDeltaInTimeUnits111111 = (int) timestampTimeUnits;
                                                ct.A01 = timestampDeltaInTimeUnits111111;
                                                C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                                return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                            }
                                        }
                                    }
                                }
                            } else if (timestampTimeUnits != 0) {
                                strArr2 = A01;
                                if (strArr2[0].charAt(2) != strArr2[5].charAt(2)) {
                                    A01[2] = "QK1vfch0";
                                    if (jA0F3 <= 2147483647L) {
                                        if (timestampTimeUnits <= 2147483647L) {
                                            int timestampDeltaInTimeUnits111112 = (int) jA0F3;
                                            ct.A00 = timestampDeltaInTimeUnits111112;
                                            int timestampDeltaInTimeUnits111113 = (int) timestampTimeUnits;
                                            ct.A01 = timestampDeltaInTimeUnits111113;
                                            C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                            return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                        }
                                    }
                                } else {
                                    A01[2] = "tECeEFHQ";
                                    if (jA0F3 <= 2147483647L) {
                                        if (timestampTimeUnits <= 2147483647L) {
                                            int timestampDeltaInTimeUnits111114 = (int) jA0F3;
                                            ct.A00 = timestampDeltaInTimeUnits111114;
                                            int timestampDeltaInTimeUnits111115 = (int) timestampTimeUnits;
                                            ct.A01 = timestampDeltaInTimeUnits111115;
                                            C0664Il.A0a(jArr3, 1000000L, db2.A06);
                                            return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (db2.A08.length != 1) {
                    }
                    if (db2.A03 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    endIndex = 0;
                    i2 = 0;
                    z3 = false;
                    while (nextSampleIndex < db2.A08.length) {
                        j5 = db2.A09[nextSampleIndex];
                        if (j5 != -1) {
                            long j113 = db2.A08[nextSampleIndex];
                            long timestampTimeUnits112 = db2.A06;
                            long jA0F10 = C0664Il.A0F(j113, timestampTimeUnits112, db2.A05);
                            iA0A3 = C0664Il.A0A(jArr3, j5, true, true);
                            int iA0A7 = C0664Il.A0A(jArr3, j5 + jA0F10, z2, false);
                            endIndex += iA0A7 - iA0A3;
                            if (i2 != iA0A3) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z3 |= z6;
                            i2 = iA0A7;
                        }
                    }
                    if (endIndex != maximumSize) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z3 | z4;
                    strArr = A01;
                    if (strArr[0].charAt(2) != strArr[5].charAt(2)) {
                        A01[2] = "orK8SNX8";
                        if (z5) {
                            long[] offsets4 = new long[endIndex];
                            jArr4 = offsets4;
                        } else {
                            jArr4 = jArr2;
                        }
                        if (z5) {
                            iArr3 = new int[endIndex];
                        } else {
                            iArr3 = iArr;
                        }
                        if (A01[2].length() == 8) {
                            String[] strArr114 = A01;
                            strArr114[4] = "JgZNmdNdmpUD";
                            strArr114[6] = "PBu5Yw4SG2Bu";
                            if (z5) {
                                remainingTimestampOffsetChanges = 0;
                            }
                            if (z5) {
                                editedFlags = new int[endIndex];
                            } else {
                                editedFlags = iArr2;
                            }
                            jArr5 = new long[endIndex];
                            j3 = 0;
                            i3 = 0;
                            while (i4 < db2.A08.length) {
                                j4 = db2.A09[i4];
                                editDuration = db2.A08[i4];
                                if (j4 != -1) {
                                    long jA0F11 = C0664Il.A0F(editDuration, db2.A06, db2.A05) + j4;
                                    iA0A = C0664Il.A0A(jArr3, j4, true, true);
                                    iA0A2 = C0664Il.A0A(jArr3, jA0F11, z2, false);
                                    if (z5) {
                                        int count4 = iA0A2 - iA0A;
                                        long[] timestamps10 = jArr2;
                                        System.arraycopy(timestamps10, iA0A, jArr4, i3, count4);
                                        long[] timestamps11 = iArr;
                                        int[] editedFlags5 = iArr3;
                                        System.arraycopy(timestamps11, iA0A, editedFlags5, i3, count4);
                                        long[] timestamps12 = iArr2;
                                        System.arraycopy(timestamps12, iA0A, editedFlags, i3, count4);
                                    }
                                    if (iA0A < iA0A2) {
                                    }
                                    while (iA0A < iA0A2) {
                                        jArr5[i3] = C0664Il.A0F(j3, 1000000L, db2.A05) + C0664Il.A0F(jArr3[iA0A] - j4, 1000000L, db2.A06);
                                        if (z5) {
                                            editedMaximumSize = remainingTimestampOffsetChanges;
                                            if (iArr3[i3] > editedMaximumSize) {
                                                remainingTimestampOffsetChanges = iArr[iA0A];
                                            }
                                        }
                                        i3++;
                                        iA0A++;
                                    }
                                }
                                j3 += editDuration;
                            }
                            return new DE(db, jArr4, iArr3, remainingTimestampOffsetChanges, jArr5, editedFlags, C0664Il.A0F(j3, 1000000L, db2.A06));
                        }
                    }
                }
            }
            C0664Il.A0a(jArr3, 1000000L, db2.A06);
            return new DE(db, jArr2, iArr, remainingTimestampOffsetChanges, jArr3, iArr2, jA0F);
        }
        throw new RuntimeException();
    }

    public static Metadata A0F(W6 w6, boolean z) {
        if (z) {
            return null;
        }
        IV iv = w6.A00;
        iv.A0Y(8);
        while (iv.A04() >= 8) {
            int iA06 = iv.A06();
            int iA08 = iv.A08();
            int iA09 = iv.A08();
            int atomType = AbstractC0517Cq.A0g;
            if (iA09 == atomType) {
                iv.A0Y(iA06);
                return A0H(iv, iA06 + iA08);
            }
            int atomType2 = iA08 - 8;
            iv.A0Z(atomType2);
        }
        return null;
    }

    public static Metadata A0G(IV iv, int i) {
        iv.A0Z(8);
        ArrayList arrayList = new ArrayList();
        while (iv.A06() < i) {
            Metadata.Entry entryA01 = D3.A01(iv);
            if (entryA01 != null) {
                arrayList.add(entryA01);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata A0H(IV iv, int i) {
        iv.A0Z(12);
        while (iv.A06() < i) {
            int iA06 = iv.A06();
            int iA08 = iv.A08();
            int iA09 = iv.A08();
            int atomType = AbstractC0517Cq.A0Z;
            if (iA09 == atomType) {
                iv.A0Y(iA06);
                return A0G(iv, iA06 + iA08);
            }
            int atomType2 = iA08 - 8;
            iv.A0Z(atomType2);
        }
        return null;
    }

    public static void A0K(IV iv, int i, int i2, int i3, int i4, int width, DrmInitData drmInitData, C0520Ct c0520Ct, int childPosition) throws AS {
        DrmInitData drmInitDataA02 = drmInitData;
        int stereoMode = i;
        iv.A0Y(i2 + 8 + 8);
        iv.A0Z(16);
        int iA0I = iv.A0I();
        int iA0I2 = iv.A0I();
        boolean z = false;
        float fA00 = 1.0f;
        iv.A0Z(50);
        int iA06 = iv.A06();
        int height = AbstractC0517Cq.A0R;
        if (stereoMode == height) {
            Pair<Integer, DC> pairA09 = A09(iv, i2, i3);
            if (pairA09 != null) {
                stereoMode = ((Integer) pairA09.first).intValue();
                if (drmInitDataA02 == null) {
                    drmInitDataA02 = null;
                } else {
                    drmInitDataA02 = drmInitDataA02.A02(((DC) pairA09.second).A02);
                }
                c0520Ct.A03[childPosition] = (DC) pairA09.second;
            }
            iv.A0Y(iA06);
        }
        List<byte[]> listSingletonList = null;
        String strA0I = null;
        byte[] bArrA0O = null;
        if (A01[2].length() != 8) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[4] = "nt1AbbZdLf7H";
        strArr[6] = "te59XVvfeUPr";
        int i5 = -1;
        while (iA06 - i2 < i3) {
            iv.A0Y(iA06);
            int iA07 = iv.A06();
            int iA08 = iv.A08();
            if (iA08 == 0 && iv.A06() - i2 == i3) {
                break;
            }
            I6.A05(iA08 > 0, A0I(574, 32, 45));
            int iA09 = iv.A08();
            if (iA09 == AbstractC0517Cq.A08) {
                I6.A04(strA0I == null);
                strA0I = A0I(710, 9, 84);
                iv.A0Y(iA07 + 8);
                C0666In c0666InA00 = C0666In.A00(iv);
                listSingletonList = c0666InA00.A04;
                c0520Ct.A00 = c0666InA00.A02;
                if (!z) {
                    fA00 = c0666InA00.A00;
                }
            } else if (iA09 == AbstractC0517Cq.A0Y) {
                I6.A04(strA0I == null);
                strA0I = A0I(719, 10, 122);
                iv.A0Y(iA07 + 8);
                C0670It c0670ItA00 = C0670It.A00(iv);
                listSingletonList = c0670ItA00.A01;
                c0520Ct.A00 = c0670ItA00.A00;
            } else if (iA09 == AbstractC0517Cq.A1U) {
                I6.A04(strA0I == null);
                strA0I = stereoMode == AbstractC0517Cq.A1S ? A0I(729, 19, 27) : A0I(748, 19, 50);
            } else if (iA09 == AbstractC0517Cq.A0D) {
                I6.A04(strA0I == null);
                if (A01[3].charAt(8) != 'p') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[4] = "qKPn33WXRD1J";
                strArr2[6] = "UtAkzKHIBavs";
                strA0I = A0I(700, 10, 59);
            } else if (iA09 == AbstractC0517Cq.A0S) {
                I6.A04(strA0I == null);
                Pair<String, byte[]> pairA07 = A07(iv, iA07);
                strA0I = (String) pairA07.first;
                listSingletonList = Collections.singletonList(pairA07.second);
            } else if (iA09 == AbstractC0517Cq.A0p) {
                fA00 = A00(iv, iA07);
                z = true;
            } else if (iA09 == AbstractC0517Cq.A1F) {
                bArrA0O = A0O(iv, iA07, iA08);
            } else if (iA09 == AbstractC0517Cq.A15) {
                int iA0E = iv.A0E();
                iv.A0Z(3);
                if (iA0E == 0) {
                    int iA0E2 = iv.A0E();
                    if (iA0E2 == 0) {
                        i5 = 0;
                    } else if (iA0E2 == 1) {
                        i5 = 1;
                    } else if (iA0E2 != 2) {
                        if (iA0E2 == 3) {
                            i5 = 3;
                        }
                    } else {
                        i5 = 2;
                    }
                }
            }
            iA06 += iA08;
        }
        if (strA0I == null) {
            return;
        }
        c0520Ct.A02 = Format.A04(Integer.toString(i4), strA0I, null, -1, -1, iA0I, iA0I2, -1.0f, listSingletonList, width, fA00, bArrA0O, i5, null, drmInitDataA02);
    }

    public static void A0L(IV iv, int i, int i2, int i3, int i4, String str, C0520Ct c0520Ct) throws AS {
        String strA0I;
        iv.A0Y(i2 + 8 + 8);
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i == AbstractC0517Cq.A02) {
            strA0I = A0I(295, 20, 125);
        } else if (i == AbstractC0517Cq.A1O) {
            strA0I = A0I(388, 28, 56);
            int i5 = (i3 - 8) - 8;
            byte[] bArr = new byte[i5];
            iv.A0c(bArr, 0, i5);
            listSingletonList = Collections.singletonList(bArr);
        } else if (i == AbstractC0517Cq.A1W) {
            strA0I = A0I(367, 21, 68);
        } else if (i == AbstractC0517Cq.A18) {
            strA0I = A0I(295, 20, 125);
            j = 0;
        } else if (i == AbstractC0517Cq.A09) {
            strA0I = A0I(342, 25, 79);
            c0520Ct.A01 = 1;
        } else {
            throw new IllegalStateException();
        }
        c0520Ct.A02 = Format.A09(Integer.toString(i4), strA0I, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    public static void A0M(IV iv, int i, int i2, int i3, int channelCount, String str, boolean z, DrmInitData drmInitData, C0520Ct c0520Ct, int i4) throws AS {
        int childAtomType;
        int childPosition;
        String strA0I;
        int sampleRate;
        int sampleRate2;
        int sampleRate3;
        int sampleRate4;
        int sampleRate5;
        int sampleRate6;
        int sampleRate7;
        int sampleRate8;
        int sampleRate9;
        int sampleRate10;
        int sampleRate11;
        byte[] bArr;
        int iA08;
        boolean z2;
        int iA09;
        int iA03;
        DrmInitData drmInitDataA02 = drmInitData;
        int iIntValue = i;
        iv.A0Y(i2 + 8 + 8);
        int iA0I = 0;
        if (z) {
            iA0I = iv.A0I();
            iv.A0Z(6);
        } else {
            iv.A0Z(8);
        }
        if (iA0I == 0 || iA0I == 1) {
            childAtomType = iv.A0I();
            iv.A0Z(6);
            childPosition = iv.A0F();
            if (iA0I == 1) {
                iv.A0Z(16);
            }
        } else if (iA0I == 2) {
            iv.A0Z(16);
            childPosition = (int) Math.round(iv.A03());
            childAtomType = iv.A0H();
            iv.A0Z(20);
        } else {
            return;
        }
        int atomType = iv.A06();
        if (iIntValue == AbstractC0517Cq.A0Q) {
            Pair<Integer, DC> pairA09 = A09(iv, i2, i3);
            if (pairA09 != null) {
                iIntValue = ((Integer) pairA09.first).intValue();
                if (drmInitDataA02 == null) {
                    drmInitDataA02 = null;
                } else {
                    Object obj = pairA09.second;
                    String[] strArr = A01;
                    String str2 = strArr[1];
                    String str3 = strArr[7];
                    int sampleRate12 = str2.charAt(19);
                    if (sampleRate12 == str3.charAt(19)) {
                        A01[3] = "pOqul1QRpDZUg5bU2yQQaQp61y123VtO";
                        drmInitDataA02 = drmInitDataA02.A02(((DC) obj).A02);
                    }
                }
                c0520Ct.A03[i4] = (DC) pairA09.second;
            }
            iv.A0Y(atomType);
            strA0I = null;
            if (iIntValue == AbstractC0517Cq.A04) {
                strA0I = A0I(426, 9, 31);
            } else {
                sampleRate = AbstractC0517Cq.A0M;
                if (iIntValue == sampleRate) {
                    strA0I = A0I(457, 10, 8);
                } else {
                    sampleRate2 = AbstractC0517Cq.A0I;
                    if (iIntValue == sampleRate2) {
                        strA0I = A0I(IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE, 13, 63);
                    } else {
                        sampleRate3 = AbstractC0517Cq.A0K;
                        if (iIntValue != sampleRate3) {
                            sampleRate4 = AbstractC0517Cq.A0L;
                            if (iIntValue == sampleRate4) {
                                strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 70);
                            } else {
                                sampleRate5 = AbstractC0517Cq.A0J;
                                if (iIntValue == sampleRate5) {
                                    strA0I = A0I(530, 28, 10);
                                } else {
                                    sampleRate6 = AbstractC0517Cq.A0v;
                                    if (iIntValue == sampleRate6) {
                                        strA0I = A0I(416, 10, 25);
                                    } else {
                                        sampleRate7 = AbstractC0517Cq.A0w;
                                        if (iIntValue == sampleRate7) {
                                            strA0I = A0I(445, 12, 124);
                                        } else {
                                            sampleRate8 = AbstractC0517Cq.A0a;
                                            if (iIntValue != sampleRate8) {
                                                sampleRate9 = AbstractC0517Cq.A14;
                                                if (iIntValue == sampleRate9) {
                                                    strA0I = A0I(492, 9, 89);
                                                } else {
                                                    sampleRate10 = AbstractC0517Cq.A03;
                                                    if (iIntValue == sampleRate10) {
                                                        strA0I = A0I(482, 10, 92);
                                                    } else {
                                                        sampleRate11 = AbstractC0517Cq.A05;
                                                        if (iIntValue == sampleRate11) {
                                                            strA0I = A0I(435, 10, 88);
                                                        }
                                                    }
                                                }
                                            } else {
                                                strA0I = A0I(492, 9, 89);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 70);
                        }
                    }
                }
            }
            bArr = null;
            while (atomType - i2 < i3) {
                iv.A0Y(atomType);
                iA08 = iv.A08();
                if (iA08 > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                I6.A05(z2, A0I(574, 32, 45));
                iA09 = iv.A08();
                if (iA09 != AbstractC0517Cq.A0S) {
                    if (iA09 == AbstractC0517Cq.A0S) {
                        iA03 = atomType;
                    } else {
                        iA03 = A03(iv, atomType, iA08);
                    }
                    if (iA03 != -1) {
                        Pair<String, byte[]> pairA07 = A07(iv, iA03);
                        strA0I = (String) pairA07.first;
                        bArr = (byte[]) pairA07.second;
                        if (A0I(467, 15, 48).equals(strA0I)) {
                            Pair<Integer, Integer> pairA03 = IA.A03(bArr);
                            childPosition = ((Integer) pairA03.first).intValue();
                            childAtomType = ((Integer) pairA03.second).intValue();
                        }
                    }
                } else {
                    if (iA09 == AbstractC0517Cq.A0S) {
                        iA03 = atomType;
                    } else {
                        iA03 = A03(iv, atomType, iA08);
                    }
                    if (iA03 != -1) {
                        Pair<String, byte[]> pairA08 = A07(iv, iA03);
                        strA0I = (String) pairA08.first;
                        bArr = (byte[]) pairA08.second;
                        if (A0I(467, 15, 48).equals(strA0I)) {
                            Pair<Integer, Integer> pairA04 = IA.A03(bArr);
                            childPosition = ((Integer) pairA04.first).intValue();
                            childAtomType = ((Integer) pairA04.second).intValue();
                        }
                    }
                }
                atomType += iA08;
            }
            if (c0520Ct.A02 == null) {
                return;
            } else {
                return;
            }
        }
        strA0I = null;
        if (iIntValue == AbstractC0517Cq.A04) {
            strA0I = A0I(426, 9, 31);
        } else {
            sampleRate = AbstractC0517Cq.A0M;
            if (iIntValue == sampleRate) {
                strA0I = A0I(457, 10, 8);
            } else {
                sampleRate2 = AbstractC0517Cq.A0I;
                if (iIntValue == sampleRate2) {
                    strA0I = A0I(IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE, 13, 63);
                } else {
                    sampleRate3 = AbstractC0517Cq.A0K;
                    if (iIntValue != sampleRate3) {
                        sampleRate4 = AbstractC0517Cq.A0L;
                        if (iIntValue == sampleRate4) {
                            strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 70);
                        } else {
                            sampleRate5 = AbstractC0517Cq.A0J;
                            if (iIntValue == sampleRate5) {
                                strA0I = A0I(530, 28, 10);
                            } else {
                                sampleRate6 = AbstractC0517Cq.A0v;
                                if (iIntValue == sampleRate6) {
                                    strA0I = A0I(416, 10, 25);
                                } else {
                                    sampleRate7 = AbstractC0517Cq.A0w;
                                    if (iIntValue == sampleRate7) {
                                        strA0I = A0I(445, 12, 124);
                                    } else {
                                        sampleRate8 = AbstractC0517Cq.A0a;
                                        if (iIntValue != sampleRate8) {
                                            sampleRate9 = AbstractC0517Cq.A14;
                                            if (iIntValue == sampleRate9) {
                                                strA0I = A0I(492, 9, 89);
                                            } else {
                                                sampleRate10 = AbstractC0517Cq.A03;
                                                if (iIntValue == sampleRate10) {
                                                    strA0I = A0I(482, 10, 92);
                                                } else {
                                                    sampleRate11 = AbstractC0517Cq.A05;
                                                    if (iIntValue == sampleRate11) {
                                                        strA0I = A0I(435, 10, 88);
                                                    }
                                                }
                                            }
                                        } else {
                                            strA0I = A0I(492, 9, 89);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        strA0I = A0I(IronSourceConstants.INIT_COMPLETE, 16, 70);
                    }
                }
            }
        }
        bArr = null;
        while (atomType - i2 < i3) {
            iv.A0Y(atomType);
            iA08 = iv.A08();
            if (iA08 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            I6.A05(z2, A0I(574, 32, 45));
            iA09 = iv.A08();
            if (iA09 != AbstractC0517Cq.A0S || (z && iA09 == AbstractC0517Cq.A1V)) {
                if (iA09 == AbstractC0517Cq.A0S) {
                    iA03 = atomType;
                } else {
                    iA03 = A03(iv, atomType, iA08);
                }
                if (iA03 != -1) {
                    Pair<String, byte[]> pairA010 = A07(iv, iA03);
                    strA0I = (String) pairA010.first;
                    bArr = (byte[]) pairA010.second;
                    if (A0I(467, 15, 48).equals(strA0I)) {
                        Pair<Integer, Integer> pairA05 = IA.A03(bArr);
                        childPosition = ((Integer) pairA05.first).intValue();
                        childAtomType = ((Integer) pairA05.second).intValue();
                    }
                }
            } else if (iA09 == AbstractC0517Cq.A0E) {
                int i5 = atomType + 8;
                if (A01[3].charAt(8) == 'p') {
                    String[] strArr2 = A01;
                    strArr2[0] = "HYOwJoQ2L6umAwimTza29CMlFS3ISf2h";
                    strArr2[5] = "FglgDO1LYQ1bVlWfctdCtrgF4dzfBOT4";
                    iv.A0Y(i5);
                    c0520Ct.A02 = C0483Ax.A07(iv, Integer.toString(channelCount), str, drmInitDataA02);
                }
            } else if (iA09 == AbstractC0517Cq.A0H) {
                iv.A0Y(atomType + 8);
                c0520Ct.A02 = C0483Ax.A08(iv, Integer.toString(channelCount), str, drmInitDataA02);
            } else if (iA09 == AbstractC0517Cq.A0G) {
                c0520Ct.A02 = Format.A07(Integer.toString(channelCount), strA0I, null, -1, -1, childAtomType, childPosition, null, drmInitDataA02, 0, str);
            } else if (iA09 == AbstractC0517Cq.A05) {
                bArr = new byte[iA08];
                iv.A0Y(atomType);
                iv.A0c(bArr, 0, iA08);
            }
            atomType += iA08;
        }
        if (c0520Ct.A02 == null || strA0I == null) {
            return;
        }
        int i6 = A0I(492, 9, 89).equals(strA0I) ? 2 : -1;
        String mimeType = Integer.toString(channelCount);
        c0520Ct.A02 = Format.A06(mimeType, strA0I, null, -1, -1, childAtomType, childPosition, i6, bArr != null ? Collections.singletonList(bArr) : null, drmInitDataA02, 0, str);
        return;
        throw new RuntimeException();
    }

    public static boolean A0N(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        int latestDelayIndex = C0664Il.A06(3, 0, length);
        return jArr[0] <= j2 && j2 < jArr[latestDelayIndex] && jArr[C0664Il.A06(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }

    public static byte[] A0O(IV iv, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            iv.A0Y(i3);
            int iA08 = iv.A08();
            if (iv.A08() == AbstractC0517Cq.A0q) {
                return Arrays.copyOfRange(iv.A00, i3, i3 + iA08);
            }
            i3 += iA08;
        }
        return null;
    }
}
