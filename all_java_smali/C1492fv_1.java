package com.yandex.metrica.impl.ob;

import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1492fv implements InterfaceC1683my<TelephonyManager, Integer> {
    final /* synthetic */ C1546hv a;

    C1492fv(C1546hv c1546hv) {
        this.a = c1546hv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(TelephonyManager telephonyManager) throws Throwable {
        if (!this.a.c.a(this.a.b.g())) {
            return null;
        }
        GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
        int cid = gsmCellLocation != null ? gsmCellLocation.getCid() : 1;
        if (1 != cid) {
            return Integer.valueOf(cid);
        }
        return null;
    }
}
