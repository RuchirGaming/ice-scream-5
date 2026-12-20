package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdep implements zzgdq<zzdeo> {
    private final zzgeb<zzcyk> zza;
    private final zzgeb<zzdcv> zzb;

    public zzdep(zzgeb<zzcyk> zzgebVar, zzgeb<zzdcv> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdeo(this.zza.zzb(), this.zzb.zzb());
    }
}
