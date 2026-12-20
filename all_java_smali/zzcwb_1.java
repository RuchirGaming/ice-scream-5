package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcwb implements zzgdq<zzcwa> {
    private final zzgeb<zzess> zza;
    private final zzgeb<String> zzb;
    private final zzgeb<zzdyf> zzc;
    private final zzgeb<zzesv> zzd;

    public zzcwb(zzgeb<zzess> zzgebVar, zzgeb<String> zzgebVar2, zzgeb<zzdyf> zzgebVar3, zzgeb<zzesv> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcwa zzb() {
        return new zzcwa(((zzctd) this.zza).zza(), ((zzcte) this.zzb).zza(), this.zzc.zzb(), ((zzctf) this.zzd).zza());
    }
}
