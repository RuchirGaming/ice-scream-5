package com.yandex.metrica.impl.ob;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.yandex.metrica.IMetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ServiceConnectionC1553ib implements ServiceConnection {
    final /* synthetic */ C1579jb a;

    ServiceConnectionC1553ib(C1579jb c1579jb) {
        this.a = c1579jb;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.f = IMetricaService.a.a(iBinder);
        this.a.i();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.a.f = null;
        this.a.j();
    }
}
