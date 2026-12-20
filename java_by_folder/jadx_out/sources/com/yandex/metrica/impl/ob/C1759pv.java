package com.yandex.metrica.impl.ob;

import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoWcdma;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1759pv extends Qu<CellInfo> {
    @Override // com.yandex.metrica.impl.ob.Qu
    protected void b(CellInfo cellInfo, Vu.a aVar) {
        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        aVar.a(3).b(Integer.valueOf(cellIdentity.getCid())).c(Integer.valueOf(cellIdentity.getLac())).i(Integer.valueOf(cellIdentity.getMcc())).j(Integer.valueOf(cellIdentity.getMnc())).k(Integer.valueOf(cellIdentity.getPsc())).l(Integer.valueOf(cellInfoWcdma.getCellSignalStrength().getDbm()));
    }

    @Override // com.yandex.metrica.impl.ob.Qu
    protected void c(CellInfo cellInfo, Vu.a aVar) {
        if (C1818sd.a(24)) {
            aVar.a(Integer.valueOf(((CellInfoWcdma) cellInfo).getCellIdentity().getUarfcn()));
        }
    }
}
