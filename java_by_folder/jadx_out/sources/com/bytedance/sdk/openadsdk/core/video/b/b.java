package com.bytedance.sdk.openadsdk.core.video.b;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.d.e;
import java.util.HashMap;

/* JADX INFO: compiled from: PlayableEvent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    public static void a(Context context, i iVar) {
        if (iVar != null) {
            if (iVar.x() || iVar.w()) {
                e.g(context, iVar, "playable_preload", "preload_start", null);
            }
        }
    }

    public static void a(Context context, i iVar, long j, long j2) {
        if (iVar != null) {
            if (iVar.x() || iVar.w()) {
                HashMap map = new HashMap();
                map.put("loadzip_success_time", Long.valueOf(j));
                map.put("unzip_success_time", Long.valueOf(j2));
                e.g(context, iVar, "playable_preload", "preload_success", map);
            }
        }
    }

    public static void a(Context context, i iVar, int i, String str) {
        if (iVar != null) {
            if (iVar.x() || iVar.w()) {
                HashMap map = new HashMap();
                map.put("error_code", Integer.valueOf(i));
                map.put("error_reason", str);
                e.g(context, iVar, "playable_preload", "preload_fail", map);
            }
        }
    }
}
