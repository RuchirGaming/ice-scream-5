package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebq implements zzgdq<zzebp> {
    private final zzgeb<zzetx> zza;
    private final zzgeb<zzdni> zzb;
    private final zzgeb<zzdpn> zzc;
    private final zzgeb<zzexv> zzd;

    public zzebq(zzgeb<zzetx> zzgebVar, zzgeb<zzdni> zzgebVar2, zzgeb<zzdpn> zzgebVar3, zzgeb<zzexv> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzebp zzb() {
        return new zzebp(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb(), this.zzd.zzb());
    }
}
