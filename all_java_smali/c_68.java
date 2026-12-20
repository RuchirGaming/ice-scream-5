package com.bytedance.sdk.openadsdk.d;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.openadsdk.d.j;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AdEventDispatcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c<T extends j> {
    private h<T> a;
    private Handler b;
    private AtomicBoolean c;

    public c(f<T> fVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, h.b bVar, h.a aVar) {
        this.a = new h<>(fVar, oVar, bVar, aVar);
        this.c = new AtomicBoolean(false);
    }

    public c(f<T> fVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, h.b bVar, h.a aVar, h<T> hVar) {
        this.a = hVar;
        this.c = new AtomicBoolean(false);
    }

    c() {
    }

    public synchronized void a() {
        if ((this.c == null || !this.c.get()) && this.a.getLooper() == null) {
            if (this.c != null && !this.c.get()) {
                this.a.start();
                Handler handler = new Handler(this.a.getLooper(), this.a);
                this.b = handler;
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = 5;
                this.b.sendMessageDelayed(messageObtainMessage, 10000L);
                this.c.set(true);
            }
        }
    }

    public void b() {
        this.c.set(false);
        this.a.quit();
        this.b.removeCallbacksAndMessages(null);
    }

    public void a(T t) {
        if (!this.c.get()) {
            a();
        }
        Message messageObtainMessage = this.b.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = t;
        this.b.sendMessage(messageObtainMessage);
    }

    public static a c() {
        return a.e();
    }

    public static b d() {
        return b.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AdEventDispatcher.java */
    public static class a extends c<com.bytedance.sdk.openadsdk.d.a> {
        private static volatile a a;

        @Override // com.bytedance.sdk.openadsdk.d.c
        public void a(com.bytedance.sdk.openadsdk.d.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.d.c
        public void b() {
        }

        public static a e() {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
            return a;
        }

        a() {
        }

        @Override // com.bytedance.sdk.openadsdk.d.c
        public synchronized void a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AdEventDispatcher.java */
    public static class b extends c<com.bytedance.sdk.openadsdk.i.b.c.a> {
        private static volatile b a;

        @Override // com.bytedance.sdk.openadsdk.d.c
        public void a(com.bytedance.sdk.openadsdk.i.b.c.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.d.c
        public void b() {
        }

        public static b e() {
            if (a == null) {
                synchronized (b.class) {
                    if (a == null) {
                        a = new b();
                    }
                }
            }
            return a;
        }

        b() {
        }

        @Override // com.bytedance.sdk.openadsdk.d.c
        public synchronized void a() {
        }
    }
}
