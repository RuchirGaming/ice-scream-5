package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdmm implements zzgdq<zzdya<zzdmb>> {
    private final zzgeb<zzexl> zza;
    private final zzgeb<zzflb> zzb;
    private final zzgeb<zzebz> zzc;
    private final zzgeb<zzecu> zzd;

    public zzdmm(zzgeb<zzexl> zzgebVar, zzgeb<zzflb> zzgebVar2, zzgeb<zzebz> zzgebVar3, zzgeb<zzecu> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzedb(this.zza.zzb(), this.zzb.zzb(), ((zzecv) this.zzd).zzb(), ((zzeca) this.zzc).zzb());
    }
}
