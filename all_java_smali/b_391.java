package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ActivityLifecycleListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    public static String a = "pangle_event_timer_ten_min";
    public static boolean b = false;
    public static long c;
    public static long d;
    private AtomicInteger e = new AtomicInteger(0);
    private AtomicBoolean f = new AtomicBoolean(false);
    private HashSet<Integer> g = new HashSet<>();
    private long h = 0;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.e.incrementAndGet() > 0) {
            this.f.set(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == null) {
            return;
        }
        this.g.add(Integer.valueOf(activity.hashCode()));
        if (this.h == 0) {
            this.h = SystemClock.elapsedRealtime();
        } else if (SystemClock.elapsedRealtime() - this.h > 300000) {
            this.h = SystemClock.elapsedRealtime();
            activity.sendBroadcast(new Intent(a));
        }
        com.bytedance.sdk.adnet.a.a(activity);
        if (b) {
            return;
        }
        c = System.currentTimeMillis();
        b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.e.decrementAndGet() == 0) {
            this.f.set(true);
        }
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity != null) {
            this.g.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    public boolean a() {
        return this.f.get();
    }

    private void b() {
        com.bytedance.sdk.openadsdk.l.e.b(new com.bytedance.sdk.openadsdk.l.g("reportSdkUseTime") { // from class: com.bytedance.sdk.openadsdk.utils.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.a()) {
                    b.b = false;
                    b.d = System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.i.a.a().a(b.c / 1000, b.d / 1000, !com.bytedance.sdk.openadsdk.core.k.b.get() ? 1 : 0);
                    com.bytedance.sdk.openadsdk.core.k.b.set(false);
                }
            }
        });
    }
}
