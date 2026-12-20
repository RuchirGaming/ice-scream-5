package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lx {
    private final WifiManager a;
    private WifiManager.WifiLock b;
    private boolean c;
    private boolean d;

    public lx(Context context) {
        this.a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    public final void a(boolean z) {
        this.d = z;
        WifiManager.WifiLock wifiLock = this.b;
        if (wifiLock != null) {
            if (this.c && z) {
                wifiLock.acquire();
            } else {
                this.b.release();
            }
        }
    }
}
