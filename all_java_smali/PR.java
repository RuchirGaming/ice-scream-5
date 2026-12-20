package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class PR {
    public static byte[] A00;
    public static String[] A01 = {"FlapraKYinr7Nj6zb2x", "Je7Oc75DeV26JYLGdoAYQBFZl5wXaWlc", "6eSxJX", "aEepWtzNMaW6JZj4waJ23HNf2aIS7LoC", "JwlyhY0m7wRpvvwBZvP15fqQyn91MpTE", "PlE1oLNOrYKtW3AWK6zlObYGaKJphnE8", "QTcNGp4T1DOVQL9", "izKSydL2onnSjNYNNJlTpUx2BXz"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 93);
            String[] strArr = A01;
            if (strArr[3].charAt(25) == strArr[4].charAt(25)) {
                throw new RuntimeException();
            }
            A01[7] = "ZkkNqMbSq2X5uLLX3N";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ascii.DC2, 10, 17, 10, Ascii.CR, -38, 7, -3, Ascii.VT, 8, 2, -3, 34, 49, 49, 32, 47, 34, 46, 38, 42, 43, 60, 47, 41, 43, 37, 51, 53, 42, 43, 50, 69, 72, 60, 58, 69, 62, 50, 54, 33, 37, 17, 40, Ascii.ETB, 36, -14, -29, -12, -10, -16, -25, -12, -31, -25, -16, -26, -14, -15, -21, -16, -10, 10, 6, -5, 19, -5, -4, 6, -1, -7, 8, -5, 7, -1, -22, -38, -23, -36, -36, -27, -42, -33, -36, -32, -34, -33, -21, -48, -64, -49, -62, -62, -53, -68, -44, -58, -63, -47, -59, Ascii.CR, -2, 5, -7, Ascii.DLE, -1, Ascii.FF, Ascii.CR, 3, 9, 8, 1, -13, 1, 1, -9, -3, -4, -19, -9, -14};
    }

    static {
        A02();
    }

    public static Map<String, String> A01(C8J c8j, String str, String str2) {
        HashMap map = new HashMap();
        C04318w c04318w = new C04318w(c8j);
        int i = c8j.getResources().getDisplayMetrics().widthPixels;
        int i2 = c8j.getResources().getDisplayMetrics().heightPixels;
        map.put(A00(111, 10, 49), c8j.A07().A02());
        map.put(A00(62, 13, 61), str2);
        map.put(A00(46, 16, 37), str);
        map.put(A00(20, 12, 105), String.valueOf(c04318w.A08()));
        map.put(A00(88, 12, 0), String.valueOf((int) (i / LY.A00)));
        map.put(A00(75, 13, 26), String.valueOf((int) (i2 / LY.A00)));
        map.put(A00(38, 2, 102), A00(5, 7, 60));
        map.put(A00(40, 6, 85), C04318w.A03);
        map.put(A00(32, 6, 124), Locale.getDefault().toString());
        map.put(A00(100, 11, 61), A00(0, 5, 127));
        map.put(A00(12, 8, 100), c04318w.A04());
        return map;
    }
}
