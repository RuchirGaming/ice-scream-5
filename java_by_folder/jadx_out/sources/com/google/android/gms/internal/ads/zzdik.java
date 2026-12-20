package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdik implements zzgdq<zzdij> {
    private final zzgeb<zzdmy> zza;
    private final zzgeb<zzdlt> zzb;
    private final zzgeb<zzcph> zzc;
    private final zzgeb<zzdhh> zzd;

    public zzdik(zzgeb<zzdmy> zzgebVar, zzgeb<zzdlt> zzgebVar2, zzgeb<zzcph> zzgebVar3, zzgeb<zzdhh> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdij(this.zza.zzb(), ((zzdgg) this.zzb).zza(), this.zzc.zzb(), ((zzdgf) this.zzd).zzb());
    }
}
