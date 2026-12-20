package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdol implements zzgdq<zzdok> {
    private final zzgeb<zzavg> zza;
    private final zzgeb<zzeqp> zzb;

    public zzdol(zzgeb<zzavg> zzgebVar, zzgeb<zzeqp> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdok(this.zza.zzb(), this.zzb.zzb());
    }
}
