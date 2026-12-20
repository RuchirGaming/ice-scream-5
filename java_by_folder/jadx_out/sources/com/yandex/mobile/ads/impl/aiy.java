package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aiy implements aiw {
    private static final Object a = new Object();
    private static volatile aiy b;
    private boolean d;
    private final Object c = new Object();
    private final Map<aiz, Void> e = new WeakHashMap();
    private final Application.ActivityLifecycleCallbacks f = new Application.ActivityLifecycleCallbacks() { // from class: com.yandex.mobile.ads.impl.aiy.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            synchronized (aiy.this.c) {
                Iterator it = new HashSet(aiy.this.e.keySet()).iterator();
                while (it.hasNext()) {
                    ((aiz) it.next()).a(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            synchronized (aiy.this.c) {
                Iterator it = new HashSet(aiy.this.e.keySet()).iterator();
                while (it.hasNext()) {
                    ((aiz) it.next()).b(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            synchronized (aiy.this.c) {
                if (aiy.this.e.isEmpty()) {
                    aiy.this.a(activity);
                }
            }
        }
    };

    aiy() {
    }

    public static aiy a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new aiy();
                }
            }
        }
        return b;
    }

    private boolean b() {
        boolean z;
        synchronized (this.c) {
            z = this.d;
        }
        return z;
    }

    @Override // com.yandex.mobile.ads.impl.aiw
    public final void a(Context context, aiz aizVar) {
        synchronized (this.c) {
            this.e.put(aizVar, null);
            if (!b()) {
                try {
                    ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.f);
                    this.d = true;
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.aiw
    public final void b(Context context, aiz aizVar) {
        synchronized (this.c) {
            this.e.remove(aizVar);
            if (this.e.isEmpty()) {
                a(context);
            }
        }
    }

    final void a(Context context) {
        try {
            if (b()) {
                ((Application) context.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f);
                this.d = false;
            }
        } catch (Throwable unused) {
        }
    }
}
