package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class t extends com.google.android.play.core.listener.b<SplitInstallSessionState> {
    private static t c;
    private final Handler d;
    private final e e;
    private final Set<SplitInstallStateUpdatedListener> f;

    public t(Context context, e eVar) {
        super(new com.google.android.play.core.internal.ag("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.d = new Handler(Looper.getMainLooper());
        this.f = new LinkedHashSet();
        this.e = eVar;
    }

    public static synchronized t b(Context context) {
        if (c == null) {
            c = new t(context, l.a);
        }
        return c;
    }

    @Override // com.google.android.play.core.listener.b
    protected final void a(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        SplitInstallSessionState splitInstallSessionStateD = SplitInstallSessionState.d(bundleExtra);
        this.a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", splitInstallSessionStateD);
        f fVarA = this.e.a();
        if (splitInstallSessionStateD.status() != 3 || fVarA == null) {
            k(splitInstallSessionStateD);
        } else {
            fVarA.a(splitInstallSessionStateD.c(), new r(this, splitInstallSessionStateD, intent, context));
        }
    }

    final synchronized void c(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.f.add(splitInstallStateUpdatedListener);
    }

    final synchronized void d(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        this.f.remove(splitInstallStateUpdatedListener);
    }

    public final synchronized void k(SplitInstallSessionState splitInstallSessionState) {
        Iterator it = new LinkedHashSet(this.f).iterator();
        while (it.hasNext()) {
            ((SplitInstallStateUpdatedListener) it.next()).onStateUpdate(splitInstallSessionState);
        }
        super.i(splitInstallSessionState);
    }
}
