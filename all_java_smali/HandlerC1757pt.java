package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class HandlerC1757pt extends Handler {
    final /* synthetic */ RunnableC1990yt a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HandlerC1757pt(RunnableC1990yt runnableC1990yt, Looper looper) {
        super(looper);
        this.a = runnableC1990yt;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what != 100) {
            return;
        }
        this.a.f();
        try {
            this.a.d.unbindService(this.a.a);
        } catch (Throwable unused) {
            this.a.n.reportEvent("socket_unbind_has_thrown_exception");
        }
    }
}
