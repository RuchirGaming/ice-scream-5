package com.tapjoy.internal;

import android.app.Activity;
import android.opengl.GLSurfaceView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gt {
    private static Activity b;
    private static final bt<GLSurfaceView> c = new bt<>();
    private static final bt<Thread> d = new bt<>();
    public static final av a = new av() { // from class: com.tapjoy.internal.gt.1
        @Override // com.tapjoy.internal.av
        public final boolean a(Runnable runnable) {
            GLSurfaceView gLSurfaceView = (GLSurfaceView) gt.c.a();
            if (gLSurfaceView == null) {
                return false;
            }
            gLSurfaceView.queueEvent(runnable);
            return true;
        }
    };

    private gt() {
    }

    static void a(GLSurfaceView gLSurfaceView) {
        c.a(gLSurfaceView);
        gLSurfaceView.queueEvent(new Runnable() { // from class: com.tapjoy.internal.gt.2
            @Override // java.lang.Runnable
            public final void run() {
                gt.d.a(Thread.currentThread());
            }
        });
    }

    public static Activity a() {
        Activity activity = b;
        return activity == null ? b.a() : activity;
    }

    public static Thread b() {
        return d.a();
    }
}
