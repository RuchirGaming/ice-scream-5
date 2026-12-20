package com.bytedance.sdk.openadsdk.video.d;

import android.util.Log;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static boolean a = false;
    private static int b = 4;

    public static void a(int i) {
        b = i;
    }

    public static void a() {
        a = true;
        a(3);
    }

    public static boolean b() {
        return a;
    }

    public static void a(String str, Object... objArr) {
        if (a && objArr != null && b <= 3) {
            Log.v(str, a(objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        if (a && objArr != null && b <= 4) {
            Log.v(str, a(objArr));
        }
    }

    private static String a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            sb.append(obj == null ? "null" : obj.toString());
            sb.append(" ");
        }
        return sb.toString();
    }
}
