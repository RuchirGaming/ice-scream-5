package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1438dv implements InterfaceC1683my<TelephonyManager, Integer> {
    final /* synthetic */ C1546hv a;

    C1438dv(C1546hv c1546hv) {
        this.a = c1546hv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(TelephonyManager telephonyManager) throws Throwable {
        String networkOperator = telephonyManager.getNetworkOperator();
        String strSubstring = !TextUtils.isEmpty(networkOperator) ? networkOperator.substring(0, 3) : null;
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(strSubstring));
    }
}
