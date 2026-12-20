package com.yandex.metrica.impl.ob;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1922wd implements InterfaceC1683my<WifiManager, WifiInfo> {
    final /* synthetic */ Cd a;

    C1922wd(Cd cd) {
        this.a = cd;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WifiInfo apply(WifiManager wifiManager) throws Throwable {
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo == null) {
            return connectionInfo;
        }
        if ("00:00:00:00:00:00".equals(connectionInfo.getBSSID()) || "02:00:00:00:00:00".equals(connectionInfo.getBSSID()) || connectionInfo.getIpAddress() == 0) {
            return null;
        }
        return connectionInfo;
    }
}
