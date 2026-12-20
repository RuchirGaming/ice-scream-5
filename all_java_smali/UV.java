package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UV extends C0627Ha {
    public static byte[] A02;
    public final int A00;
    public final Map<String, List<String>> A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{101, 82, 68, 71, 88, 89, 68, 82, Ascii.ETB, 84, 88, 83, 82, Ascii.CR, Ascii.ETB};
    }

    public UV(int i, Map<String, List<String>> map, HV hv) {
        super(A00(0, 15, 69) + i, hv, 1);
        this.A00 = i;
        this.A01 = map;
    }
}
