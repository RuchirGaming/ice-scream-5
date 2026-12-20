package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02501m {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ascii.EM, 95, 67, 90, 91, 124, 107, 121, 111, 124, 106, 107, 106, 81, 120, 103, 106, 107, 97};
    }

    public static void A02(XT xt, C7J c7j, C1265cf c1265cf) {
        c7j.A0W(new C7G(c1265cf.A0N().A01(), PD.A04, PD.A04, c1265cf.A0V(), A00(5, 14, 28)));
        boolean zA0l = c1265cf.A0l();
        if (zA0l) {
            C7I c7i = new C7I(c1265cf.A0R(), c1265cf.A0V(), A00(5, 14, 28));
            c7i.A04 = true;
            c7i.A03 = A00(0, 5, 37);
            c7j.A0X(c7i);
        }
        boolean zA1y = JD.A1y(xt, QJ.A03());
        C7I c7i2 = new C7I(c1265cf.A0K().A0D().A08(), c1265cf.A0V(), A00(5, 14, 28), c1265cf.A0K().A0D().A05());
        if (zA0l && !zA1y) {
            c7j.A0X(c7i2);
        } else {
            c7j.A0a(c7i2);
        }
        c7j.A0W(new C7G(c1265cf.A0K().A0D().A07(), C02451h.A00(c1265cf.A0K().A0D()), C02451h.A01(c1265cf.A0K().A0D()), c1265cf.A0V(), A00(5, 14, 28)));
        Iterator<String> it = c1265cf.A0K().A0G().A00().iterator();
        while (it.hasNext()) {
            c7j.A0W(new C7G(it.next(), -1, -1, c1265cf.A0V(), A00(5, 14, 28)));
        }
    }
}
