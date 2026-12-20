package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzddf implements zzgdq<zzdde> {
    private final zzgeb<zzess> zza;
    private final zzgeb<zzeyn> zzb;

    public zzddf(zzgeb<zzess> zzgebVar, zzgeb<zzeyn> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdde(((zzctd) this.zza).zza(), this.zzb.zzb());
    }
}
