package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UB implements InterfaceC0682Jf {
    public static byte[] A04;
    public static String[] A05 = {"Y66c6k3Hy3UvBBfpHck", "fJ4NdAtGEgbYsoLarolV0m2U2ouke5wB", "RcyYmVgVLeSkKDa12w3", "KskJyNeVQ7IEAjxWCckPmucmu9amULkO", "1ed8Y", "R", "mHN6PRZU6o6WB3AjYfdaJfhjKiNadrGW", "OPv53LJXnFYa9uQB3GUlIx9f3blXJ2fU"};
    public static final String A06;

    @Nullable
    public UC A00;

    @Nullable
    public C1330dj<JJ, JO> A01;
    public final XS A02;
    public final C1324dd A03 = C1324dd.A00();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[1].charAt(19) != 'V') {
                throw new RuntimeException();
            }
            A05[1] = "obfng8wQuS9GtxnUf86VO2yIawxGqzEf";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
            i4++;
        }
    }

    public static void A02() {
        A04 = new byte[]{-29, -9, -12, -81, -4, -12, -13, -8, -16, -81, -14, 1, -12, -16, 3, -8, 5, -12, -81, 5, -8, -12, 6, -81, -8, 2, -81, -3, 4, -5, -5, -67, -57, -32, -28, -41, -39, -37, -27, -26, -41, -28, -37, -32, -39, -110, -45, -110, -32, -25, -34, -34, -110, -43, -28, -41, -45, -26, -37, -24, -41, -110, -24, -37, -41, -23, -109, 6, Ascii.EM, Ascii.NAK, 39, 32, Ascii.US, Ascii.EM, Ascii.RS, 36, -12, 17, 36, 17, -48, Ascii.EM, 35, -48, Ascii.RS, 37, Ascii.FS, Ascii.FS, -47, 4, -10, -12, 0, -1, -11, -16, -12, -7, -14, -1, -1, -10, -3};
    }

    static {
        A02();
        A06 = UB.class.getSimpleName();
    }

    public UB(XS xs) {
        this.A02 = xs;
    }

    private void A01() {
        this.A02.A06().A8q(A00(89, 14, 40), 3600, new C04228n(A00(67, 22, 71)));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void AAH() {
        C1330dj<JJ, JO> c1330dj = this.A01;
        if (c1330dj != null) {
            c1330dj.A02.A00();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void ACa() {
        C1330dj<JJ, JO> c1330dj = this.A01;
        if (c1330dj != null) {
            c1330dj.A02.A03();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void AF3(@Nullable View view) {
        if (this.A01 == null) {
            this.A02.A06().A8q(A00(89, 14, 40), 3600, new C04228n(A00(32, 35, 9)));
            return;
        }
        this.A03.A02(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void AFC(@Nullable View view, String str, boolean z) {
        AFD(view, str, z, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void AFD(@Nullable View view, String str, boolean z, boolean z2) {
        AFE(view, str, z, z2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0682Jf
    public final void AFE(@Nullable View view, String str, boolean z, boolean z2, boolean z3) {
        if (view != null) {
            this.A00 = new UC(view);
            this.A03.A04(this.A00, view);
            if (z2) {
                UC uc = this.A00;
                String[] strArr = A05;
                if (strArr[0].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A05;
                strArr2[0] = "hwPcHACCkDldKsuu7a1";
                strArr2[2] = "KVS16a9OP0E0NreE4Vx";
                uc.A03();
            }
            this.A01 = C1330dj.A00(new JJ(this.A02, view, str, z, z3), new JO(), A06).A05(new UD(new UA())).A06();
            this.A03.A03(view, this.A01);
            return;
        }
        this.A02.A06().A8q(A00(89, 14, 40), 3600, new C04228n(A00(0, 32, 38)));
    }
}
