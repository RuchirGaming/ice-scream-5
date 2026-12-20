package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdhz implements zzgdq<zzdhy> {
    private final zzgeb<com.google.android.gms.ads.internal.util.zzg> zza;
    private final zzgeb<zzetk> zzb;
    private final zzgeb<zzdhe> zzc;
    private final zzgeb<zzdgz> zzd;
    private final zzgeb<zzdij> zze;
    private final zzgeb<zzdir> zzf;
    private final zzgeb<Executor> zzg;
    private final zzgeb<Executor> zzh;
    private final zzgeb<zzdgw> zzi;

    public zzdhz(zzgeb<com.google.android.gms.ads.internal.util.zzg> zzgebVar, zzgeb<zzetk> zzgebVar2, zzgeb<zzdhe> zzgebVar3, zzgeb<zzdgz> zzgebVar4, zzgeb<zzdij> zzgebVar5, zzgeb<zzdir> zzgebVar6, zzgeb<Executor> zzgebVar7, zzgeb<Executor> zzgebVar8, zzgeb<zzdgw> zzgebVar9) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
        this.zzg = zzgebVar7;
        this.zzh = zzgebVar8;
        this.zzi = zzgebVar9;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdhy zzb() {
        com.google.android.gms.ads.internal.util.zzg zzgVarZzb = ((zzeun) this.zza).zzb();
        zzetk zzetkVarZza = ((zzcvy) this.zzb).zza();
        zzdhe zzdheVarZzb = this.zzc.zzb();
        zzdgz zzdgzVarZza = ((zzdhr) this.zzd).zza();
        zzdij zzdijVarZzb = this.zze.zzb();
        zzdir zzdirVarZzb = this.zzf.zzb();
        Executor executorZzb = this.zzg.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzdhy(zzgVarZzb, zzetkVarZza, zzdheVarZzb, zzdgzVarZza, zzdijVarZzb, zzdirVarZzb, executorZzb, zzflbVar, this.zzi.zzb());
    }
}
