package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdlz implements zzgdq<zzdly> {
    private final zzgeb<zzcxm> zza;
    private final zzgeb<zzess> zzb;

    public zzdlz(zzgeb<zzcxm> zzgebVar, zzgeb<zzess> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdly(this.zza.zzb(), ((zzctd) this.zzb).zza());
    }
}
