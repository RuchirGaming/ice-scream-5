package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ad extends BroadcastReceiver {
    final /* synthetic */ T a;
    final /* synthetic */ CountDownLatch b;
    final /* synthetic */ Cd c;

    Ad(Cd cd, T t, CountDownLatch countDownLatch) {
        this.c = cd;
        this.a = t;
        this.b = countDownLatch;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.a.a(this.c.n());
        this.b.countDown();
        synchronized (this.c) {
            this.c.c.unregisterReceiver(this);
            this.c.i = false;
        }
    }
}
