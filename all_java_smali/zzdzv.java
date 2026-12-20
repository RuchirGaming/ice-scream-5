package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdzv implements zzgdq<zzdzu> {
    private final zzgeb<zzcrl> zza;
    private final zzgeb<zzdzb> zzb;
    private final zzgeb<zzcwj> zzc;
    private final zzgeb<ScheduledExecutorService> zzd;
    private final zzgeb<zzflb> zze;

    public zzdzv(zzgeb<zzcrl> zzgebVar, zzgeb<zzdzb> zzgebVar2, zzgeb<zzcwj> zzgebVar3, zzgeb<ScheduledExecutorService> zzgebVar4, zzgeb<zzflb> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdzu zzb() {
        zzcrl zzcrlVarZzb = this.zza.zzb();
        zzdzb zzdzbVarZzb = ((zzdzc) this.zzb).zzb();
        zzcwj zzcwjVarZzb = this.zzc.zzb();
        ScheduledExecutorService scheduledExecutorServiceZzb = this.zzd.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzdzu(zzcrlVarZzb, zzdzbVarZzb, zzcwjVarZzb, scheduledExecutorServiceZzb, zzflbVar);
    }
}
