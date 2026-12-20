package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0921Sr implements N3 {
    public static byte[] A01;
    public static String[] A02 = {"nV", "0i4Wqrqqd8V", "SjjlSsHq4luZ", "UY2G1G5tdkkQRCLDawUW8PMELrtkam", "x8YzSsjyce", "sMLSYBAewXVAxhh2DbXf8YHA5QSbjC", "Z41BjwW", "WlPnbv1jMaDivlCQdRIz8mOz1GWjjHLQ"};
    public final /* synthetic */ N1 A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-29, -17, -19, -82, -26, -31, -29, -27, -30, -17, -17, -21, -82, -31, -28, -13, -82, -31, -28, -14, -27, -16, -17, -14, -12, -23, -18, -25, -82, -58, -55, -50, -55, -45, -56, -33, -63, -60, -33, -46, -59, -48, -49, -46, -44, -55, -50, -57, -33, -58, -52, -49, -41};
        String[] strArr = A02;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A02[7] = "41BFLxMtpa8zSeOoPh8lyezFWRN0z1Os";
    }

    static {
        A01();
    }

    public C0921Sr(N1 n1) {
        this.A00 = n1;
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void A40() {
        if (this.A00.A06 != null) {
            this.A00.A06.A3q(A00(0, 53, 17));
        }
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void A41() {
        this.A00.A0L();
        if (this.A00.A07 != null) {
            this.A00.A07.ABt(true);
        }
        this.A00.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void A7k() {
        if (this.A00.A03 == null) {
            A41();
            return;
        }
        N1.A01(this.A00);
        if (this.A00.A03.A02() == null) {
            N1 n1 = this.A00;
            if (A02[6].length() != 7) {
                throw new RuntimeException();
            }
            A02[7] = "M7aB9yPR9altU9X1FYnvgfaKEANBwcUB";
            n1.A0B();
        } else {
            N1 n2 = this.A00;
            n2.A0D(n2.A03.A02());
        }
        if (Build.VERSION.SDK_INT >= 16 && JD.A1b(this.A00.A04)) {
            this.A00.performAccessibilityAction(128, null);
        }
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void A8b() {
        if (!TextUtils.isEmpty(C2A.A0C(this.A00.A04.A00()))) {
            LI.A08(new LI(), this.A00.A04, Uri.parse(C2A.A0C(this.A00.A04.A00())), this.A00.A08);
        }
        this.A00.A02.A04();
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void A8c() {
        this.A00.A0L();
        if (this.A00.A07 != null) {
            this.A00.A07.ABt(true);
        }
        if (!TextUtils.isEmpty(C2A.A06(this.A00.A04.A00()))) {
            LI.A08(new LI(), this.A00.A04, Uri.parse(C2A.A06(this.A00.A04.A00())), this.A00.A08);
        }
        this.A00.A02.A06();
        this.A00.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void ABH(C2B c2b) {
        N1.A00(this.A00);
        this.A00.A01 = c2b;
        this.A00.A0D(this.A00.A01 == C2B.A03 ? C2A.A03(this.A00.A04.A00()) : C2A.A04(this.A00.A04.A00()));
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void ABQ(C2D c2d) {
        N1.A00(this.A00);
        this.A00.A02.A07(c2d.A01());
        if (!c2d.A05().isEmpty()) {
            this.A00.A0D(c2d);
        } else {
            this.A00.A0C(c2d);
        }
    }
}
