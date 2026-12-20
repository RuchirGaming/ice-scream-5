package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.pm.ActivityInfo;
import com.yandex.mobile.ads.AdActivity;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hh {
    public static void a(Context context) {
        try {
            ActivityInfo activityInfo = null;
            for (ActivityInfo activityInfo2 : context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities) {
                if (AdActivity.a.equals(activityInfo2.name)) {
                    activityInfo = activityInfo2;
                    break;
                }
            }
            if (activityInfo != null) {
                boolean z = ((activityInfo.configChanges & 16) > 0) & true & ((activityInfo.configChanges & 32) > 0) & ((activityInfo.configChanges & 128) > 0) & ((activityInfo.configChanges & 256) > 0) & ((activityInfo.configChanges & 512) > 0);
                if (kk.a(13)) {
                    z = z & ((activityInfo.configChanges & 1024) > 0) & ((activityInfo.configChanges & 2048) > 0);
                }
                if (z) {
                    return;
                }
            }
        } catch (Exception unused) {
        }
        throw new IllegalStateException("Ad Activity into the AndroidManifest.xml is integrated wrong");
    }
}
