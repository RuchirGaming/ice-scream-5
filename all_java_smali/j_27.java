package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: compiled from: ExternalSpUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class j {
    public static void a(String str) {
        a("any_door_id", str);
    }

    public static String a() {
        return b("any_door_id", null);
    }

    private static void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(str, str2);
            } else {
                aa.a("", com.bytedance.sdk.openadsdk.core.n.a()).a(str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    private static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.b((String) null, str, str2);
            }
            return aa.a("", com.bytedance.sdk.openadsdk.core.n.a()).b(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
