package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03605u {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C03615v A00;
    public final C03625w A01;
    public final XS A02;
    public final R4 A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{46, 56, 19, 41, 52, 56, 62, 45, 63};
    }

    static {
        A01();
        A06 = C03605u.class.getSimpleName();
    }

    public C03605u(XS xs, GC gc, C03615v c03615v, C03625w c03625w) {
        this.A02 = xs;
        this.A03 = gc.A4M(R5.A06);
        this.A00 = c03615v;
        this.A01 = c03625w;
        this.A03.A3E(new C1157am(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (!this.A03.A8U()) {
                this.A02.A03().A8H();
                return;
            }
            String strOptString = this.A03.A6F().optString(A00(0, 9, 62));
            if (!TextUtils.isEmpty(strOptString)) {
                this.A00.A04(this.A02, strOptString);
                if (!A04 || JD.A0g(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
