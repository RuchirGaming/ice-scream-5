package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcsg implements zzgdq<zzcsf> {
    private final zzgeb<zzess> zza;
    private final zzgeb<zzcwx> zzb;
    private final zzgeb<zzcyc> zzc;

    public zzcsg(zzgeb<zzess> zzgebVar, zzgeb<zzcwx> zzgebVar2, zzgeb<zzcyc> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcsf(((zzctd) this.zza).zza(), this.zzb.zzb(), this.zzc.zzb());
    }
}
