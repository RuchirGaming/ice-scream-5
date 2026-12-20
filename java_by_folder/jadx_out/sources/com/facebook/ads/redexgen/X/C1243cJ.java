package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1243cJ implements InterfaceC02581u {
    public static byte[] A04;
    public static String[] A05 = {"iEaWyjzULIZCFnp1nESlU5XZjwcvRjHd", "KbGYZiX8Pduw0KfpYwrRe1NWFWC1OMxy", "fhu9engps4P6WEn4zln6smGq5lQXex4h", "tbT6PfDqIL055", "rKa5gX4b0", "TAsNWcfBygYGmj6nueBPL3we7Mc4FYi0", "mn5595Nd0", "gAb4cPpeQcskkpTdmUE6rt9G8rZq3FNo"};
    public EnumC02571t A00 = EnumC02571t.A03;
    public EnumC02571t A01 = EnumC02571t.A03;
    public final AbstractC1241cG A02;
    public final XT A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[7].charAt(1) != strArr[5].charAt(1)) {
                throw new RuntimeException();
            }
            A05[0] = "d2XCtNqKB2PlkmIVLWNasBjUSsZJOiBr";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 29);
            i4++;
        }
    }

    public static void A01() {
        A04 = new byte[]{-73, Ascii.VT, 6, -73, 118, 104, -95, -73, -67, 104, -85, -87, -74, 104, -85, -80, -87, -74, -81, -83, 104, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, 104, -115, -70, -70, -73, -70, 104, -75, -73, -84, -83, 104, -86, -63, 104, -69, -83, -68, -68, -79, -74, -81, 104, -119, -84, -101, -83, -68, -68, -79, -74, -81, -69, 118, -69, -83, -68, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, -115, -70, -70, -73, -70, -107, -73, -84, -83, 112, 113, 112, 108, 107, -97, -114, -109, -113, -104, -115, -113, 120, -113, -98, -95, -103, -100, -107, -103, -59, -62, -64, 115, -41, -14, -17, -18, -25, -96, -23, -18, -12, -27, -14, -18, -31, -20, -96, -12, -14, -31, -18, -13, -23, -12, -23, -17, -18, -82, -15, 0, -7, -67, -64, -78, -75, 121, 122, -63, -74, -67, -59, 118, 119, Ascii.SI, 3, -4, Ascii.SI, -69, 4, Ascii.SO, -69, -4, 7, Ascii.CR, 0, -4, -1, Ascii.DC4, -69, -25, -22, -36, -33, -28, -23, -30, -57, -69, -25, -22, -36, -33, -32, -33, -69, 10, Ascii.CR, -69, -18, -29, -22, -14, -28, -23, -30, -45, -57, -64, -45, 127, -56, -46, 127, -64, -53, -47, -60, -64, -61, -40, 127, -78, -89, -82, -74, -88, -83, -90, -14, -26, -33, -14, -98, -25, -15, -98, -20, -19, -14, -98, -54, -51, -65, -62, -61, -62};
    }

    static {
        A01();
    }

    public C1243cJ(XT xt, AbstractC1241cG abstractC1241cG) {
        this.A03 = xt;
        this.A02 = abstractC1241cG;
    }

    private void A02(EnumC02571t enumC02571t, EnumC02571t enumC02571t2) {
        String strA00 = A00(113, 26, 99);
        String str = A00(108, 5, 54) + enumC02571t + A00(0, 4, 122) + enumC02571t2;
        this.A03.A06().A8q(A00(139, 3, 115), C04218m.A0W, new C04228n(strA00, str));
        this.A03.A0D().AFZ(strA00 + ' ' + str);
    }

    private void A03(String str, String str2, boolean z) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = C02541q.A00(this.A03);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(139, 3, 115);
        String strA01 = A00(91, 17, 13);
        if (!z) {
            Log.e(strA01, str3);
            this.A03.A06().A8q(strA00, C04218m.A0U, new C04228n(str3));
            this.A03.A0D().AFY(str3);
            return;
        }
        int i = C02561s.A00[integrationErrorModeA00.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.A02.A05();
                this.A02.A06(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A03.A0D().AFY(str3);
                Log.e(strA01, str3);
                this.A03.A06().A8q(strA00, C04218m.A0U, new C04228n(str3));
            }
            Log.e(strA01, str3);
            return;
        }
        throw new C02591v(str3 + A00(4, 87, 43));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final boolean A5H() {
        boolean z = (this.A00 == EnumC02571t.A03 || this.A00 == EnumC02571t.A05) && this.A01 != EnumC02571t.A08;
        if (z) {
            this.A00 = EnumC02571t.A07;
        } else {
            A03(A00(142, 6, 52), A00(154, 42, 126), false);
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final boolean A5I() {
        boolean z = this.A00 == EnumC02571t.A06 && (this.A01 != EnumC02571t.A08 || JD.A0f(this.A03));
        if (z) {
            this.A00 = EnumC02571t.A03;
            this.A01 = EnumC02571t.A08;
        } else {
            EnumC02571t enumC02571t = this.A00;
            EnumC02571t enumC02571t2 = EnumC02571t.A06;
            String strA00 = A00(148, 6, 49);
            if (enumC02571t != enumC02571t2) {
                A03(strA00, A00(219, 18, 97), true);
            } else {
                A03(strA00, A00(196, 23, 66), false);
            }
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final EnumC02571t A5a() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final void AEJ(EnumC02571t enumC02571t) {
        this.A00 = enumC02571t;
        this.A01 = enumC02571t;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final void AEM(AdError adError) {
        this.A00 = EnumC02571t.A05;
        this.A01 = EnumC02571t.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final void AEQ() {
        if (this.A00 != EnumC02571t.A07) {
            A02(this.A00, EnumC02571t.A06);
        }
        this.A00 = EnumC02571t.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02581u
    public final void AEW() {
        if (this.A01 != EnumC02571t.A08) {
            A02(this.A00, EnumC02571t.A09);
        }
        this.A01 = EnumC02571t.A09;
    }
}
