package com.yandex.metrica.impl.ob;

import android.telephony.CellIdentityLte;
import android.telephony.CellInfoLte;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1733ov extends Qu<CellInfoLte> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(CellInfoLte cellInfoLte, Vu.a aVar) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        aVar.a(4).b(Integer.valueOf(cellIdentity.getCi())).c(Integer.valueOf(cellIdentity.getTac())).i(Integer.valueOf(cellIdentity.getMcc())).j(Integer.valueOf(cellIdentity.getMnc())).k(Integer.valueOf(cellIdentity.getPci())).l(Integer.valueOf(cellInfoLte.getCellSignalStrength().getDbm()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(CellInfoLte cellInfoLte, Vu.a aVar) {
        if (C1818sd.a(24)) {
            aVar.a(Integer.valueOf(cellInfoLte.getCellIdentity().getEarfcn()));
        }
        if (C1818sd.a(26)) {
            aVar.f(Integer.valueOf(cellInfoLte.getCellSignalStrength().getRsrq()));
            aVar.h(Integer.valueOf(cellInfoLte.getCellSignalStrength().getRssnr()));
        }
        if (C1818sd.a(28)) {
            aVar.d(Integer.valueOf(cellInfoLte.getCellIdentity().getBandwidth()));
        }
        if (C1818sd.a(29)) {
            aVar.g(Integer.valueOf(cellInfoLte.getCellSignalStrength().getRssi()));
        }
        if (C1818sd.a(26)) {
            aVar.e(Integer.valueOf(cellInfoLte.getCellSignalStrength().getCqi()));
        }
    }
}
