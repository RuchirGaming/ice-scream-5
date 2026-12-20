package com.yandex.mobile.ads.impl;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class am extends BroadcastReceiver {
    private static volatile am d;
    private static final Object e = new Object();
    private WeakHashMap<b, Object> c = new WeakHashMap<>();
    private int b = a.c;
    private boolean a = false;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};
    }

    public interface b {
        void a(Intent intent);
    }

    private am() {
    }

    public static am a() {
        if (d == null) {
            synchronized (e) {
                if (d == null) {
                    d = new am();
                }
            }
        }
        return d;
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        if (intent != null) {
            intent.getAction();
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                this.b = a.b;
            } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                this.b = a.c;
            } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                this.b = a.a;
            }
            a(intent);
        }
    }

    public final synchronized void a(b bVar, Context context) {
        if (context != null) {
            try {
                this.c.put(bVar, null);
                if (!this.a) {
                    Context applicationContext = context.getApplicationContext();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                    applicationContext.registerReceiver(this, intentFilter);
                    this.a = true;
                }
            } catch (Exception unused) {
                b(bVar, context);
            }
        }
    }

    public final synchronized void b(b bVar, Context context) {
        if (context != null) {
            this.c.remove(bVar);
            try {
                if (this.a && this.c.isEmpty()) {
                    context.getApplicationContext().unregisterReceiver(this);
                    this.a = false;
                }
            } catch (Exception unused) {
            }
        }
    }

    private synchronized void a(Intent intent) {
        Iterator<b> it = this.c.keySet().iterator();
        while (it.hasNext()) {
            it.next().a(intent);
        }
    }

    public final synchronized boolean a(Context context) {
        boolean zC = c(context);
        ht htVarA = hs.a().a(context);
        if (htVarA == null || !htVarA.k()) {
            return zC && !b(context);
        }
        return zC;
    }

    private synchronized boolean b(Context context) {
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (Build.VERSION.SDK_INT < 16 || keyguardManager == null) {
            return this.b == a.b;
        }
        return keyguardManager.isKeyguardLocked();
    }

    private synchronized boolean c(Context context) {
        boolean zIsScreenOn;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (Build.VERSION.SDK_INT >= 20) {
            zIsScreenOn = powerManager.isInteractive();
        } else {
            zIsScreenOn = powerManager.isScreenOn();
        }
        return zIsScreenOn;
    }
}
