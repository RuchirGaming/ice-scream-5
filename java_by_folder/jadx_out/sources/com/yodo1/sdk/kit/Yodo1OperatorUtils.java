package com.yodo1.sdk.kit;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.network.ConnectivityService;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1OperatorUtils {
    public static final int CHANNEL_ID_cmcc = 1;
    public static final int CHANNEL_ID_default = 0;
    public static final int CHANNEL_ID_telecom = 2;
    public static final int CHANNEL_ID_unicom = 4;
    private static TelephonyManager a = null;
    private static String b = "";

    private static boolean a(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        a = telephonyManager;
        if (telephonyManager == null) {
            return false;
        }
        switch (telephonyManager.getNetworkType()) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 4:
            case 7:
            case 11:
            default:
                return false;
        }
    }

    public static String getHostIp() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getIMEI(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        a = telephonyManager;
        if (telephonyManager == null || !Yodo1PermissonUtils.hasPermission(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            String deviceId = a.getDeviceId();
            if (TextUtils.isEmpty(deviceId) || "0".equals(deviceId) || "000000000000000".equals(deviceId)) {
                deviceId = "";
            }
            YLog.d("Android Q 适配无法获取IMEI");
            return deviceId;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getIMSI(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        a = telephonyManager;
        if (telephonyManager == null || !Yodo1PermissonUtils.hasPermission(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        try {
            String deviceId = a.getDeviceId();
            if (TextUtils.isEmpty(deviceId) || "0".equals(deviceId) || "000000000000000".equals(deviceId)) {
                deviceId = "";
            }
            YLog.d("Android Q 适配无法获取IMSI");
            return deviceId;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getNetWorkType(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = (connectivityManager == null || !Yodo1PermissonUtils.hasPermission(context, "android.permission.ACCESS_NETWORK_STATE")) ? null : connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "NETWORKTYPE_INVALID";
        }
        String typeName = activeNetworkInfo.getTypeName();
        if ("WIFI".equalsIgnoreCase(typeName)) {
            return "wifi";
        }
        if (!"MOBILE".equalsIgnoreCase(typeName)) {
            return "";
        }
        if (TextUtils.isEmpty(Proxy.getDefaultHost())) {
            return a(context) ? ConnectivityService.NETWORK_TYPE_3G : "2g";
        }
        return "wap";
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    public static int getNetworkType(Context context) {
        byte b2;
        String netWorkType = getNetWorkType(context);
        int iHashCode = netWorkType.hashCode();
        if (iHashCode != 1653) {
            if (iHashCode != 1684) {
                if (iHashCode != 1715) {
                    if (iHashCode != 1746) {
                        if (iHashCode == 3649301 && netWorkType.equals("wifi")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                    } else if (netWorkType.equals("5g")) {
                        b2 = 4;
                    } else {
                        b2 = -1;
                    }
                } else if (netWorkType.equals("4g")) {
                    b2 = 3;
                } else {
                    b2 = -1;
                }
            } else if (netWorkType.equals(ConnectivityService.NETWORK_TYPE_3G)) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (netWorkType.equals("2g")) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            return 100;
        }
        if (b2 == 1) {
            return 3;
        }
        if (b2 == 2) {
            return 2;
        }
        if (b2 != 3) {
            return b2 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int getOperatorType(Context context) {
        YLog.e("getSIM,getOperatorType,不再支持,一律为0。");
        return 0;
    }

    public static String getProvidersName(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        a = telephonyManager;
        if (telephonyManager != null && Yodo1PermissonUtils.hasPermission(context, "android.permission.READ_PHONE_STATE")) {
            b = a.getSubscriberId();
        }
        Log.i("Yodo1OperatorUtils", "IMSI == " + b);
        String str = b;
        if (str == null || str.length() < 1 || a.getSimState() == 1) {
            return null;
        }
        return b.substring(0, 5);
    }
}
