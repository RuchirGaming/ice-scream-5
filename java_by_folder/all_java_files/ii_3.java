package com.inmobi.media;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;

/* JADX INFO: compiled from: WifiInfoUtil.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ii {
    public static boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean a(int i) {
        return !a(i, 2);
    }

    public static ih a(boolean z, boolean z2) {
        Context contextC = gu.c();
        ih ihVar = null;
        String str = null;
        if (contextC == null) {
            return null;
        }
        try {
            WifiInfo connectionInfo = ((WifiManager) contextC.getSystemService("wifi")).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            String bssid = connectionInfo.getBSSID();
            String ssid = connectionInfo.getSSID();
            if (bssid == null || a(z, ssid)) {
                return null;
            }
            ih ihVar2 = new ih();
            try {
                ihVar2.a = a(bssid);
                if (ssid != null && ssid.startsWith("\"") && ssid.endsWith("\"")) {
                    ssid = ssid.substring(1, ssid.length() - 1);
                }
                if (!z2) {
                    str = ssid;
                }
                ihVar2.b = str;
                ihVar2.c = connectionInfo.getRssi();
                ihVar2.d = connectionInfo.getIpAddress();
                return ihVar2;
            } catch (Exception e) {
                e = e;
                ihVar = ihVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        fq.a().a(new gq(e));
        return ihVar;
    }

    static boolean a(boolean z, String str) {
        return z && str != null && str.endsWith("_nomap");
    }

    static long a(String str) {
        String[] strArrSplit = str.split("\\:");
        byte[] bArr = new byte[6];
        for (int i = 0; i < 6; i++) {
            try {
                bArr[i] = (byte) Integer.parseInt(strArrSplit[i], 16);
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }
        return ((((long) bArr[0]) & 255) << 40) | ((((long) bArr[3]) & 255) << 16) | (((long) bArr[5]) & 255) | ((((long) bArr[4]) & 255) << 8) | ((((long) bArr[2]) & 255) << 24) | ((((long) bArr[1]) & 255) << 32);
    }
}
