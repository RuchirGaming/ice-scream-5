package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: compiled from: AESUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    public static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strA = a(jSONObject.toString());
                if (!TextUtils.isEmpty(strA)) {
                    jSONObject2.put(TJAdUnitConstants.String.MESSAGE, strA);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put(TJAdUnitConstants.String.MESSAGE, jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable th) {
                q.a(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject2.put(TJAdUnitConstants.String.MESSAGE, jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a();
        String strA2 = a(strA, 32);
        String strB = b();
        String strA3 = null;
        if (strA2 != null && strB != null) {
            strA3 = com.bytedance.sdk.openadsdk.c.a.a(str, strB, strA2);
        }
        return 3 + strA + strB + strA3;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strA = a(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strA == null) ? str : com.bytedance.sdk.openadsdk.c.a.b(str.substring(49), strSubstring, strA);
    }

    public static String a() {
        String strA = a(16);
        if (strA == null || strA.length() != 32) {
            return null;
        }
        return strA;
    }

    public static String a(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String b() {
        String strA = a(8);
        if (strA == null || strA.length() != 16) {
            return null;
        }
        return strA;
    }

    public static String a(int i) {
        try {
            byte[] bArr = new byte[i];
            new SecureRandom().nextBytes(bArr);
            return i.a(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
