package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfjx<OutputT> extends zzfjl.zzi<OutputT> {
    private static final zzfju zzaJ;
    private static final Logger zzaK = Logger.getLogger(zzfjx.class.getName());
    private volatile int remaining;
    private volatile Set<Throwable> seenExceptions = null;

    static {
        zzfju zzfjwVar;
        Throwable th;
        zzfjt zzfjtVar = null;
        try {
            zzfjwVar = new zzfjv(AtomicReferenceFieldUpdater.newUpdater(zzfjx.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(zzfjx.class, "remaining"));
            th = null;
        } catch (Throwable th2) {
            zzfjwVar = new zzfjw(zzfjtVar);
            th = th2;
        }
        zzaJ = zzfjwVar;
        if (th != null) {
            zzaK.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    zzfjx(int i) {
        this.remaining = i;
    }

    static /* synthetic */ int zzH(zzfjx zzfjxVar) {
        int i = zzfjxVar.remaining - 1;
        zzfjxVar.remaining = i;
        return i;
    }

    final Set<Throwable> zzC() {
        Set<Throwable> set = this.seenExceptions;
        if (set != null) {
            return set;
        }
        Set<Throwable> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zzb(setNewSetFromMap);
        zzaJ.zza(this, null, setNewSetFromMap);
        return this.seenExceptions;
    }

    final int zzD() {
        return zzaJ.zzb(this);
    }

    final void zzE() {
        this.seenExceptions = null;
    }

    abstract void zzb(Set<Throwable> set);
}
