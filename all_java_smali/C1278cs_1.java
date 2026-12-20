package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1278cs implements InterfaceC02210i {
    public static byte[] A08;
    public static String[] A09 = {"a8CS69kVNecuN9Nm4E1lChlBM", "ag8ss2YsLKCBvL1N8ZsAQ7i2G", "9IBuBVemd2S2dbE3BWmY83r4APvNrK7d", "ZoqrROBX", "uf7sNUy4ZjnbrmNcJuZuOOSXLwo6bRiZ", "LuNKGusWtlIWkNNSsxJCgMD8UDEcDleP", "s1ncMgVhGbgxvH35X0QQBiYqSsxlrK3j", "2ghFrXKxVbUZFk6auJt6qCgV8pKBUCZ9"};
    public final EnumC02200h A00;
    public final String A01;
    public final String A02;

    @Nullable
    public final String A03;
    public final String A04;
    public final String A05;
    public final Collection<String> A06;
    public final Map<String, String> A07;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A08 = new byte[]{9, Ascii.VT, Ascii.FS, 1, Ascii.RS, 9, Ascii.FS, 1, 7, 6, 55, Ascii.VT, 7, 5, 5, 9, 6, Ascii.FF, 4, 19, 59, 58, 43, 58, 60, 43, 54, 48, 49, 0, 44, 43, 45, 54, 49, 56, 44, 95, 84, 89, 72, 67, 74, 78, 95, 94, 101, 89, 74, 87, 53, 50, 42, 61, 48, 53, 56, 61, 40, 53, 51, 50, 3, 62, 57, 52, 61, 42, 53, 51, 46, 42, 38, 53, 44, 50, 55, 106, 98, 115, 102, 99, 102, 115, 102, 53, 34, 54, 50, 34, 52, 51, Ascii.CAN, 46, 35};
    }

    static {
        A02();
    }

    public C1278cs(String str, String str2, EnumC02200h enumC02200h, Collection<String> detectionStrings, Map<String, String> metadata, String str3, String str4, @Nullable String str5) {
        this.A04 = str;
        this.A01 = str2;
        this.A00 = enumC02200h;
        this.A06 = detectionStrings;
        this.A07 = metadata;
        this.A05 = str3;
        this.A02 = str4;
        this.A03 = str5;
    }

    public static C1278cs A00(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(A01(71, 6, 34));
        String markup = A01(0, 18, 13);
        String activationCommand = jSONObject.optString(markup);
        String markup2 = A01(85, 10, 34);
        String encryptedCPM = jSONObject.optString(markup2);
        String markup3 = A01(18, 2, 2);
        String strA02 = C0729Le.A02(jSONObject, markup3);
        String markup4 = A01(50, 21, 57);
        EnumC02200h enumC02200hA00 = EnumC02200h.A00(jSONObject.optString(markup4));
        try {
            String clientToken = jSONObject.optString(A01(20, 17, 58));
            jSONArray = new JSONArray(clientToken);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONArray = null;
        }
        Collection<String> collectionA01 = C02220j.A01(jSONArray);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(77, 8, 98));
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (true) {
                boolean zHasNext = itKeys.hasNext();
                if (A09[4].charAt(10) == 'n') {
                    String[] strArr = A09;
                    strArr[3] = "3Uh3uJOo";
                    strArr[1] = "LYOYANb7jIXToaEoAzTea1MWV";
                    if (!zHasNext) {
                        break;
                    }
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.optString(next));
                } else {
                    throw new RuntimeException();
                }
            }
        }
        return new C1278cs(strOptString, activationCommand, enumC02200hA00, collectionA01, map, encryptedCPM, strA02, C0729Le.A02(jSONObject, A01(37, 13, 95)));
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A04;
    }

    @Nullable
    public final String A05() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final String A61() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final Collection<String> A6K() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final EnumC02200h A6l() {
        return this.A00;
    }
}
