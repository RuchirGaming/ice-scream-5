package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcvi implements zzgdq<zzcvh> {
    private final zzgeb<zzcwx> zza;
    private final zzgeb<zzess> zzb;
    private final zzgeb<ScheduledExecutorService> zzc;
    private final zzgeb<Executor> zzd;

    public zzcvi(zzgeb<zzcwx> zzgebVar, zzgeb<zzess> zzgebVar2, zzgeb<ScheduledExecutorService> zzgebVar3, zzgeb<Executor> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcwx zzcwxVarZzb = this.zza.zzb();
        zzess zzessVarZza = ((zzctd) this.zzb).zza();
        ScheduledExecutorService scheduledExecutorServiceZzb = this.zzc.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzcvh(zzcwxVarZzb, zzessVarZza, scheduledExecutorServiceZzb, zzflbVar);
    }
}
