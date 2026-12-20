package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9R, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C9R {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, -15, -17, -5, -2, -16, -21, -16, -19, 0, -19, -18, -19, -1, -15};
    }

    public static C9T A00(XS xs) {
        try {
            return new C1026Wv(xs);
        } catch (IOException e) {
            xs.A06().A8q(A02(0, 15, 89), C04218m.A27, new C04228n(e));
            return new C1029Wy();
        }
    }

    public static C0541Do A01(XS xs) {
        return new C0541Do(xs);
    }
}
