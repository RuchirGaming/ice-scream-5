package com.bytedance.sdk.openadsdk.multipro;

/* JADX INFO: compiled from: MultiGlobalInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {
    public static boolean a;
    public static boolean b;

    public static void a() {
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", (Boolean) true);
        a = true;
        b = true;
    }

    public static boolean b() {
        if (!b) {
            a = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", false);
            b = true;
        }
        return a;
    }
}
