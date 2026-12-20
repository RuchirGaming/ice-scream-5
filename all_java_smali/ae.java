package com.my.target;

import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ae {
    public static boolean enabled = false;

    public static void a(String str) {
        if (enabled) {
            if (str == null) {
                str = "null";
            }
            Log.d("[myTarget]", str);
        }
    }

    public static void b(String str) {
        if (enabled) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTarget]", str);
        }
    }

    public static void c(String str) {
        if (str == null) {
            str = "null";
        }
        Log.i("[myTarget]", str);
    }
}
