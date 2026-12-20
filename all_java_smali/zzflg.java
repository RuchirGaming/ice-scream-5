package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzflg extends zzfld implements ScheduledExecutorService, zzflb {
    final ScheduledExecutorService zza;

    zzflg(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        if (scheduledExecutorService == null) {
            throw null;
        }
        this.zza = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        zzflp zzflpVarZza = zzflp.zza(runnable, null);
        return new zzfle(zzflpVarZza, this.zza.schedule(zzflpVarZza, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzflf zzflfVar = new zzflf(runnable);
        return new zzfle(zzflfVar, this.zza.scheduleAtFixedRate(zzflfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzflf zzflfVar = new zzflf(runnable);
        return new zzfle(zzflfVar, this.zza.scheduleWithFixedDelay(zzflfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        zzflp zzflpVar = new zzflp(callable);
        return new zzfle(zzflpVar, this.zza.schedule(zzflpVar, j, timeUnit));
    }
}
