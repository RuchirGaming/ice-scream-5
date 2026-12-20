package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebf implements zzgdq<zzebe> {
    private final zzgeb<zzcjz> zza;
    private final zzgeb<zzdfi> zzb;
    private final zzgeb<zzcvs> zzc;
    private final zzgeb<zzdbh> zzd;

    public zzebf(zzgeb<zzcjz> zzgebVar, zzgeb<zzdfi> zzgebVar2, zzgeb<zzcvs> zzgebVar3, zzgeb<zzdbh> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzebe(this.zza.zzb(), ((zzdfk) this.zzb).zza(), ((zzcvz) this.zzc).zza(), ((zzdby) this.zzd).zza());
    }
}
