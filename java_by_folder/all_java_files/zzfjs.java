package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfjs<InputT, OutputT> extends zzfjx<OutputT> {
    private static final Logger zza = Logger.getLogger(zzfjs.class.getName());

    @NullableDecl
    private zzfgu<? extends zzfla<? extends InputT>> zzb;
    private final boolean zzc;
    private final boolean zzd;

    zzfjs(zzfgu<? extends zzfla<? extends InputT>> zzfguVar, boolean z, boolean z2) {
        super(zzfguVar.size());
        if (zzfguVar == null) {
            throw null;
        }
        this.zzb = zzfguVar;
        this.zzc = z;
        this.zzd = z2;
    }

    static /* synthetic */ void zzA(zzfjs zzfjsVar, zzfgu zzfguVar) {
        int iZzD = zzfjsVar.zzD();
        int i = 0;
        zzfes.zzb(iZzD >= 0, "Less than 0 remaining futures");
        if (iZzD == 0) {
            if (zzfguVar != null) {
                zzfja it = zzfguVar.iterator();
                while (it.hasNext()) {
                    Future<? extends InputT> future = (Future) it.next();
                    if (!future.isCancelled()) {
                        zzfjsVar.zzK(i, future);
                    }
                    i++;
                }
            }
            zzfjsVar.zzE();
            zzfjsVar.zzx();
            zzfjsVar.zzB(2);
        }
    }

    private final void zzI(Throwable th) {
        if (th == null) {
            throw null;
        }
        if (this.zzc && !zzi(th) && zzL(zzC(), th)) {
            zzJ(th);
        } else if (th instanceof Error) {
            zzJ(th);
        }
    }

    private static void zzJ(Throwable th) {
        zza.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void zzK(int i, Future<? extends InputT> future) {
        try {
            zzw(i, zzfks.zzq(future));
        } catch (ExecutionException e) {
            zzI(e.getCause());
        } catch (Throwable th) {
            zzI(th);
        }
    }

    private static boolean zzL(Set<Throwable> set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    static /* synthetic */ zzfgu zzy(zzfjs zzfjsVar, zzfgu zzfguVar) {
        zzfjsVar.zzb = null;
        return null;
    }

    void zzB(int i) {
        this.zzb = null;
    }

    final void zza() {
        if (this.zzb.isEmpty()) {
            zzx();
            return;
        }
        if (!this.zzc) {
            zzfjr zzfjrVar = new zzfjr(this, this.zzd ? this.zzb : null);
            zzfja<? extends zzfla<? extends InputT>> it = this.zzb.iterator();
            while (it.hasNext()) {
                it.next().zze(zzfjrVar, zzfkg.INSTANCE);
            }
            return;
        }
        zzfja<? extends zzfla<? extends InputT>> it2 = this.zzb.iterator();
        int i = 0;
        while (it2.hasNext()) {
            zzfla<? extends InputT> next = it2.next();
            next.zze(new zzfjq(this, next, i), zzfkg.INSTANCE);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjx
    final void zzb(Set<Throwable> set) {
        if (set == null) {
            throw null;
        }
        if (isCancelled()) {
            return;
        }
        zzL(set, zzk());
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final String zzc() {
        zzfgu<? extends zzfla<? extends InputT>> zzfguVar = this.zzb;
        if (zzfguVar == null) {
            return super.zzc();
        }
        String strValueOf = String.valueOf(zzfguVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 8);
        sb.append("futures=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final void zzd() {
        zzfgu<? extends zzfla<? extends InputT>> zzfguVar = this.zzb;
        zzB(1);
        if ((zzfguVar != null) && isCancelled()) {
            boolean zZzg = zzg();
            zzfja<? extends zzfla<? extends InputT>> it = zzfguVar.iterator();
            while (it.hasNext()) {
                it.next().cancel(zZzg);
            }
        }
    }

    abstract void zzw(int i, @NullableDecl InputT inputt);

    abstract void zzx();
}
