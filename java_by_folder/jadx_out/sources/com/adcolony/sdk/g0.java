package com.adcolony.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class g0 {
    g0() {
    }

    String a() {
        if (c()) {
            return "wifi";
        }
        return b() ? "cell" : "none";
    }

    boolean b() {
        Context contextB = a.b();
        if (contextB == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) contextB.getApplicationContext().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            int type = activeNetworkInfo.getType();
            return type == 0 || type >= 2;
        } catch (SecurityException e) {
            new z.a().a("SecurityException - please ensure you added the ").a("ACCESS_NETWORK_STATE permission: ").a(e.toString()).a(z.i);
            return false;
        } catch (Exception e2) {
            new z.a().a("Exception occurred when retrieving activeNetworkInfo in ").a("ADCNetwork.using_mobile(): ").a(e2.toString()).a(z.j);
            return false;
        }
    }

    boolean c() {
        Context contextB = a.b();
        if (contextB == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) contextB.getApplicationContext().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
        } catch (SecurityException e) {
            new z.a().a("SecurityException - please ensure you added the ").a("ACCESS_NETWORK_STATE permission: ").a(e.toString()).a(z.i);
            return false;
        } catch (Exception e2) {
            new z.a().a("Exception occurred when retrieving activeNetworkInfo in ").a("ADCNetwork.using_wifi(): ").a(e2.toString()).a(z.j);
            return false;
        }
    }
}
