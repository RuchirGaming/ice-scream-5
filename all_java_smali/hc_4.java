package com.inmobi.media;

import android.content.Context;

/* JADX INFO: compiled from: PermissionUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hc {
    private static final String a = hc.class.getSimpleName();

    public static boolean a(Context context, String str) {
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Exception unused) {
        }
    }
}
