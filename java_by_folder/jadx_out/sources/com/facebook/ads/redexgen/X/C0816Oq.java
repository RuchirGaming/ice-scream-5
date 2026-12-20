package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0816Oq {
    public static byte[] A00;
    public static String[] A01 = {"CXRchRuqobcH0303RF", "0PvsG2xJSmQLgGTcWH9EYe7sEgRs7pRt", "Ep2muPcKb5OPprn584rkOKVS7ZwPor7u", "ESdTFl6hgzo0PrNou", "ifIc3126Iu24LMQAqXU9MKX3mrrg1qWL", "gYyPZy3RrUjZ7", "cRp6DEQTFSLuVCLvwOm8", "Iag0U1Rq9Q0ZydVPffrz8fjunI2ky4CH"};

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-119, -68, -8, -14, -50, -16, -16, -14, -3, 1, -70, -33, -18, -5, -12, -14, 0, -46, -2, -3, 3, -12, -3, 3, -68, -37, -12, -3, -10, 3, -9, -17, Ascii.ESC, Ascii.SUB, 32, 17, Ascii.SUB, 32, -39, -2, Ascii.CR, Ascii.SUB, 19, 17, -71, -75, -49, -32, -15, -13, -24, -32, -21, -97, -62, -18, -19, -13, -28, -19, -13, 9, Ascii.RS, 9, 17, Ascii.DC4, 9, 10, Ascii.DC4, Ascii.CR, -7, Ascii.DLE, Ascii.VT, -4, 10, -50, -27, -32, -47, -33, -116, 4, Ascii.DLE, 5, 6, -15, -2, -2, -5, -2, Ascii.NAK, Ascii.FS, 19, 19, -7, -24, -11, -18, -20};
    }

    static {
        A04();
    }

    @Nullable
    @RequiresApi(api = 21)
    public static WebResourceResponse A00(XT xt, WebResourceRequest webResourceRequest, Uri uri, String str, HashMap<String, String> map) throws IOException {
        String strA02 = A02(85, 5, 49);
        try {
            C0817Or c0817Or = new C0817Or(uri, QN.A05(xt).A0E(xt));
            int iAvailable = c0817Or.available();
            if (iAvailable <= 0) {
                A05(xt, 1, new Pair[]{new Pair(A02(61, 9, 77), String.valueOf(iAvailable))});
                return null;
            }
            String strA03 = A03(webResourceRequest.getRequestHeaders());
            if (strA03 != null) {
                try {
                    C0815Op c0815OpA01 = A01(strA03);
                    boolean z = c0815OpA01.A03;
                    String rangeHeader = A01[7];
                    if (rangeHeader.charAt(0) == '8') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A01;
                    strArr[5] = "V65aPOMRpqA07";
                    strArr[6] = "uUbGIz9l3eQBVw2CYc6n";
                    if (!z) {
                        Pair[] pairArr = new Pair[1];
                        String strA04 = c0815OpA01.A02 != null ? c0815OpA01.A02 : A02(90, 4, 76);
                        String rangeHeader2 = A02(94, 5, 44);
                        pairArr[0] = new Pair(rangeHeader2, strA04);
                        A05(xt, 0, pairArr);
                        return null;
                    }
                    int i = c0815OpA01.A01;
                    int rangeEnd = c0815OpA01.A00 == -1 ? iAvailable - 1 : c0815OpA01.A00;
                    A06(map, iAvailable);
                    map.put(A02(31, 13, 81), A02(75, 6, 17) + i + A02(1, 1, 52) + rangeEnd + A02(2, 1, 110) + iAvailable);
                    xt.A0D().A51();
                    return new WebResourceResponse(str, null, 206, A02(46, 15, 36), map, c0817Or);
                } catch (NumberFormatException e) {
                    String rangeHeader3 = e.toString();
                    A05(xt, 3, new Pair[]{new Pair(strA02, rangeHeader3)});
                    return null;
                }
            }
            xt.A0D().A51();
            A06(map, iAvailable);
            return new WebResourceResponse(str, null, 200, A02(44, 2, 15), map, c0817Or);
        } catch (IOException e2) {
            A05(xt, 2, new Pair[]{new Pair(strA02, e2.toString())});
            return null;
        }
    }

    @RequiresApi(api = 21)
    public static C0815Op A01(String str) {
        if (str == null) {
            C0815Op c0815Op = new C0815Op();
            c0815Op.A03 = false;
            c0815Op.A02 = null;
            return c0815Op;
        }
        String[] strArrSplit = str.split(A02(3, 1, 90));
        if (strArrSplit.length >= 2) {
            if (A02(70, 5, 60).equals(strArrSplit[0].toLowerCase(Locale.US).trim())) {
                String[] ranges = strArrSplit[1].trim().split(A02(0, 1, 2));
                if (ranges.length != 1) {
                    C0815Op c0815Op2 = new C0815Op();
                    c0815Op2.A03 = false;
                    c0815Op2.A02 = str;
                    return c0815Op2;
                }
                String[] strArrSplit2 = strArrSplit[1].trim().split(A02(1, 1, 52));
                C0815Op c0815Op3 = new C0815Op();
                c0815Op3.A03 = true;
                c0815Op3.A02 = str;
                c0815Op3.A01 = TextUtils.isEmpty(strArrSplit2[0]) ? 0 : Integer.parseInt(strArrSplit2[0]);
                if (strArrSplit2.length > 1) {
                    c0815Op3.A00 = TextUtils.isEmpty(strArrSplit2[1]) ? -1 : Integer.parseInt(strArrSplit2[1]);
                } else {
                    c0815Op3.A00 = -1;
                }
                return c0815Op3;
            }
        }
        C0815Op c0815Op4 = new C0815Op();
        c0815Op4.A03 = false;
        c0815Op4.A02 = str;
        return c0815Op4;
    }

    @Nullable
    public static String A03(Map<String, String> map) {
        for (String str : map.keySet()) {
            String lowerCase = str.toLowerCase(Locale.US);
            String header = A02(94, 5, 44);
            if (header.equals(lowerCase)) {
                String header2 = map.get(str);
                return header2;
            }
        }
        return null;
    }

    public static void A05(XT xt, int i, Pair<String, String>[] pairArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A02(81, 4, 70), i);
            for (Pair<String, String> pair : pairArr) {
                jSONObject.put((String) pair.first, pair.second);
            }
        } catch (JSONException unused) {
        }
        xt.A0D().A50(jSONObject.toString());
    }

    public static void A06(HashMap<String, String> map, int i) {
        map.put(A02(4, 13, 50), A02(70, 5, 60));
        map.put(A02(17, 14, 52), String.valueOf(i));
    }
}
