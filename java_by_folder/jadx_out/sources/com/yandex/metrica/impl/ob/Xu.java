package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Xu implements InterfaceC1683my<TelephonyManager, String> {
    final /* synthetic */ C1546hv a;

    Xu(C1546hv c1546hv) {
        this.a = c1546hv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String apply(TelephonyManager telephonyManager) throws Throwable {
        if (!this.a.d.a(this.a.b.g())) {
            return "unknown";
        }
        return (String) C1546hv.a.get(telephonyManager.getNetworkType(), "unknown");
    }
}
