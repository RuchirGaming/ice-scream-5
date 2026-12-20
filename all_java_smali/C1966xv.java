package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1966xv implements InterfaceC1683my<TelephonyManager, String> {
    final /* synthetic */ C2018zv a;

    C1966xv(C2018zv c2018zv) {
        this.a = c2018zv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String apply(TelephonyManager telephonyManager) throws Throwable {
        if (this.a.b.h(this.a.a.g())) {
            return telephonyManager.getDeviceId();
        }
        return null;
    }
}
