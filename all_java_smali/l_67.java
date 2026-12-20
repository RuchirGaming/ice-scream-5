package com.bytedance.sdk.openadsdk.d;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.tapjoy.TJAdUnitConstants;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: OpenAppSuccEvent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class l {
    private static volatile l a;
    private HandlerThread b;
    private final Handler c;
    private final Executor d = Executors.newCachedThreadPool();
    private b e = b.a();
    private Map<String, Object> f;

    public static l a() {
        if (a == null) {
            synchronized (l.class) {
                if (a == null) {
                    a = new l();
                }
            }
        }
        return a;
    }

    private l() {
        if (this.b == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.b = handlerThread;
            handlerThread.start();
        }
        this.c = new Handler(this.b.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.d.l.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                a aVar = null;
                if (message.obj != null && (message.obj instanceof a)) {
                    aVar = (a) message.obj;
                }
                if (aVar == null) {
                    return true;
                }
                l.this.b(aVar);
                return true;
            }
        });
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.i iVar, String str) {
        Message messageObtainMessage = this.c.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = a.a(iVar, str, this.f);
        messageObtainMessage.sendToTarget();
    }

    private void a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.b();
        if (aVar.a() * this.e.a > this.e.b) {
            c(aVar.a(false));
            return;
        }
        Message messageObtainMessage = this.c.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = aVar;
        this.c.sendMessageDelayed(messageObtainMessage, this.e.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        if (aVar == null) {
            return;
        }
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (ag.c(contextA, contextA.getPackageName())) {
            a(aVar);
        } else {
            c(aVar.a(true));
        }
    }

    private void c(a aVar) {
        if (aVar == null) {
            return;
        }
        this.d.execute(aVar);
    }

    /* JADX INFO: compiled from: OpenAppSuccEvent.java */
    private static class a implements Serializable, Runnable {
        public final AtomicInteger a = new AtomicInteger(0);
        public final AtomicBoolean b = new AtomicBoolean(false);
        public com.bytedance.sdk.openadsdk.core.e.i c;
        public String d;
        public Map<String, Object> e;

        public static a a(com.bytedance.sdk.openadsdk.core.e.i iVar, String str, Map<String, Object> map) {
            return new a(iVar, str, map);
        }

        public a() {
        }

        public a(com.bytedance.sdk.openadsdk.core.e.i iVar, String str, Map<String, Object> map) {
            this.c = iVar;
            this.d = str;
            this.e = map;
        }

        public a a(boolean z) {
            this.b.set(z);
            return this;
        }

        public int a() {
            return this.a.get();
        }

        public void b() {
            this.a.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == null || TextUtils.isEmpty(this.d)) {
                com.bytedance.sdk.openadsdk.utils.q.a("materialMeta or eventTag is null, pls check");
            } else {
                e.f(com.bytedance.sdk.openadsdk.core.n.a(), this.c, this.d, this.b.get() ? "dpl_success" : "dpl_failed", this.e);
            }
        }
    }

    /* JADX INFO: compiled from: OpenAppSuccEvent.java */
    private static class b {
        public int a = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
        public int b = 5000;

        public static b a() {
            return new b();
        }
    }
}
