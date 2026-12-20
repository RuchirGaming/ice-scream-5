package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9D, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C9D {
    public static HashMap<String, String> A00;
    public static byte[] A01;
    public static String[] A02 = {"khEJJSEBeZAj3OAxCgzNidlYCZn1WdrQ", "WigI19L", "nVQbXZzkIzZCm6ed4Wwsa9gCOy", "HTplkKsJZ28QwTvwNKGrQ1qXfC2z", "xAVvuzXwzMicNcIETZjP5vM2paYATPUF", "ZQBu7F3mQUfNW6aD", "dGQdYWCLx", "hFrznfqGyDFETBry94BNLT7Zi42G"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A01 = new byte[]{63, 46, 46, 60, 43, 55, 50, 58, 118, 103, 103, 121, 118, 122, 114, Ascii.ESC, 10, 10, Ascii.FF, Ascii.US, 8, 9, Ascii.CR, 34, 40, 62, 35, 37, 40, 32, 55, 44, 38, 46, 39, Ascii.CR, Ascii.SI, 4, 5, Ascii.FF, 53, 41, 121, 101, 96, 115, 100, 101, 114, 101, 106, 126, 105, 102, 114, 123, 104, 127, 126, 100, 98, 99, 1, Ascii.ETB, 1, 1, Ascii.ESC, Ascii.GS, Ascii.FS, Ascii.CR, Ascii.ESC, Ascii.SYN, 53, 58, 48, 38, 59, 61, 48};
    }

    static {
        A03();
    }

    public static synchronized Map<String, String> A01(C8J c8j) {
        if (A00 != null) {
            return new HashMap(A00);
        }
        A00 = new HashMap<>();
        A00.put(A00(29, 6, 7), c8j.getPackageName());
        A02(c8j, A00);
        HashMap map = new HashMap(A00);
        if (A02[6].length() != 9) {
            throw new RuntimeException();
        }
        A02[4] = "csszmLyTseT6qvLdDZ4XLWwozasc9BBN";
        return map;
    }

    public static synchronized Map<String, String> A02(C8J c8j, Map<String, String> map) {
        map.put(A00(48, 3, 68), A00(72, 7, 49));
        map.put(A00(51, 11, 72), c8j.A03().A7f());
        map.put(A00(40, 2, 31), A00(22, 7, 41));
        map.put(A00(42, 6, 83), C04318w.A03);
        C04318w c04318w = new C04318w(c8j);
        map.put(A00(15, 7, 63), c04318w.A05());
        map.put(A00(8, 7, 82), c04318w.A04());
        map.put(A00(0, 8, 27), String.valueOf(c04318w.A03()));
        map.put(A00(35, 5, 37), c04318w.A09());
        map.put(A00(62, 10, 55), c8j.A07().A02());
        return map;
    }
}
