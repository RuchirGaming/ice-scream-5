package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Fv implements InterfaceC1683my<TelephonyManager, Boolean> {
    final /* synthetic */ Gv a;

    Fv(Gv gv) {
        this.a = gv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean apply(TelephonyManager telephonyManager) throws Throwable {
        if (this.a.b.h(this.a.a.g())) {
            return Boolean.valueOf(telephonyManager.isNetworkRoaming());
        }
        return null;
    }
}
