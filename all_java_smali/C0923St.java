package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.St, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0923St implements InterfaceC0772Mw {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{50, 62, 60, 127, 55, 48, 50, 52, 51, 62, 62, 58, 127, 48, 53, 34, 127, 56, 63, 37, 52, 35, 34, 37, 56, 37, 56, 48, 61, 127, 50, 61, 56, 50, 58, 52, 53, 103, 107, 105, 42, 98, 101, 103, 97, 102, 107, 107, 111, 42, 101, 96, 119, 42, 109, 106, 112, 97, 118, 119, 112, 109, 112, 109, 101, 104, 42, 97, 118, 118, 107, 118, 54, 58, 56, 123, 51, 52, 54, 48, 55, 58, 58, 62, 123, 52, 49, 38, 123, 60, 59, 33, 48, 39, 38, 33, 60, 33, 60, 52, 57, 123, 51, 60, 59, 60, 38, 61, 10, 52, 54, 33, 60, 35, 60, 33, 44, 66, 78, 76, Ascii.SI, 71, SignedBytes.MAX_POWER_OF_TWO, 66, 68, 67, 78, 78, 74, Ascii.SI, SignedBytes.MAX_POWER_OF_TWO, 69, 82, Ascii.SI, 72, 79, 85, 68, 83, 82, 85, 72, 85, 72, SignedBytes.MAX_POWER_OF_TWO, 77, Ascii.SI, 72, 76, 81, 83, 68, 82, 82, 72, 78, 79, Ascii.SI, 77, 78, 70, 70, 68, 69, Ascii.GS, 17, 19, 80, Ascii.CAN, Ascii.US, Ascii.GS, Ascii.ESC, Ascii.FS, 17, 17, Ascii.NAK, 80, Ascii.US, Ascii.SUB, Ascii.CR, 80, Ascii.ETB, Ascii.DLE, 10, Ascii.ESC, Ascii.FF, Ascii.CR, 10, Ascii.ETB, 10, Ascii.ETB, Ascii.US, Ascii.DC2, 80, Ascii.FF, Ascii.ESC, 9, Ascii.US, Ascii.FF, Ascii.SUB, 32, 44, 46, 109, 37, 34, 32, 38, 33, 44, 44, 40, 109, 34, 39, 48, 109, 42, 45, 55, 38, 49, 48, 55, 42, 55, 42, 34, 47, 109, 49, 38, 52, 34, 49, 39, Ascii.FS, 48, 38, 49, 53, 38, 49, Ascii.FS, 37, 34, 42, 47, 54, 49, 38, 10, 6, 4, 71, Ascii.SI, 8, 10, Ascii.FF, Ascii.VT, 6, 6, 2, 71, 8, Ascii.CR, Ascii.SUB, 71, 0, 7, Ascii.GS, Ascii.FF, Ascii.ESC, Ascii.SUB, Ascii.GS, 0, Ascii.GS, 0, 8, 5, 71, Ascii.ESC, Ascii.FF, Ascii.RS, 8, Ascii.ESC, Ascii.CR, 54, Ascii.SUB, Ascii.FF, Ascii.ESC, Ascii.US, Ascii.FF, Ascii.ESC, 54, Ascii.SUB, Ascii.FS, 10, 10, Ascii.FF, Ascii.SUB, Ascii.SUB};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A5X() {
        return A00(164, 36, 13);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A60() {
        return A00(0, 37, 34);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A6Q() {
        return A00(72, 45, 38);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A6V() {
        return A00(37, 35, 119);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A6i() {
        return A00(117, 47, 82);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A76() {
        return AdPlacementType.INTERSTITIAL.toString();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A7L() {
        return A00(200, 51, 48);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0772Mw
    public final String A7M() {
        return A00(251, 51, 26);
    }
}
