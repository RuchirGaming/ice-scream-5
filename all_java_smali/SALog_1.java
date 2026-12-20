package com.sensorsdata.analytics.android.minisdk;

import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class SALog {
    private static Yodo1SensorsDataAPI mYodo1SensorsDataAPI;

    private SALog() {
    }

    public static void d(String str, String str2) {
        try {
            if (mYodo1SensorsDataAPI.isDebugMode()) {
                Log.i(str, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void d(String str, String str2, Throwable th) {
        try {
            if (mYodo1SensorsDataAPI.isDebugMode()) {
                Log.i(str, str2, th);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void i(String str, String str2) {
        try {
            if (Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue()) {
                Log.i(str, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void i(String str, String str2, Throwable th) {
        try {
            if (Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue()) {
                Log.i(str, str2, th);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void i(String str, Throwable th) {
        try {
            if (Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue()) {
                Log.i(str, "", th);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void init(Yodo1SensorsDataAPI yodo1SensorsDataAPI) {
        mYodo1SensorsDataAPI = yodo1SensorsDataAPI;
    }
}
