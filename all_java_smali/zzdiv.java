package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdiv implements zzgdq<zzdiu> {
    private final zzgeb<zzdgz> zza;
    private final zzgeb<zzdhe> zzb;

    public zzdiv(zzgeb<zzdgz> zzgebVar, zzgeb<zzdhe> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdiu(((zzdhr) this.zza).zza(), ((zzdge) this.zzb).zzb());
    }
}
