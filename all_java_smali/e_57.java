package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: compiled from: TTPathConst.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class e {
    public static String a = "com.bytedance.openadsdk";
    public static String b = "content://" + a + ".TTMultiProvider";

    static {
        a();
    }

    public static void a() {
        if (n.a() != null) {
            a = n.a().getPackageName();
            b = "content://" + a + ".TTMultiProvider";
        }
    }
}
