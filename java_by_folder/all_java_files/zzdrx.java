package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdrx implements zzgdq<zzdru> {
    private final zzgeb<zzdsf> zza;
    private final zzgeb<zzetk> zzb;

    public zzdrx(zzgeb<zzdsf> zzgebVar, zzgeb<zzetk> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdru(this.zza.zzb(), ((zzcvy) this.zzb).zza());
    }
}
