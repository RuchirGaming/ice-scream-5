package com.yandex.metrica.impl.ob;

import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1862tv implements InterfaceC1683my<TelephonyManager, List<CellInfo>> {
    final /* synthetic */ C1888uv a;

    C1862tv(C1888uv c1888uv) {
        this.a = c1888uv;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<CellInfo> apply(TelephonyManager telephonyManager) throws Throwable {
        return telephonyManager.getAllCellInfo();
    }
}
