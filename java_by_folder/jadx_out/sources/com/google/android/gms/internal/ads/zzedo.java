package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzedo<AdT> implements zzgdq<zzedn<AdT>> {
    private final zzgeb<zzexl> zza;
    private final zzgeb<zzflb> zzb;
    private final zzgeb<zzbgl> zzc;
    private final zzgeb<zzedw> zzd;

    public zzedo(zzgeb<zzexl> zzgebVar, zzgeb<zzflb> zzgebVar2, zzgeb<zzbgl> zzgebVar3, zzgeb<zzedw> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzedn(this.zza.zzb(), this.zzb.zzb(), ((zzedq) this.zzc).zza(), ((zzedx) this.zzd).zzb(), null);
    }
}
