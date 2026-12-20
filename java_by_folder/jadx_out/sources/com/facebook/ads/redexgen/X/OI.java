package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class OI {
    public static final int A00 = LY.A01.heightPixels;
    public static final int A01 = LY.A01.widthPixels;

    public static float A00(AnonymousClass19 anonymousClass19) {
        int iA01 = anonymousClass19.A0D().A01();
        int height = anonymousClass19.A0D().A00();
        if (height > 0) {
            return iA01 / height;
        }
        return -1.0f;
    }

    public static int A01(double d) {
        return (int) (((double) (A01 - (OJ.A08 * 2))) / d);
    }

    public static int A02(int ctaTextHeight) {
        int ctaMargin = M5.A01(16);
        int i = O4.A0A * 2;
        int ctaSpacing = OJ.A08;
        int ctaMargin2 = ctaMargin + i + (ctaSpacing * 2);
        int bottomMargin = A00;
        return (bottomMargin - ctaTextHeight) - ctaMargin2;
    }

    public static boolean A03(double d) {
        return d < 0.9d;
    }

    public static boolean A04(double d, int i) {
        return A02(i) < A01(d);
    }

    public static boolean A05(int i, int i2, double d) {
        return i == 2 || A04(d, i2);
    }
}
