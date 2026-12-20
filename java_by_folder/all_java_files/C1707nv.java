package com.yandex.metrica.impl.ob;

import android.telephony.CellIdentityGsm;
import android.telephony.CellInfoGsm;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1707nv extends Qu<CellInfoGsm> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(CellInfoGsm cellInfoGsm, Vu.a aVar) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        aVar.a(1).b(Integer.valueOf(cellIdentity.getCid())).c(Integer.valueOf(cellIdentity.getLac())).l(Integer.valueOf(cellInfoGsm.getCellSignalStrength().getDbm())).j(Integer.valueOf(cellIdentity.getMnc())).i(Integer.valueOf(cellIdentity.getMcc()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(CellInfoGsm cellInfoGsm, Vu.a aVar) {
        if (C1818sd.a(24)) {
            aVar.a(Integer.valueOf(cellInfoGsm.getCellIdentity().getArfcn()));
        }
    }
}
