package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzfke<T> extends zzfkz<T> {
    private final Executor zza;
    final /* synthetic */ zzfkf zzb;

    zzfke(zzfkf zzfkfVar, Executor executor) {
        this.zzb = zzfkfVar;
        if (executor == null) {
            throw null;
        }
        this.zza = executor;
    }

    abstract void zzb(T t);

    @Override // com.google.android.gms.internal.ads.zzfkz
    final boolean zzd() {
        return this.zzb.isDone();
    }

    final void zze() {
        try {
            this.zza.execute(this);
        } catch (RejectedExecutionException e) {
            this.zzb.zzi(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final void zzf(T t, Throwable th) {
        zzfkf.zzI(this.zzb, null);
        if (th == null) {
            zzb(t);
            return;
        }
        if (th instanceof ExecutionException) {
            this.zzb.zzi(th.getCause());
        } else if (th instanceof CancellationException) {
            this.zzb.cancel(false);
        } else {
            this.zzb.zzi(th);
        }
    }
}
