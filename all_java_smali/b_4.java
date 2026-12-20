package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import java.util.Collections;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class b {
    private static Application a;
    private static int b;
    private static final bt<Activity> c = new bt<>();
    private static final Set<Activity> d = Collections.synchronizedSet(new at());
    private static final bt<Activity> e = new bt<>();

    public static boolean b() {
        return b > 0;
    }

    @Nullable
    public static Activity c() {
        Activity activity;
        Activity activityA = c.a();
        if (activityA != null) {
            return activityA;
        }
        synchronized (d) {
            activity = (Activity) jv.a(d.iterator());
        }
        return activity;
    }

    public static void a(Activity activity) {
        c.a(activity);
    }

    public static synchronized void a(Application application) {
        if (a != application) {
            a = application;
        }
    }

    public static void b(Activity activity) {
        b++;
        c.a(activity);
        d.add(activity);
    }

    public static void c(Activity activity) {
        b--;
        c.a = null;
        d.remove(activity);
        if (b < 0) {
            b = 0;
        }
    }

    @Nullable
    public static Activity a() {
        Activity activityA = e.a();
        return activityA == null ? c() : activityA;
    }
}
