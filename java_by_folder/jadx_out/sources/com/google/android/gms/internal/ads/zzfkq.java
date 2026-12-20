package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfkq<V> implements Runnable {
    final Future<V> zza;
    final zzfko<? super V> zzb;

    zzfkq(Future<V> future, zzfko<? super V> zzfkoVar) {
        this.zza = future;
        this.zzb = zzfkoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Future<V> future = this.zza;
        if ((future instanceof zzfls) && (thZza = zzflt.zza((zzfls) future)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzfks.zzq(this.zza));
        } catch (Error e) {
            e = e;
            this.zzb.zza(e);
        } catch (RuntimeException e2) {
            e = e2;
            this.zzb.zza(e);
        } catch (ExecutionException e3) {
            this.zzb.zza(e3.getCause());
        }
    }

    public final String toString() {
        zzfem zzfemVarZza = zzfen.zza(this);
        zzfemVarZza.zza(this.zzb);
        return zzfemVarZza.toString();
    }
}
