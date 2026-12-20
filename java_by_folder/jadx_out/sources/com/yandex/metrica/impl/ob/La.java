package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.RemoteException;
import com.yandex.metrica.IMetricaService;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
interface La {
    C1579jb a();

    void a(IMetricaService iMetricaService, Ee ee) throws RemoteException;

    void a(IMetricaService iMetricaService, W w, Ic ic) throws RemoteException;

    Context b();

    void b(IMetricaService iMetricaService, Ee ee) throws RemoteException;
}
