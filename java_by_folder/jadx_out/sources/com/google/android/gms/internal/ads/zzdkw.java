package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdkw implements zzgdq<zzdkv> {
    private final zzgeb<zzdgu> zza;
    private final zzgeb<zzdgz> zzb;

    public zzdkw(zzgeb<zzdgu> zzgebVar, zzgeb<zzdgz> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdkv(this.zza.zzb(), ((zzdhr) this.zzb).zza());
    }
}
