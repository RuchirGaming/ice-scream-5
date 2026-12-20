package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcva implements zzgdq<zzcuz> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzetk> zzb;
    private final zzgeb<zzcct> zzc;
    private final zzgeb<com.google.android.gms.ads.internal.util.zzg> zzd;
    private final zzgeb<zzdro> zze;

    public zzcva(zzgeb<Context> zzgebVar, zzgeb<zzetk> zzgebVar2, zzgeb<zzcct> zzgebVar3, zzgeb<com.google.android.gms.ads.internal.util.zzg> zzgebVar4, zzgeb<zzdro> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcuz(((zzeuo) this.zza).zza(), ((zzcvy) this.zzb).zza(), ((zzckn) this.zzc).zza(), ((zzeun) this.zzd).zzb(), this.zze.zzb());
    }
}
