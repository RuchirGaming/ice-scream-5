package com.pgl.sys.ces.a;

import android.content.Context;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class f {
    public static String a(Context context) {
        String str = null;
        try {
            com.pgl.sys.ces.d.a aVarE = com.pgl.sys.ces.b.e();
            if (aVarE != null) {
                aVarE.a();
                str = "[<!>][<!>][<!>]";
            }
        } catch (Throwable unused) {
        }
        return str == null ? "" : str.trim();
    }

    public static String b(Context context) {
        return context == null ? new JSONArray().toString() : "[]";
    }

    public static String c(Context context) {
        return "";
    }
}
