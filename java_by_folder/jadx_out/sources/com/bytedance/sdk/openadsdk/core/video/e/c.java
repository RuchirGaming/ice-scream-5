package com.bytedance.sdk.openadsdk.core.video.e;

import android.os.Build;
import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: compiled from: VideoPreloadUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    public static void a(com.bytedance.sdk.openadsdk.k.f.b bVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            com.bytedance.sdk.openadsdk.video.b.a aVar = new com.bytedance.sdk.openadsdk.video.b.a();
            aVar.b(bVar.c);
            aVar.a(bVar.a);
            aVar.a(bVar.b);
            com.bytedance.sdk.openadsdk.video.a.b.a.a(n.a(), aVar);
            return;
        }
        com.bytedance.sdk.openadsdk.k.f.a.a().a(bVar);
    }
}
