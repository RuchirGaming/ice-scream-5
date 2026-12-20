package com.yandex.metrica;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class l extends IMetricaService.a {
    final /* synthetic */ MetricaService a;

    l(MetricaService metricaService) {
        this.a = metricaService;
    }

    @Override // com.yandex.metrica.IMetricaService
    @Deprecated
    public void a(String str, int i, String str2, Bundle bundle) throws RemoteException {
        this.a.b.a(str, i, str2, bundle);
    }

    @Override // com.yandex.metrica.IMetricaService
    public void b(Bundle bundle) throws RemoteException {
        this.a.b.b(bundle);
    }

    @Override // com.yandex.metrica.IMetricaService
    public void c(Bundle bundle) throws RemoteException {
        this.a.b.c(bundle);
    }

    @Override // com.yandex.metrica.IMetricaService
    public void d(Bundle bundle) throws RemoteException {
        this.a.b.d(bundle);
    }
}
