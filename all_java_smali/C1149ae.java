package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1149ae implements C6A {
    public static byte[] A01;
    public static String[] A02 = {"6ed60iFbyw4O0VClkceoZwkVaz", "1Noj8Rwr5CA27wajCyehlG0t", "GtZXESfkmlMC3ZdW", "MRULKW7dB4Z64SB2LTgGF3R4d8LEfmJR", "vApEtDGiCitQ7mYMvJS0OBzW", "koj", "8zJvQkXxVA", "coxDWwrM8IWdo7ilusiV4Y3aDk"};
    public static final String A03;
    public final XS A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {74, 119, 108, 106, 127, 123, 102, 96, 97, 47, 109, 122, 102, 99, 107, 102, 97, 104, 47, 73, 78, 65, 47, 99, 96, 104, 104, 102, 97, 104, 47, 69, 92, SignedBytes.MAX_POWER_OF_TWO, 65, 122, 81, 70, 81, Ascii.RS, Ascii.CAN, 35, Ascii.CAN, Ascii.GS, 8, Ascii.GS, 35, Ascii.DLE, 19, Ascii.ESC, Ascii.ESC, Ascii.NAK, Ascii.DC2, Ascii.ESC, 96, 107, 102, 5, 66, 74, Ascii.SYN, 0, 7, 38, 55, 92, 1, 10, Ascii.FF};
        String[] strArr = A02;
        if (strArr[1].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[1] = "DL3yCuobuuMgb5zF6sUKmxA9";
        strArr2[4] = "KanNEDagieP8OaiGnypNi6xK";
        A01 = bArr;
    }

    static {
        A01();
        A03 = C1149ae.class.getSimpleName();
    }

    public C1149ae(XS xs) {
        this.A00 = xs;
    }

    @Override // com.facebook.ads.redexgen.X.C6A
    public final void A91(String str, String str2, Map<String, String> map, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(65, 1, 1), str);
            jSONObject.put(A00(66, 1, 95), str2);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(A00(67, 2, 84), jSONObject2.toString());
            jSONObject.put(A00(54, 3, 51), str3);
            jSONObject.put(A00(58, 2, 22), str4);
            jSONObject.put(A00(60, 3, 66), str5);
            jSONObject.put(A00(63, 2, 114), str6);
            jSONObject.put(A00(57, 1, 87), A00(35, 4, 1));
            C04228n c04228n = new C04228n(jSONObject.toString());
            c04228n.A03(1);
            this.A00.A06().A8r(A00(39, 15, 77), 3202, c04228n);
        } catch (JSONException e) {
            Log.e(A03, A00(0, 35, 62), e);
        }
    }
}
