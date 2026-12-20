package com.bytedance.sdk.openadsdk.preload.geckox.utils;

/* JADX INFO: compiled from: ExceptionUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    public static void a(Throwable th) {
        if (e.a()) {
            com.bytedance.sdk.openadsdk.preload.geckox.h.b.b("gecko-debug-tag", "throwIfDebug:", th);
            throw new RuntimeException(th);
        }
        com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "throwIfDebug:", th);
    }
}
