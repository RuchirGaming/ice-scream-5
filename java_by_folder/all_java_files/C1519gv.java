package com.yandex.metrica.impl.ob;

import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1519gv implements InterfaceC1683my<TelephonyManager, Integer> {
    final /* synthetic */ C1546hv a;

    C1519gv(C1546hv c1546hv) {
        this.a = c1546hv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer apply(TelephonyManager telephonyManager) throws Throwable {
        CellLocation cellLocation;
        int lac;
        if (!this.a.c.a(this.a.b.g()) || (cellLocation = telephonyManager.getCellLocation()) == null || 1 == (lac = ((GsmCellLocation) cellLocation).getLac())) {
            return null;
        }
        return Integer.valueOf(lac);
    }
}
