package com.yandex.metrica.impl.ob;

import android.telephony.CellInfoCdma;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1653lv extends Qu<CellInfoCdma> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(CellInfoCdma cellInfoCdma, Vu.a aVar) {
        aVar.l(Integer.valueOf(cellInfoCdma.getCellSignalStrength().getDbm()));
        aVar.a(2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Qu
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(CellInfoCdma cellInfoCdma, Vu.a aVar) {
    }
}
