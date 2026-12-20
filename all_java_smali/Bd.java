package com.yandex.metrica.impl.ob;

import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Bd implements InterfaceC1683my<WifiManager, Boolean> {
    final /* synthetic */ Cd a;

    Bd(Cd cd) {
        this.a = cd;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean apply(WifiManager wifiManager) throws Throwable {
        return Boolean.valueOf(wifiManager.startScan());
    }
}
