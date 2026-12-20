package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public enum EnumC0822Ow {
    A09(A01(291, 10, 1)),
    A0D(A01(332, 24, 83)),
    A03(A01(225, 13, 43)),
    A06(A01(262, 18, 2)),
    A05(A01(243, 19, 76)),
    A0C(A01(322, 10, 93)),
    A0E(A01(356, 3, 39)),
    A04(A01(238, 5, 40)),
    A08(A01(285, 6, 105)),
    A0G(A01(369, 10, 12)),
    A0K(A01(411, 15, 121)),
    A07(A01(280, 5, 19)),
    A0F(A01(359, 10, 96)),
    A0B(A01(312, 10, 13)),
    A0L(A01(426, 10, 38)),
    A0I(A01(390, 10, 14)),
    A0H(A01(379, 11, 20)),
    A0N(A01(436, 12, 20)),
    A0J(A01(400, 11, 16)),
    A0A(A01(301, 11, 81)),
    A0M(A01(0, 0, 107));

    public static byte[] A01;
    public final String A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-21, -12, -9, -5, -19, 7, -22, -6, -9, -1, -5, -19, -6, -44, -43, -46, -27, -41, -82, -77, -67, -85, -84, -74, -81, -55, -84, -85, -83, -75, -55, -84, -65, -66, -66, -71, -72, -25, -16, -29, -28, -18, -25, 1, -28, -29, -27, -19, 1, -28, -9, -10, -10, -15, -16, -40, -27, -27, -30, -27, -12, 3, -4, -4, -13, -6, Ascii.CAN, 17, Ascii.RS, Ascii.DC4, Ascii.FS, Ascii.NAK, 47, 19, 36, 17, -41, -48, -35, -45, -37, -44, -18, -43, -47, -31, -27, -62, -61, -66, -65, -39, -48, -61, -66, -65, -55, Ascii.NAK, Ascii.EM, Ascii.FS, Ascii.RS, 17, Ascii.US, Ascii.US, Ascii.NAK, Ascii.ESC, Ascii.SUB, Ascii.CAN, Ascii.CR, 33, Ascii.SUB, Ascii.SI, Ascii.DC4, 43, Ascii.CR, Ascii.DLE, 43, Ascii.RS, 17, Ascii.FS, Ascii.ESC, Ascii.RS, 32, Ascii.NAK, Ascii.SUB, 19, Ascii.EM, Ascii.FS, Ascii.DC4, -21, -13, -14, -29, -3, -12, -25, -30, -29, -19, -29, -38, -20, -12, -37, -22, -29, -29, -38, -31, -31, -46, -26, -28, -42, -16, -25, -38, -43, -42, -32, -23, -27, -38, -14, -8, -17, -30, -35, -34, -24, -29, -42, -46, -43, -16, -28, -27, -29, -38, -33, -40, -18, -31, -13, -35, -18, -32, -5, -33, -21, -23, -20, -24, -31, -16, -31, Ascii.GS, Ascii.NAK, 19, Ascii.SUB, 41, 32, 19, Ascii.SO, Ascii.SI, Ascii.EM, 1, -6, -9, -6, -5, 3, -6, -71, -76, -85, -74, -89, -63, -75, -74, -76, -85, -80, -87, -22, -13, -10, -6, -20, -26, -23, -7, -10, -2, -6, -20, -7, -24, -23, -26, -7, -21, Ascii.FF, 17, Ascii.ESC, 9, 10, Ascii.DC4, Ascii.CR, 7, 10, 9, Ascii.VT, 19, 7, 10, Ascii.GS, Ascii.FS, Ascii.FS, Ascii.ETB, Ascii.SYN, -61, -52, -65, -64, -54, -61, -67, -64, -65, -63, -55, -67, -64, -45, -46, -46, -51, -52, -44, -31, -31, -34, -31, 43, 58, 51, 51, 42, 49, -59, -66, -53, -63, -55, -62, -68, -64, -47, -66, Ascii.NAK, Ascii.SO, Ascii.ESC, 17, Ascii.EM, Ascii.DC2, Ascii.FF, 19, Ascii.SI, Ascii.US, 35, -47, -46, -51, -50, -56, -33, -46, -51, -50, -40, 34, 38, 41, 43, Ascii.RS, 44, 44, 34, 40, 39, Ascii.ESC, Ascii.DLE, 36, Ascii.GS, Ascii.DC2, Ascii.ETB, Ascii.SO, Ascii.DLE, 19, Ascii.SO, 33, Ascii.DC4, Ascii.US, Ascii.RS, 33, 35, Ascii.CAN, Ascii.GS, Ascii.SYN, Ascii.SO, Ascii.NAK, Ascii.ESC, Ascii.RS, 38, -17, -14, -22, 41, 49, 48, 33, Ascii.ESC, 50, 37, 32, 33, 43, -42, -51, -33, -57, -50, -35, -42, -42, -51, -44, -32, -47, -27, -29, -43, -49, -26, -39, -44, -43, -33, -38, -42, -53, -29, -55, -32, -45, -50, -49, -39, -34, -47, -51, -48, -53, -33, -32, -34, -43, -38, -45, 71, 58, 76, 54, 71, 57, 52, 56, 68, 66, 69, 65, 58, 73, 58, -11, -19, -21, -14, -31, -8, -21, -26, -25, -15, -25, -30, -39, -28, -43, -49, -29, -28, -30, -39, -34, -41};
    }

    static {
        A02();
    }

    EnumC0822Ow(String str) {
        this.A00 = str;
    }

    public static EnumC0822Ow A00(String str) {
        for (EnumC0822Ow enumC0822Ow : values()) {
            if (enumC0822Ow.A00.equalsIgnoreCase(str)) {
                return enumC0822Ow;
            }
        }
        return A0M;
    }
}
