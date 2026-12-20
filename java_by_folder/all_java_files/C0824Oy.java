package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.common.base.Ascii;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0824Oy {
    public static byte[] A08;
    public static String[] A09 = {"hIbWNT8G4MjoEpKcmCAiH71tt2UY5WuL", "vgUzcpAvpAsCCZCRSC1b", "Sfqxb6DlRQYvsgOWHhSjg", "C3c3lBEuxcYH", "4kl26afgh1M6MAKE7183tIpE6spY1anG", "pra5BXg8TSfQw4xRWMXJu2Yr8KXKWbnB", "WtHlj7qauylK44K79", "wmYNSpHKqPFT"};
    public WeakReference<C0813On> A00;
    public WeakReference<S3> A01 = new WeakReference<>(null);
    public boolean A02 = false;
    public final XT A03;
    public final C0803Ob A04;
    public final String A05;
    public final String A06;
    public final WeakReference<JT> A07;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A08 = new byte[]{44, 56, 54, 54, 42, 55, 45, 10, Ascii.VT, Ascii.FF, 7, Ascii.ESC, Ascii.DC2, Ascii.SUB, 63, 78, 71, 58, -29, -14, -21, -21, -30, -23, -36, -32, -20, -31, -30, Ascii.FF, Ascii.ESC, Ascii.DC4, Ascii.DC4, Ascii.VT, Ascii.DC2, 5, 19, Ascii.VT, Ascii.EM, Ascii.EM, 7, Ascii.CR, Ascii.VT, -37, -22, -29, -29, -38, -31, -44, -23, -18, -27, -38, -23, -29, -9, 52, 53, 36, 46, 41, 90, 75, 95, 93, 79, 78, 44, 99, 63, 93, 79, 92, 57, 58, 39, 56, 58, 43, 42, 8, 63, Ascii.ESC, 57, 43, 56, 83, 84, 65, 84, 69, 49, Ascii.FS, 39, 48, 32};
    }

    static {
        A08();
    }

    public C0824Oy(XT xt, C0813On c0813On, JT jt, C0803Ob c0803Ob, String str, String str2) {
        this.A03 = xt;
        this.A00 = new WeakReference<>(c0813On);
        this.A07 = new WeakReference<>(jt);
        this.A04 = c0803Ob;
        this.A05 = str;
        this.A06 = str2;
    }

    public static Map<String, String> A03(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
        return map;
    }

    private void A04() {
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        s3.close();
    }

    private void A05() {
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        s3.A7s();
    }

    private void A06() {
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        s3.A8Z();
    }

    private void A07() {
        this.A03.A0D().A4s();
        this.A02 = true;
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        s3.AEq();
        if (JD.A1E(this.A03)) {
            this.A03.A09().AAH();
        }
    }

    private void A09(C0813On c0813On, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferencesA00 = C0708Kg.A00(this.A03);
        String strA01 = A01(0, 0, 21);
        String strOptString = jSONObject.optString(A01(57, 5, 81), strA01);
        String opId = jSONObject.optString(A01(54, 3, 10), A01(7, 7, 50));
        StringBuilder sb = new StringBuilder();
        String key = A01(14, 4, 103);
        sb.append(key);
        sb.append(opId);
        String key2 = sb.toString();
        String key3 = sharedPreferencesA00.getString(key2, strA01);
        if (key3 != null) {
            strA01 = key3;
        }
        c0813On.A0b(strOptString, strA01);
    }

    private void A0A(C0813On c0813On, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strA01 = A01(0, 0, 21);
        String strOptString = jSONObject.optString(A01(92, 5, 71), strA01);
        String strOptString2 = jSONObject.optString(A01(57, 5, 81), strA01);
        String strOptString3 = jSONObject.optString(A01(54, 3, 10), A01(7, 7, 50));
        C0708Kg.A00(this.A03).edit().putString(A01(14, 4, 103) + strOptString3, strOptString).apply();
        c0813On.A0a(strOptString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x008f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:6:0x0015 A[RETURN] */
    public void A0B(EnumC0822Ow enumC0822Ow, String str) throws JSONException {
        C0813On c0813On;
        switch (enumC0822Ow) {
            case A09:
                A0H(new JSONObject(str));
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0D:
                A06();
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A03:
                A04();
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0C:
                A07();
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A08:
                A0J(new JSONObject(str));
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0G:
                A0K(new JSONObject(str));
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A04:
                boolean zIsDebug = BuildConfigApi.isDebug();
                String[] strArr = A09;
                if (strArr[0].charAt(27) != strArr[4].charAt(27)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A09;
                strArr2[0] = "82CtEW90xgTIEKmcKO6cRAhvcJ6YWgt9";
                strArr2[4] = "sNvNVkO7190a6sNSaTVbukGZJruYpBFd";
                if (zIsDebug) {
                }
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0K:
                A05();
                this.A03.A0D().A54(str);
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A07:
                this.A03.A0D().A54(str);
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0B:
            case A0L:
            case A0I:
            case A0H:
            case A0F:
                A0C(enumC0822Ow, str);
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            case A0A:
                A0I(new JSONObject(str));
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case 17:
                        c0813On.A0S();
                        return;
                    case 18:
                        c0813On.A0R();
                        return;
                    case 19:
                        A0A(c0813On, str);
                        return;
                    case 20:
                        A09(c0813On, str);
                        return;
                    case 21:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
            default:
                c0813On = this.A00.get();
                if (c0813On == null) {
                    return;
                }
                switch (enumC0822Ow) {
                    case A06:
                        c0813On.A0S();
                        return;
                    case A05:
                        c0813On.A0R();
                        return;
                    case A0N:
                        A0A(c0813On, str);
                        return;
                    case A0J:
                        A09(c0813On, str);
                        return;
                    case A0E:
                        c0813On.A0d(A03(new JSONObject(str)));
                        return;
                    default:
                        return;
                }
        }
    }

    private void A0C(EnumC0822Ow enumC0822Ow, String str) throws JSONException {
        S3 s3 = this.A01.get();
        if (s3 == null) {
        }
        switch (enumC0822Ow) {
            case A0B:
                s3.AAf();
                break;
            case A0L:
                s3.AC4();
                break;
            case A0I:
                A0F(s3, str);
                break;
            case A0H:
                A0E(s3, str);
                break;
            case A0F:
                A0D(s3, str);
                break;
        }
    }

    private void A0D(S3 s3, String str) throws JSONException {
        s3.ABK(new JSONObject(str).optBoolean(A01(87, 5, 108), false));
    }

    private void A0E(S3 s3, String str) throws JSONException {
        s3.ACW(new JSONObject(str).optBoolean(A01(62, 12, 118), false));
    }

    private void A0F(S3 s3, String str) throws JSONException {
        s3.ACY(new JSONObject(str).optBoolean(A01(74, 13, 82), false));
    }

    private void A0H(JSONObject jSONObject) {
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        String strOptString = jSONObject.optString(A01(0, 7, 85));
        if (TextUtils.isEmpty(strOptString)) {
            s3.A7n();
        } else {
            s3.A7o(strOptString);
        }
    }

    private void A0I(JSONObject jSONObject) {
        S3 s3 = this.A01.get();
        if (s3 == null) {
            return;
        }
        s3.A7t(jSONObject.optString(A01(0, 7, 85)));
    }

    private void A0J(JSONObject jSONObject) {
        JT jt = this.A07.get();
        if (jt == null) {
            return;
        }
        String strOptString = jSONObject.optString(A01(43, 11, 1));
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        new C0678Jb(this.A06, jt).A03(strOptString, A03(jSONObject));
    }

    private void A0K(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(A01(18, 11, 9), -1);
        if (iOptInt == -1) {
            return;
        }
        String strOptString = jSONObject.optString(A01(29, 14, 50));
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.A03.A0D().A8o(iOptInt, strOptString);
    }

    public final void A0L(S3 s3) {
        this.A01 = new WeakReference<>(s3);
    }

    public final boolean A0M() {
        return this.A02;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        M1.A00(new RunnableC0820Ou(this, str));
    }
}
