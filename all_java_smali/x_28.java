package com.bytedance.sdk.openadsdk.g.a;

import android.text.TextUtils;

/* JADX INFO: compiled from: SerializeHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class x {
    private static boolean a;

    static String a() {
        return "";
    }

    static String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"code\":");
        sb.append(th instanceof r ? ((r) th).a : 0);
        sb.append("}");
        return sb.toString();
    }

    static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = a ? str.substring(1, str.length() - 1) : "";
        String str2 = "{\"code\":1,\"__data\":" + str;
        if (!strSubstring.isEmpty()) {
            return str2 + "," + strSubstring + "}";
        }
        return str2 + "}";
    }

    static void a(boolean z) {
        a = z;
    }
}
