package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzflm<V> extends zzfki<V> {

    @NullableDecl
    private zzfla<V> zza;

    @NullableDecl
    private ScheduledFuture<?> zzb;

    private zzflm(zzfla<V> zzflaVar) {
        if (zzflaVar == null) {
            throw null;
        }
        this.zza = zzflaVar;
    }

    static <V> zzfla<V> zza(zzfla<V> zzflaVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzflm zzflmVar = new zzflm(zzflaVar);
        zzflk zzflkVar = new zzflk(zzflmVar);
        zzflmVar.zzb = scheduledExecutorService.schedule(zzflkVar, j, timeUnit);
        zzflaVar.zze(zzflkVar, zzfkg.INSTANCE);
        return zzflmVar;
    }

    static /* synthetic */ ScheduledFuture zzy(zzflm zzflmVar, ScheduledFuture scheduledFuture) {
        zzflmVar.zzb = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final String zzc() {
        zzfla<V> zzflaVar = this.zza;
        ScheduledFuture<?> scheduledFuture = this.zzb;
        if (zzflaVar == null) {
            return null;
        }
        String strValueOf = String.valueOf(zzflaVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 14);
        sb.append("inputFuture=[");
        sb.append(strValueOf);
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        String string = sb.toString();
        if (scheduledFuture == null) {
            return string;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return string;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 43);
        sb2.append(strValueOf2);
        sb2.append(", remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfjl
    protected final void zzd() {
        zzl(this.zza);
        ScheduledFuture<?> scheduledFuture = this.zzb;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza = null;
        this.zzb = null;
    }
}
