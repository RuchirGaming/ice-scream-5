package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebm implements zzgdq<zzebl> {
    private final zzgeb<zzcjz> zza;
    private final zzgeb<zzcvs> zzb;
    private final zzgeb<zzdbh> zzc;

    public zzebm(zzgeb<zzcjz> zzgebVar, zzgeb<zzcvs> zzgebVar2, zzgeb<zzdbh> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzebl(this.zza.zzb(), ((zzcvz) this.zzb).zza(), ((zzdby) this.zzc).zza());
    }
}
