package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C2000zd implements InterfaceC1683my<WifiManager, Integer> {
    final /* synthetic */ Context a;
    final /* synthetic */ Cd b;

    C2000zd(Cd cd, Context context) {
        this.b = cd;
        this.a = context;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(WifiManager wifiManager) throws Throwable {
        if (!this.b.f() || !this.b.e.i(this.a)) {
            return null;
        }
        int iIntValue = ((Integer) wifiManager.getClass().getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue();
        if (iIntValue > 10) {
            iIntValue -= 10;
        }
        return Integer.valueOf(iIntValue);
    }
}
