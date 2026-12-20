package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebk implements zzgdq<zzebj> {
    private final zzgeb<zzcjz> zza;
    private final zzgeb<zzcvs> zzb;
    private final zzgeb<zzedp> zzc;
    private final zzgeb<zzdbh> zzd;

    public zzebk(zzgeb<zzcjz> zzgebVar, zzgeb<zzcvs> zzgebVar2, zzgeb<zzedp> zzgebVar3, zzgeb<zzdbh> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzebj(this.zza.zzb(), ((zzcvz) this.zzb).zza(), ((zzedr) this.zzc).zza(), ((zzdby) this.zzd).zza());
    }
}
