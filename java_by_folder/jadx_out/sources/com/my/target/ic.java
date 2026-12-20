package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ic {
    public static boolean pu;

    public static void ab(Context context) {
        if (ae.enabled || pu) {
            return;
        }
        try {
            Integer num = (Integer) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get("com.my.target.debugMode");
            if (num != null && num.intValue() == 1) {
                ae.enabled = true;
            }
        } catch (Throwable unused) {
        }
        pu = true;
    }
}
