package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdsi implements zzgdq<zzdsf> {
    private final zzgeb<zzdsm> zza;
    private final zzgeb<zzdso> zzb;
    private final zzgeb<zzdrs> zzc;
    private final zzgeb<Context> zzd;
    private final zzgeb<zzcct> zze;
    private final zzgeb<zzdsa> zzf;

    public zzdsi(zzgeb<zzdsm> zzgebVar, zzgeb<zzdso> zzgebVar2, zzgeb<zzdrs> zzgebVar3, zzgeb<Context> zzgebVar4, zzgeb<zzcct> zzgebVar5, zzgeb<zzdsa> zzgebVar6) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdsf(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), ((zzcke) this.zzd).zza(), ((zzckn) this.zze).zza(), this.zzf.zzb());
    }
}
