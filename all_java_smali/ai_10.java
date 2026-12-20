package com.bytedance.sdk.openadsdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: WeakHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class ai extends Handler {
    private final WeakReference<a> a;

    /* JADX INFO: compiled from: WeakHandler.java */
    public interface a {
        void a(Message message);
    }

    public ai(a aVar) {
        this.a = new WeakReference<>(aVar);
    }

    public ai(Looper looper, a aVar) {
        super(looper);
        this.a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
