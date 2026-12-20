package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdqr implements zzgdq<zzdqq> {
    private final zzgeb<zzbmk> zza;

    public zzdqr(zzgeb<zzbmk> zzgebVar) {
        this.zza = zzgebVar;
    }

    public static zzdqq zzc(zzbmk zzbmkVar) {
        return new zzdqq(zzbmkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdqq zzb() {
        return new zzdqq(this.zza.zzb());
    }
}
