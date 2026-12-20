package com.yandex.metrica.impl.ob;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1896vd implements InterfaceC1683my<WifiManager, List<ScanResult>> {
    final /* synthetic */ Cd a;

    C1896vd(Cd cd) {
        this.a = cd;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<ScanResult> apply(WifiManager wifiManager) throws Throwable {
        return wifiManager.getScanResults();
    }
}
