package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Su implements InterfaceC1683my<TelephonyManager, Integer> {
    final /* synthetic */ Tu a;

    Su(Tu tu) {
        this.a = tu;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(TelephonyManager telephonyManager) {
        return Integer.valueOf(telephonyManager.getCallState());
    }
}
