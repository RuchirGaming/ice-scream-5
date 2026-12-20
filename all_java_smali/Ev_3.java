package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ev implements InterfaceC1683my<TelephonyManager, String> {
    final /* synthetic */ Gv a;

    Ev(Gv gv) {
        this.a = gv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String apply(TelephonyManager telephonyManager) throws Throwable {
        return telephonyManager.getSimOperatorName();
    }
}
