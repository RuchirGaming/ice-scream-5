package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdlf implements zzgdq<zzdle> {
    private final zzgeb<String> zza;
    private final zzgeb<zzdgu> zzb;
    private final zzgeb<zzdgz> zzc;

    public zzdlf(zzgeb<String> zzgebVar, zzgeb<zzdgu> zzgebVar2, zzgeb<zzdgz> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdle(((zzcte) this.zza).zza(), this.zzb.zzb(), ((zzdhr) this.zzc).zza());
    }
}
