package com.fyber.inneractive.sdk.util;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class t {
    public List<b> a;
    public boolean b;
    public Context c;
    public BroadcastReceiver d;

    public interface b {
        void a(boolean z);
    }

    /* synthetic */ t(byte b2) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static class a {
        private static t a = new t(0);
    }

    private t() {
        this.a = new CopyOnWriteArrayList();
    }

    final synchronized void a(Context context, Intent intent) {
        boolean zIsKeyguardLocked;
        try {
            zIsKeyguardLocked = ((KeyguardManager) context.getSystemService("keyguard")).isKeyguardLocked();
        } catch (Exception unused) {
            IAlog.b("%sFailed to get lock screen status", IAlog.a(this));
            zIsKeyguardLocked = false;
        }
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.b = true;
        } else if (("android.intent.action.SCREEN_ON".equals(intent.getAction()) && !zIsKeyguardLocked) || "android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.b = false;
        }
        IAlog.b("%sNew screen state is locked: %s. number of listeners: %d", IAlog.a(this), Boolean.valueOf(this.b), Integer.valueOf(this.a.size()));
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this.b);
        }
    }

    public final synchronized void a() {
        if (this.c != null) {
            IAlog.b("%sremoving screen state receiver and destroying singleton", IAlog.a(this));
            this.c.unregisterReceiver(this.d);
            this.c = null;
            this.d = null;
            this.a.clear();
        }
    }
}
