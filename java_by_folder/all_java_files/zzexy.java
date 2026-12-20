package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzexy implements zzexv {
    private final zzexv zza;
    private final Queue<zzexu> zzb = new LinkedBlockingQueue();
    private final int zzc = ((Integer) zzbba.zzc().zzb(zzbfq.zzfQ)).intValue();
    private final AtomicBoolean zzd = new AtomicBoolean(false);

    public zzexy(zzexv zzexvVar, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzexvVar;
        long jIntValue = ((Integer) zzbba.zzc().zzb(zzbfq.zzfP)).intValue();
        scheduledExecutorService.scheduleAtFixedRate(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzexx
            private final zzexy zza;

            {
                this.zza = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc();
            }
        }, jIntValue, jIntValue, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final void zza(zzexu zzexuVar) {
        if (this.zzb.size() < this.zzc) {
            this.zzb.offer(zzexuVar);
            return;
        }
        if (this.zzd.getAndSet(true)) {
            return;
        }
        Queue<zzexu> queue = this.zzb;
        zzexu zzexuVarZza = zzexu.zza("dropped_event");
        Map<String, String> mapZzj = zzexuVar.zzj();
        if (mapZzj.containsKey(Constants.ParametersKeys.ACTION)) {
            zzexuVarZza.zzc("dropped_action", mapZzj.get(Constants.ParametersKeys.ACTION));
        }
        queue.offer(zzexuVarZza);
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final String zzb(zzexu zzexuVar) {
        return this.zza.zzb(zzexuVar);
    }

    final /* bridge */ /* synthetic */ void zzc() {
        while (!this.zzb.isEmpty()) {
            this.zza.zza(this.zzb.remove());
        }
    }
}
