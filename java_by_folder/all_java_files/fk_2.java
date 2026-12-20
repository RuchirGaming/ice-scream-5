package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinEventTypes;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fk {
    private static final Comparator<ScanResult> a = new Comparator<ScanResult>() { // from class: com.yandex.mobile.ads.impl.fk.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(ScanResult scanResult, ScanResult scanResult2) {
            return scanResult.level - scanResult2.level;
        }
    };

    public static Integer a(Context context) {
        try {
            String strSubstring = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator().substring(0, 3);
            if (!TextUtils.isEmpty(strSubstring)) {
                return Integer.valueOf(Integer.parseInt(strSubstring));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Integer b(Context context) {
        try {
            String strSubstring = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator().substring(3);
            if (!TextUtils.isEmpty(strSubstring)) {
                return Integer.valueOf(Integer.parseInt(strSubstring));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String c(Context context) {
        try {
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            if (TextUtils.isEmpty(networkOperatorName)) {
                return null;
            }
            return networkOperatorName;
        } catch (Exception unused) {
        }
    }

    public static String d(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo.getType() == 0) {
                return activeNetworkInfo.getSubtypeName();
            }
            return activeNetworkInfo.getTypeName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static Integer e(Context context) {
        try {
            int cid = ((GsmCellLocation) ((TelephonyManager) context.getSystemService("phone")).getCellLocation()).getCid();
            if (-1 != cid) {
                return Integer.valueOf(cid & 65535);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Integer f(Context context) {
        try {
            int lac = ((GsmCellLocation) ((TelephonyManager) context.getSystemService("phone")).getCellLocation()).getLac();
            if (-1 != lac) {
                return Integer.valueOf(lac & 65535);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String g(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (!wifiManager.isWifiEnabled()) {
                return null;
            }
            List<ScanResult> scanResults = wifiManager.getScanResults();
            ScanResult[] scanResultArr = (ScanResult[]) kk.a(scanResults.toArray(new ScanResult[scanResults.size()]));
            Arrays.sort(scanResultArr, Collections.reverseOrder(a));
            if (scanResultArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                int iMin = Math.min(3, scanResultArr.length);
                int i = 0;
                while (i < iMin) {
                    sb.append(scanResultArr[i].BSSID);
                    sb.append(",");
                    sb.append(scanResultArr[i].level);
                    i++;
                    sb.append(i < iMin ? ";" : "");
                }
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Integer h(Context context) {
        try {
            Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra < 0 || intExtra2 <= 0) {
                return null;
            }
            return Integer.valueOf(Math.round((intExtra / intExtra2) * 100.0f));
        } catch (Exception unused) {
            return null;
        }
    }

    public static int i(Context context) {
        Point pointJ = j(context);
        return Math.min(pointJ.x, pointJ.y);
    }

    public static Point j(Context context) {
        int height;
        int i;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 17) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
            height = displayMetrics.heightPixels;
        } else {
            try {
                Method method = Display.class.getMethod("getRawHeight", new Class[0]);
                int iIntValue = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                height = ((Integer) method.invoke(defaultDisplay, new Object[0])).intValue();
                i = iIntValue;
            } catch (Exception unused) {
                int width = defaultDisplay.getWidth();
                height = defaultDisplay.getHeight();
                i = width;
            }
        }
        return new Point(i, height);
    }
}
