package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Yu implements InterfaceC1683my<TelephonyManager, String> {
    final /* synthetic */ C1546hv a;

    Yu(C1546hv c1546hv) {
        this.a = c1546hv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String apply(TelephonyManager telephonyManager) throws Throwable {
        return telephonyManager.getNetworkOperatorName();
    }
}
