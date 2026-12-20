package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.RewardData;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http.StatusLine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.16, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AnonymousClass16 implements Serializable {
    public static JSONObject A0N = null;
    public static byte[] A0O = null;
    public static String[] A0P = {"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A02;
    public RewardData A03;
    public AnonymousClass17 A04;
    public C1P A05;
    public C1S A06;
    public C1Z A07;
    public String A08;
    public String A09;

    @Nullable
    public String A0A;

    @Nullable
    public String A0B;
    public String A0C;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public final int A0L;
    public final List<AnonymousClass19> A0M;
    public String A0D = A00(0, 0, 70);
    public int A01 = 200;
    public boolean A0J = false;
    public boolean A0K = false;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0O, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A0P;
        if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
            throw new RuntimeException();
        }
        A0P[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0O = new byte[]{40, 45, Ascii.SYN, 42, 33, 38, 32, 42, 44, 58, Ascii.SYN, 37, 32, 39, 34, Ascii.SYN, 60, 59, 37, 118, 121, 72, 123, 120, 112, 120, 72, 99, 110, 103, 114, 83, 81, 83, 88, 85, 111, 81, 67, 67, 85, 68, 67, 91, 89, 74, 87, 77, 75, 93, 84, 39, 43, 41, 106, 34, 37, 39, 33, 38, 43, 43, 47, 106, 37, 32, 55, 106, 45, 42, 48, 33, 54, 55, 48, 45, 48, 45, 37, 40, 106, 39, 40, 45, 39, 47, 33, 32, 0, Ascii.FF, Ascii.SO, 77, 5, 2, 0, 6, 1, Ascii.FF, Ascii.FF, 8, 77, 2, 7, Ascii.DLE, 77, 10, Ascii.CR, Ascii.ETB, 6, 17, Ascii.DLE, Ascii.ETB, 10, Ascii.ETB, 10, 2, Ascii.SI, 77, 5, 10, Ascii.CR, 10, Ascii.DLE, Ascii.VT, 60, 2, 0, Ascii.ETB, 10, Ascii.NAK, 10, Ascii.ETB, Ascii.SUB, 34, 53, Ascii.SO, Ascii.EM, 6, 53, 2, 3, Ascii.SO, Ascii.SI, 53, 4, Ascii.VT, Ascii.FS, 3, Ascii.CR, Ascii.VT, Ascii.RS, 3, 5, 4, 53, Ascii.SI, 4, Ascii.VT, 8, 6, Ascii.SI, Ascii.SO, 97, 118, 105, 90, 109, 118, 90, 96, 107, 100, 103, 105, 96, 97, 86, 65, 94, 109, 90, 75, 80, SignedBytes.MAX_POWER_OF_TWO, 91, 86, 109, 87, 92, 83, 80, 94, 87, 86, 35, 62, 41, 38, 42, 46, 36, Ascii.CAN, 52, 35, 44, Ascii.CAN, 43, 38, 62, 34, 53, Ascii.CAN, 47, 51, 42, 43, Ascii.CAN, 50, 53, 43, 81, 90, 87, 70, 77, 68, SignedBytes.MAX_POWER_OF_TWO, 81, 80, 107, 87, 68, 89, 10, 0, Ascii.FF, Ascii.CR, 45, 42, 48, 33, 54, 55, 48, 45, 48, 45, 37, 40, 94, 83, 92, 86, 65, 81, 83, 66, 87, 78, 67, 91, 77, 87, 86, 75, 68, 81, 76, 83, SignedBytes.MAX_POWER_OF_TWO, 108, 115, 110, 104, 110, 125, 117, 104, 50, 37, 49, 53, 37, 51, 52, Ascii.US, 41, 36, 58, 45, 63, 41, 58, 44, 45, 44, Ascii.ETB, 62, 33, 44, 45, 39, 112, 109, 112, 104, 97, Ascii.EM, Ascii.RS, 0, Ascii.DLE, Ascii.SI, 3, 17, 7, 4, Ascii.SI, 10, Ascii.SI, Ascii.DC2, Ascii.US, 57, 5, Ascii.SO, 3, 5, Ascii.CR, 57, Ascii.SI, 8, Ascii.SI, Ascii.DC2, Ascii.SI, 7, 10, 57, 2, 3, 10, 7, Ascii.US, 108, 115, 127, 109, 123, 120, 115, 118, 115, 110, 99, 69, 121, 114, 127, 121, 113, 69, 115, 116, 110, 127, 104, 108, 123, 118};
    }

    public abstract int A0G();

    public abstract int A0H();

    static {
        A02();
    }

    public AnonymousClass16(List<AnonymousClass19> list) {
        this.A0M = list;
    }

    public static List<AnonymousClass19> A01(JSONObject jSONObject, XT xt, C1L c1l) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(43, 8, 4));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            return C1H.A01(jSONArrayOptJSONArray, jSONObject, xt, c1l);
        }
        ArrayList arrayList = new ArrayList();
        AnonymousClass19 anonymousClass19A00 = AnonymousClass19.A00(jSONObject);
        c1l.A3A(anonymousClass19A00, jSONObject);
        arrayList.add(anonymousClass19A00);
        return arrayList;
    }

    private void A03(int i) {
        this.A00 = i;
    }

    private void A04(int i) {
        this.A02 = i;
    }

    private void A05(AnonymousClass17 anonymousClass17) {
        this.A04 = anonymousClass17;
    }

    private void A06(C1P c1p) {
        this.A05 = c1p;
    }

    private final void A07(C1S c1s) {
        this.A06 = c1s;
    }

    private void A08(C1Z c1z) {
        this.A07 = c1z;
    }

    private void A09(String str) {
        this.A09 = str;
    }

    private void A0A(String str) {
        this.A0E = str;
    }

    private final void A0B(String str) {
        this.A08 = str;
    }

    private void A0C(JSONObject jSONObject) {
        this.A0D = jSONObject.toString();
    }

    public final int A0D() {
        return this.A00;
    }

    public final int A0E() {
        return this.A02;
    }

    public final int A0F() {
        return this.A0L;
    }

    @Nullable
    public final RewardData A0I() {
        return this.A03;
    }

    public final AnonymousClass17 A0J() {
        return this.A04;
    }

    public final AnonymousClass19 A0K() {
        return this.A0M.get(0);
    }

    @Nullable
    public final AnonymousClass19 A0L(int i) {
        if (i < 0 || i >= this.A0M.size()) {
            return null;
        }
        return this.A0M.get(i);
    }

    public final C1P A0M() {
        return this.A05;
    }

    public final C1S A0N() {
        return this.A06;
    }

    public final C1Z A0O() {
        return this.A07;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final String A0P() {
        byte b;
        String str = this.A0C;
        int iHashCode = str.hashCode();
        if (iHashCode == -1364000502) {
            boolean zEquals = str.equals(A00(288, 14, 116));
            String[] strArr = A0P;
            if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0P[6] = "Jd5WF9li";
            if (zEquals) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (iHashCode != -1052618729) {
            if (iHashCode == 604727084 && str.equals(A00(237, 12, 120))) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals(A00(264, 6, 25))) {
            b = 2;
        } else {
            b = -1;
        }
        if (b == 0) {
            return A00(51, 37, 120);
        }
        if (b == 1) {
            return EnumC0838Pm.A04.A02();
        }
        if (b != 2) {
            return A00(0, 0, 70);
        }
        return EnumC0837Pl.A03.A02();
    }

    public final String A0Q() {
        return this.A08;
    }

    public final String A0R() {
        return this.A09;
    }

    @Nullable
    public final String A0S() {
        return this.A0A;
    }

    @Nullable
    public final String A0T() {
        return this.A0B;
    }

    public final String A0U() {
        return this.A0C;
    }

    public final String A0V() {
        return this.A0E;
    }

    public final String A0W() {
        return this.A0F;
    }

    public final List<AnonymousClass19> A0X() {
        return Collections.unmodifiableList(this.A0M);
    }

    public final JSONObject A0Y() {
        try {
            return new JSONObject(this.A0D);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final void A0Z(int i) {
        this.A01 = i;
    }

    public final void A0a(RewardData rewardData) {
        this.A03 = rewardData;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public final void A0b(MU mu) {
        byte b;
        String strA0U = A0U();
        int iHashCode = strA0U.hashCode();
        if (iHashCode != -1364000502) {
            if (iHashCode != 604727084) {
                b = -1;
            } else {
                String[] strArr = A0P;
                if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0P;
                strArr2[3] = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs";
                strArr2[0] = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf";
                if (strA0U.equals(A00(237, 12, 120))) {
                    b = 0;
                } else {
                    b = -1;
                }
            }
        } else if (strA0U.equals(A00(288, 14, 116))) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            mu.A3q(A00(88, 45, 95));
        } else if (b != 1) {
            return;
        }
        mu.A3q(EnumC0838Pm.A08.A02());
    }

    public final void A0c(@Nullable String str) {
        this.A0B = str;
    }

    public final void A0d(String str) {
        this.A0C = str;
    }

    public final void A0e(String str) {
        this.A0F = str;
    }

    public final void A0f(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        A0N = jSONObject.optJSONObject(A00(31, 12, 12));
        C1R c1rA06 = new C1R().A06(jSONObject.optString(A00(IronSourceConstants.OFFERWALL_AVAILABLE, 5, 56)));
        String strA00 = A00(233, 4, 95);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(strA00);
        String strA01 = A00(0, 0, 70);
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObject.optJSONObject(strA00).optString(A00(StatusLine.HTTP_TEMP_REDIRECT, 3, 80));
        } else {
            strOptString = strA01;
        }
        A07(c1rA06.A05(strOptString).A04(jSONObject.optString(A00(0, 19, 117))).A07(C1T.A03(jSONObject)).A08());
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(A00(258, 6, 30));
        if (jSONObjectOptJSONObject3 != null) {
            String strA02 = A00(270, 8, 32);
            if (A0P[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0P;
            strArr[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
            strArr[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(strA02);
        } else {
            jSONObjectOptJSONObject = null;
        }
        A05(new AnonymousClass17(C1I.A01(jSONObjectOptJSONObject), C1I.A01(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject(A00(249, 9, 14)) : null)));
        A08(C1T.A01(jSONObject));
        A06(C1T.A00(jSONObject));
        A0B(jSONObject.optString(A00(133, 2, 125)));
        A0A(jSONObject.optString(A00(278, 10, 124), strA01));
        A09(jSONObject.optString(A00(194, 26, 123), strA01));
        this.A0H = jSONObject.optBoolean(A00(162, 14, 57));
        this.A0I = jSONObject.optBoolean(A00(176, 18, 14));
        this.A0G = jSONObject.optBoolean(A00(TsExtractor.TS_STREAM_TYPE_E_AC3, 27, 86), true);
        A03(jSONObject.optInt(A00(19, 12, 43), 0));
        A0C(jSONObject);
        A04(jSONObject.optInt(A00(310, 31, 90), 0));
        A0Z(jSONObject.optInt(A00(341, 26, 38), 1000));
        this.A0A = jSONObject.optString(A00(220, 13, 8));
    }

    public final void A0g(boolean z) {
        this.A0J = z;
    }

    public final void A0h(boolean z) {
        this.A0K = z;
    }

    public final boolean A0i() {
        return this.A0H;
    }

    public final boolean A0j() {
        return this.A0I;
    }

    public final boolean A0k() {
        return this.A0G;
    }

    public final boolean A0l() {
        if (Build.VERSION.SDK_INT >= 21) {
            String strA0R = A0R();
            if (A0P[7].charAt(30) != '7') {
                throw new RuntimeException();
            }
            A0P[4] = "Ho9CziPGzu0GN5git9gLyxI3YsNmgO7";
            if (!TextUtils.isEmpty(strA0R)) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0m() {
        return this.A0J;
    }

    public final boolean A0n() {
        return this.A0K;
    }
}
