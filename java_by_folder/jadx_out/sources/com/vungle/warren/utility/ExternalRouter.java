package com.vungle.warren.utility;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ExternalRouter {
    public static final String TAG = ExternalRouter.class.getSimpleName();

    public static boolean launch(String str, Context context, ActivityManager.LeftApplicationCallback leftApplicationCallback) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                Intent uri = Intent.parseUri(str, 0);
                uri.setFlags(268435456);
                ActivityManager.startWhenForeground(context, uri, leftApplicationCallback);
                return true;
            } catch (Exception e) {
                Log.e(TAG, "Error while opening url" + e.getLocalizedMessage());
                Log.d(TAG, "Cannot open url " + str);
            }
        }
        return false;
    }
}
