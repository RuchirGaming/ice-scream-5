package com.bytedance.sdk.openadsdk.video.d;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: VideoUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    public static int a;

    public static Activity a(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
