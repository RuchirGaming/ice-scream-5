package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0803Ob {
    public static byte[] A03;
    public static String[] A04 = {"fp2CaqTj", "LAEvMYTNrmfm1C97qtviMkf2yRu1DYDl", "t6JdD3of0IxrOsKa9BA81q59Uli9AsT8", "gJC7p3UN", "wkhfqpsDh9pZ7alJINp4k3fYjwmP5ybd", "PXJ05dfTFyjTm8LhPchB38r6NC9RTsQv", "bBNwT5q5CTYqEWiLjNbWq9cYv9", "kUvPfRU87m3C3sqCb"};
    public final int A00;
    public final String A01;
    public final String A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{37, 50, 45, 45, Ascii.SO, 6, 6, 4, 19, 65, 122, 117, 118, 120, 113, 52, 96, 123, 52, 119, 102, 113, 117, 96, 113, 52, 117, 112, 112, 125, 96, 125, 123, 122, 117, 120, 93, 122, 114, 123, 89, 92, 103, 91, 74, 93, 89, 76, 81, 78, 93, 103, 76, 65, 72, 93, Ascii.FF, 9, 50, Ascii.VT, 2, Ascii.US, 0, Ascii.FF, Ascii.EM, 50, Ascii.EM, Ascii.DC4, Ascii.GS, 8, 108, 105, 82, 127, 104, 124, 120, 104, 126, 121, 82, 100, 105, 116, 99, 124, 111, 107, 103, 97, 99, Ascii.NAK, 10, 7, 6, Ascii.FF};
    }

    static {
        A03();
    }

    public C0803Ob(String str, String str2, int i) {
        String strA01;
        this.A02 = str;
        this.A00 = i;
        if (!TextUtils.isEmpty(str2)) {
            strA01 = A01(91, 5, 62);
        } else {
            strA01 = A01(86, 5, 91);
        }
        this.A01 = strA01;
    }

    private C04228n A00(String str) {
        C04228n c04228n = new C04228n(str);
        c04228n.A05(A02());
        c04228n.A03(1);
        return c04228n;
    }

    private JSONObject A02() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A01(56, 14, 48), this.A00);
            jSONObject.put(A01(70, 13, 80), this.A02);
            jSONObject.put(A01(40, 16, 101), this.A01);
        } catch (JSONException e) {
            Log.w(A01(0, 9, 60), A01(9, 31, 73), e);
        }
        return jSONObject;
    }

    public final void A04(int i, String str) {
        XS xsA00 = C8I.A00();
        if (xsA00 != null) {
            InterfaceC04208l interfaceC04208lA06 = xsA00.A06();
            String[] strArr = A04;
            if (strArr[2].charAt(28) == strArr[4].charAt(28)) {
                throw new RuntimeException();
            }
            A04[1] = "oo4WYpYrHyZLXSXdo0EivsHVHotPm1t3";
            interfaceC04208lA06.A8q(A01(83, 3, 77), i, A00(str));
        }
    }
}
