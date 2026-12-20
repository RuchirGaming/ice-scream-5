package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: InitHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class k {
    public static volatile boolean a = false;
    private static volatile HandlerThread e;
    private static volatile Handler f;
    private static volatile Handler g;
    private static AtomicBoolean d = new AtomicBoolean(false);
    public static AtomicBoolean b = new AtomicBoolean(false);
    public static volatile boolean c = false;

    private static void c(Context context) {
    }

    static {
        e = null;
        g = null;
        e = new HandlerThread("tt_pangle_thread_init", 10);
        e.start();
        g = new Handler(e.getLooper());
    }

    public static void a() {
        Context contextA;
        if (n.h().d() && (contextA = n.a()) != null) {
            try {
                com.bytedance.sdk.adnet.a.a(new com.bytedance.sdk.openadsdk.j.d(contextA));
                com.bytedance.sdk.adnet.a.a(true);
                com.bytedance.sdk.adnet.a.a(contextA, (Application) contextA, com.bytedance.sdk.openadsdk.multipro.b.b());
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Context context) {
        c(context);
        ad.a();
        ah.a(context);
        b(context);
        n.i().a();
        q.a().a(i.a(context));
        n.g().a();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a();
        com.bytedance.sdk.openadsdk.core.video.b.a.a().b();
    }

    private static void b(Context context) {
        c.a(context).a("uuid", UUID.randomUUID().toString());
    }

    public static Handler b() {
        if (e == null || !e.isAlive()) {
            synchronized (k.class) {
                if (e == null || !e.isAlive()) {
                    e = new HandlerThread("tt_pangle_thread_init", 10);
                    e.start();
                    g = new Handler(e.getLooper());
                }
            }
        }
        return g;
    }

    public static Handler c() {
        if (f == null) {
            synchronized (k.class) {
                if (f == null) {
                    f = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f;
    }
}
