package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzemj implements zzgdq<zzemh> {
    private final zzgeb<zzcbr> zza;
    private final zzgeb<Integer> zzb;
    private final zzgeb<Context> zzc;
    private final zzgeb<zzcby> zzd;
    private final zzgeb<ScheduledExecutorService> zze;
    private final zzgeb<Executor> zzf;

    public zzemj(zzgeb<zzcbr> zzgebVar, zzgeb<Integer> zzgebVar2, zzgeb<Context> zzgebVar3, zzgeb<zzcby> zzgebVar4, zzgeb<ScheduledExecutorService> zzgebVar5, zzgeb<Executor> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcbr zzcbrVar = new zzcbr();
        int iIntValue = ((zzene) this.zzb).zzb().intValue();
        Context contextZza = ((zzcke) this.zzc).zza();
        zzcby zzcbyVarZzb = this.zzd.zzb();
        ScheduledExecutorService scheduledExecutorServiceZzb = this.zze.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzemh(zzcbrVar, iIntValue, contextZza, zzcbyVarZzb, scheduledExecutorServiceZzb, zzflbVar, null);
    }
}
