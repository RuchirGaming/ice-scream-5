package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpk implements zzgdq<zzdpj> {
    private final zzgeb<zzdps> zza;
    private final zzgeb<zzccc> zzb;

    public zzdpk(zzgeb<zzdps> zzgebVar, zzgeb<zzccc> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdpj(this.zza.zzb(), ((zzeup) this.zzb).zzb());
    }
}
