package com.yandex.metrica.impl.ob;

import android.os.RemoteException;
import com.yandex.metrica.IMetricaService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Tc extends Uc.e {
    final /* synthetic */ Ee b;
    final /* synthetic */ Uc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Tc(Uc uc, Ee ee) {
        super(uc, null);
        this.c = uc;
        this.b = ee;
    }

    @Override // com.yandex.metrica.impl.ob.Uc.e
    void a(IMetricaService iMetricaService) throws RemoteException {
        this.c.a.a(iMetricaService, this.b);
    }
}
