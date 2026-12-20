package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1974yd implements InterfaceC1683my<WifiManager, String> {
    final /* synthetic */ Context a;
    final /* synthetic */ Cd b;

    C1974yd(Cd cd, Context context) {
        this.b = cd;
        this.a = context;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String apply(WifiManager wifiManager) throws Throwable {
        WifiConfiguration wifiConfiguration;
        if (!C1818sd.a(26) && this.b.f() && this.b.e.i(this.a) && (wifiConfiguration = (WifiConfiguration) wifiManager.getClass().getMethod("getWifiApConfiguration", new Class[0]).invoke(wifiManager, new Object[0])) != null) {
            return wifiConfiguration.SSID;
        }
        return null;
    }
}
