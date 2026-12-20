package com.fyber.inneractive.sdk.util;

import com.ironsource.network.ConnectivityService;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum ac {
    UNKNOWN(""),
    ETHERNET(ConnectivityService.NETWORK_TYPE_3G),
    WIFI("wifi"),
    MOBILE_3G(ConnectivityService.NETWORK_TYPE_3G),
    MOBILE_4G("4g");

    public final String f;

    ac(String str) {
        this.f = str;
    }

    public static ac a() {
        int iC = k.c();
        if (iC != 0) {
            if (iC == 1) {
                return WIFI;
            }
            if (iC != 2 && iC != 3 && iC != 4 && iC != 5) {
                if (iC == 9) {
                    return ETHERNET;
                }
                return UNKNOWN;
            }
        }
        return k.d() == 13 ? MOBILE_4G : MOBILE_3G;
    }
}
