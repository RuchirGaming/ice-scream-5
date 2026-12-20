package com.yandex.metrica.impl.ob;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ServiceConnectionC1731ot implements ServiceConnection {
    final /* synthetic */ RunnableC1990yt a;

    ServiceConnectionC1731ot(RunnableC1990yt runnableC1990yt) {
        this.a = runnableC1990yt;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
