package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gx {
    private static HashSet<c> b;
    private static final String a = gx.class.getSimpleName();
    private static boolean c = false;

    /* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
    static class b {
        static final gx a = new gx(0);
    }

    /* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
    public interface c {
        void a(boolean z);
    }

    /* synthetic */ gx(byte b2) {
        this();
    }

    public static gx a() {
        return b.a;
    }

    private gx() {
    }

    public void a(Context context, c cVar) {
        if (b == null) {
            b = new LinkedHashSet();
            Application application = (Application) context.getApplicationContext();
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.inmobi.media.gx.1
                        private final Handler b = new a(Looper.getMainLooper());
                        private WeakReference<Activity> c;

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        private void a(Activity activity) {
                            WeakReference<Activity> weakReference = this.c;
                            if (weakReference == null || weakReference.get() != activity) {
                                this.c = new WeakReference<>(activity);
                            }
                            this.b.removeMessages(1001);
                            this.b.sendEmptyMessage(1002);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            a(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                            a(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            WeakReference<Activity> weakReference = this.c;
                            if (weakReference == null || weakReference.get() == activity) {
                                this.b.sendEmptyMessageDelayed(1001, 3000L);
                            }
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        }
        b.add(cVar);
    }

    public static void b() {
        c = true;
    }

    public static void c() {
        c = false;
    }

    /* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
    static class a extends Handler {
        boolean a;

        a(Looper looper) {
            super(looper);
            this.a = true;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (gx.c) {
                return;
            }
            if (message.what == 1001 && this.a) {
                this.a = false;
                gx.a(false);
                String unused = gx.a;
            } else {
                if (message.what != 1002 || this.a) {
                    return;
                }
                this.a = true;
                gx.a(true);
                String unused2 = gx.a;
            }
        }
    }

    static /* synthetic */ void a(boolean z) {
        if (gu.c() == null) {
            return;
        }
        Iterator<c> it = b.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(z);
            } catch (Exception unused) {
            }
        }
    }
}
