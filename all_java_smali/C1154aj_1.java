package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1154aj extends AbstractRunnableC0722Kv {
    public static byte[] A03;
    public final /* synthetic */ AnonymousClass62 A00;
    public final /* synthetic */ XS A01;
    public final /* synthetic */ String A02;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{53, 55, 60, 55, 32, 59, 49};
    }

    public C1154aj(AnonymousClass62 anonymousClass62, String str, XS xs) {
        this.A00 = anonymousClass62;
        this.A02 = str;
        this.A01 = xs;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        try {
            this.A00.A06(this.A02);
        } catch (Throwable th) {
            this.A01.A06().A8q(A00(0, 7, 2), C04218m.A14, new C04228n(th));
        }
    }
}
