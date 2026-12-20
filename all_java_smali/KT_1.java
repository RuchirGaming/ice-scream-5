package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class KT {
    public static Map<String, Long> A00;
    public static Map<String, Long> A01;
    public static Map<String, String> A02;

    @SuppressLint({"NotWrittenPrivateField"})
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"WcKxqk7L6BbuUQ1o7qmtmX6WSmYBceUW", "BgR1wHMut0LLHWxcn1vNnqjOmnDpA7yk", "nofrFHfyJT7pmG0QketyEOeNZ4PDBNqx", "tJ6rTzDc1vJYhzSuFM6hiX1fKi0tAXSV", "zeDIr51bIn8XcOdXOM6dVjfvh9EOKJZZ", "x4ZdmXYSSnH60B6WOaypztUTceO04NF4", "XXJyOaEVU", "eLFDRkAKNxNhqN4Dib4JBju5Hz9f2MYZ"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{-35, 43, -14, -35, 43, -14, -35, 43, -14, -35, Ascii.FS, -14, -35, Ascii.FS, -14, -35, Ascii.FS, -21, Ascii.EM, -24, -28, -22, -21, -27, -25, -20, 10, 0, 5, -2, -73, 3, -8, 10, Ascii.VT, -73, -8, -5, -73, 9, -4, 10, 7, 6, 5, 10, -4, 5, 3, Ascii.DC2, -22, -1, 17, Ascii.DC2, -16, 3, 17, Ascii.SO, Ascii.CR, Ascii.FF, 17, 3};
    }

    static {
        A04();
        A01 = new ConcurrentHashMap();
        A00 = new ConcurrentHashMap();
        A02 = new ConcurrentHashMap();
        A03 = false;
    }

    public static long A00(String str, K6 k6) {
        if (A01.containsKey(str)) {
            return A01.get(str).longValue();
        }
        int i = KS.A00[k6.ordinal()];
        if (i != 1) {
            return (i == 2 || i == 3) ? -1000L : -1000L;
        }
        if (A05[6].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[4] = "PcZmlfQcdFNZlzEkEhUxMjsAcGnkg3Oc";
        strArr[7] = "bp21WTLlcRSzBiFixYai9jfTwoum3UGv";
        return 15000L;
    }

    public static String A02(KU ku) {
        KI.A05(A01(47, 15, 94), A01(25, 22, 87), A01(17, 8, 116));
        return A02.get(A03(ku));
    }

    public static String A03(KU ku) {
        Locale locale = Locale.US;
        Object[] objArr = new Object[6];
        objArr[0] = ku.A07();
        objArr[1] = ku.A04();
        objArr[2] = ku.A05();
        objArr[3] = Integer.valueOf(ku.A06() == null ? 0 : ku.A06().A00());
        objArr[4] = Integer.valueOf(ku.A06() != null ? ku.A06().A01() : 0);
        objArr[5] = Integer.valueOf(ku.A03());
        return String.format(locale, A01(0, 17, 120), objArr);
    }

    public static void A05(long j, KU ku) {
        A01.put(A03(ku), Long.valueOf(j));
    }

    public static void A06(KU ku) {
        A00.put(A03(ku), Long.valueOf(System.currentTimeMillis()));
    }

    public static void A07(String str, KU ku) {
        A02.put(A03(ku), str);
    }

    public static boolean A08(KU ku) {
        if (A03) {
            return false;
        }
        String strA03 = A03(ku);
        if (!A00.containsKey(strA03)) {
            return false;
        }
        Long l = A00.get(strA03);
        if (A05[3].charAt(17) != 'M') {
            throw new RuntimeException();
        }
        A05[6] = "HNdF4hlEpt9Mz";
        return System.currentTimeMillis() - l.longValue() < A00(strA03, ku.A04());
    }
}
