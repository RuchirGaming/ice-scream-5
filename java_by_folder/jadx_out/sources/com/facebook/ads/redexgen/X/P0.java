package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class P0 {
    public static byte[] A00;
    public static String[] A01 = {"xPMOoUfbkmQ5kvnU3jbgLL47OcFEjU7z", "1dodMLotzUEJucQn2MWgY64F", "Ei0kY7ZOP", "czo3jP2JN", "", "hHdeWCinA2EaAz86iaUgwk6OrkZVXmHI", "CkfkaUvdCRi5J5AIUl6JSr62iIVQ3RiE", "AT3hLPm3hPYjZ73rxoY4ER"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{69, 114, 114, 111, 114, 32, 116, 114, 97, 110, 115, 102, 111, 114, 109, 105, 110, 103, 32, 74, 83, 79, 78, 32, 105, 110, 32, 117, 112, 100, 97, 116, 101, 67, 97, 99, 104, 101, 100, 85, 114, 108, 115, 54, 52, 39, 58, 32, 38, 48, 57, 123, 102, 113, 126, 114, 118, 124, SignedBytes.MAX_POWER_OF_TWO, 108, 123, 116, SignedBytes.MAX_POWER_OF_TWO, 115, 126, 102, 122, 109, SignedBytes.MAX_POWER_OF_TWO, 124, 112, 114, 111, 126, 113, 118, 112, 113, SignedBytes.MAX_POWER_OF_TWO, 105, 118, 122, 104, SignedBytes.MAX_POWER_OF_TWO, 119, 107, 114, 115, SignedBytes.MAX_POWER_OF_TWO, 106, 109, 115, 85, 72, 95, 80, 92, 88, 82, 110, 66, 85, 90, 110, 93, 80, 72, 84, 67, 110, 89, 69, 92, 93, 110, 68, 67, 93, 43, 32, 42, 17, 45, 47, 60, 42, 17, 39, 35, 47, 41, 43, 61, 2, 8, 4, 5, 76, 72, 68, 66, SignedBytes.MAX_POWER_OF_TWO, 104, 111, 113, Ascii.NAK, 10, 7, 6, Ascii.FF, 60, Ascii.SYN, 17, Ascii.SI};
    }

    static {
        A02();
    }

    public static C0825Oz A00(XT xt, JSONObject jSONObject, C7J c7j, C0678Jb c0678Jb, C0803Ob c0803Ob, boolean z) {
        boolean updateUrls;
        String strA0P;
        String strA0P2;
        boolean z2 = z;
        String strA01 = A01(142, 3, 82);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String strOptString = jSONObject.optString(A01(92, 26, 126));
        String strOptString2 = jSONObject.optString(A01(51, 41, 80));
        arrayList3.add(strOptString);
        arrayList3.add(strOptString2);
        if (z2) {
            strA0P = c7j.A0P(strOptString);
            strA0P2 = c7j.A0P(strOptString2);
            if (strOptString.equals(strA0P) || strOptString2.equals(strA0P2)) {
                z2 = false;
                updateUrls = false;
            } else {
                updateUrls = z2;
            }
        } else {
            updateUrls = z2;
            strA0P = strOptString;
            strA0P2 = strOptString2;
        }
        c0678Jb.A02(EnumC0677Ja.A0P, null);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(133, 4, 36));
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString(strA01) != null) {
                arrayList.add(jSONObjectOptJSONObject.optString(strA01));
                if (updateUrls) {
                    jSONObjectOptJSONObject.put(strA01, c7j.A0O(jSONObjectOptJSONObject.optString(strA01)));
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(118, 15, 1));
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString3 = jSONArrayOptJSONArray.optString(i);
                    arrayList.add(strOptString3);
                    if (updateUrls) {
                        jSONArrayOptJSONArray.put(i, c7j.A0O(strOptString3));
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(A01(43, 8, 26));
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    A03(arrayList, arrayList2, jSONArrayOptJSONArray2.optJSONObject(i2), c7j, updateUrls);
                }
            } else {
                A03(arrayList, arrayList2, jSONObject, c7j, updateUrls);
            }
        } catch (JSONException unused) {
            c0803Ob.A04(C04218m.A0v, A01(0, 43, 79));
        }
        return new C0825Oz(jSONObject, strA0P, strA0P2, arrayList, arrayList2, arrayList3, z2);
    }

    public static void A03(ArrayList<String> arrayList, ArrayList<String> arrayList2, JSONObject jSONObject, C7J c7j, boolean z) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(137, 5, 106));
        if (jSONObjectOptJSONObject != null) {
            String strA01 = A01(142, 3, 82);
            if (A01[1].length() == 1) {
                throw new RuntimeException();
            }
            A01[7] = "G1neCcMuoIIVUH8A2yIEObncf";
            if (jSONObjectOptJSONObject.optString(strA01) != null) {
                String strOptString = jSONObjectOptJSONObject.optString(strA01);
                arrayList.add(strOptString);
                if (z) {
                    jSONObjectOptJSONObject.put(strA01, c7j.A0O(strOptString));
                }
            }
        }
        String strA02 = A01(145, 9, 44);
        if (!TextUtils.isEmpty(jSONObject.optString(strA02))) {
            String strOptString2 = jSONObject.optString(strA02);
            arrayList2.add(strOptString2);
            if (z) {
                jSONObject.put(strA02, c7j.A0P(strOptString2));
            }
        }
    }
}
