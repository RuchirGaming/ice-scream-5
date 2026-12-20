package com.sensorsdata.analytics.android.minisdk;

import android.content.Context;
import com.sensorsdata.analytics.android.minisdk.util.SensorsDataUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ConfigurationChecker {
    ConfigurationChecker() {
    }

    public static boolean checkBasicConfiguration(Context context) {
        return SensorsDataUtils.checkHasPermission(context, "android.permission.INTERNET");
    }
}
