package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdna implements zzgdq<zzdmy> {
    private final zzgeb<zzcin> zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<zzfb> zzc;
    private final zzgeb<zzbgp> zzd;
    private final zzgeb<zzcct> zze;
    private final zzgeb<com.google.android.gms.ads.internal.zza> zzf;
    private final zzgeb<zzavg> zzg;
    private final zzgeb<zzcyt> zzh;

    public zzdna(zzgeb<zzcin> zzgebVar, zzgeb<Context> zzgebVar2, zzgeb<zzfb> zzgebVar3, zzgeb<zzbgp> zzgebVar4, zzgeb<zzcct> zzgebVar5, zzgeb<com.google.android.gms.ads.internal.zza> zzgebVar6, zzgeb<zzavg> zzgebVar7, zzgeb<zzcyt> zzgebVar8) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
        this.zzg = zzgebVar7;
        this.zzh = zzgebVar8;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdmy(new zzcin(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb(), ((zzckn) this.zze).zza(), zzcmm.zza(), this.zzg.zzb(), this.zzh.zzb());
    }
}
