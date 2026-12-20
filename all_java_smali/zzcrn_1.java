package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcrn implements zzgdq<zzdya<zzcqo>> {
    private final zzgeb<Boolean> zza;
    private final zzgeb<zzebh> zzb;
    private final zzgeb<zzedb<zzcqo, zzeub, zzdzw>> zzc;

    public zzcrn(zzgeb<Boolean> zzgebVar, zzgeb<zzebh> zzgebVar2, zzgeb<zzedb<zzcqo, zzeub, zzdzw>> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return true != ((zzcrt) this.zza).zzb().booleanValue() ? ((zzedc) this.zzc).zzb() : ((zzebi) this.zzb).zzb();
    }
}
