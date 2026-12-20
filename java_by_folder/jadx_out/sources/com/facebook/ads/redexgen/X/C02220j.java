package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02220j {
    public static byte[] A00;
    public static String[] A01 = {"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{101, SignedBytes.MAX_POWER_OF_TWO, 4, 77, 87, 4, 77, 74, 82, 69, 72, 77, SignedBytes.MAX_POWER_OF_TWO, 69, 80, 65, SignedBytes.MAX_POWER_OF_TWO, 4, 83, 77, 80, 76, 75, 81, 80, 4, 80, 75, 79, 65, 74, 10, 10, Ascii.ESC, 2};
    }

    static {
        A02();
    }

    public static Collection<String> A01(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < i; i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    public static boolean A03(XT xt, InterfaceC02210i interfaceC02210i, JT jt) {
        EnumC02200h enumC02200hA6l = interfaceC02210i.A6l();
        if (enumC02200hA6l == null || enumC02200hA6l == EnumC02200h.A03) {
            return false;
        }
        boolean z = false;
        Collection<String> collectionA6K = interfaceC02210i.A6K();
        if (collectionA6K == null || collectionA6K.isEmpty()) {
            return false;
        }
        for (String packageName : collectionA6K) {
            if (C0730Lf.A04(xt, packageName)) {
                z = true;
                break;
            }
        }
        if (z != (enumC02200hA6l == EnumC02200h.A02)) {
            return false;
        }
        String strA61 = interfaceC02210i.A61();
        boolean zIsEmpty = TextUtils.isEmpty(strA61);
        String[] strArr = A01;
        if (strArr[7].charAt(25) != strArr[1].charAt(25)) {
            throw new RuntimeException();
        }
        A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
        if (!zIsEmpty) {
            jt.A8w(strA61, null);
            return true;
        }
        InterfaceC04208l interfaceC04208lA06 = xt.A06();
        int i = C04218m.A0R;
        String packageName2 = A00(0, 32, 28);
        C04228n c04228n = new C04228n(packageName2);
        String packageName3 = A00(32, 3, 83);
        interfaceC04208lA06.A8q(packageName3, i, c04228n);
        return true;
    }
}
