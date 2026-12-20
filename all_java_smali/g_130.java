package com.bytedance.sdk.openadsdk.preload.geckox.utils;

import android.content.Context;

/* JADX INFO: compiled from: LibLoader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class g {
    private static Context a;

    public static void a(Context context) {
        if (context != null) {
            a = context;
        }
    }

    public static void a(String str) {
        System.loadLibrary(str);
    }
}
