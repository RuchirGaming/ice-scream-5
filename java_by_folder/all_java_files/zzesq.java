package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzesq implements zzgdq<zzesp> {
    private final zzgeb<zzesf> zza;
    private final zzgeb<zzerw> zzb;
    private final zzgeb<zzetf> zzc;

    public zzesq(zzgeb<zzesf> zzgebVar, zzgeb<zzerw> zzgebVar2, zzgeb<zzetf> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesp(this.zza.zzb(), this.zzb.zzb(), this.zzc.zzb());
    }
}
