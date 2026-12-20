package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class LA implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ XT A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{97, 122, 125, 98, 97, 99, 104, 99, 116, 111, 101};
    }

    public LA(XT xt) {
        this.A00 = xt;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            C04228n c04228n = new C04228n(A00(0, 4, 88));
            c04228n.A03(1);
            c04228n.A04(1);
            c04228n.A08(false);
            this.A00.A06().A8r(A00(4, 7, 112), C04218m.A1N, c04228n);
        } catch (Throwable otsl) {
            C0715Kn.A00(otsl, this);
        }
    }
}
