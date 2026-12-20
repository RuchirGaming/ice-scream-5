package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdis implements zzgdq<zzdir> {
    private final zzgeb<zzdmy> zza;
    private final zzgeb<zzdlt> zzb;

    public zzdis(zzgeb<zzdmy> zzgebVar, zzgeb<zzdlt> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdir(this.zza.zzb(), ((zzdgg) this.zzb).zza());
    }
}
