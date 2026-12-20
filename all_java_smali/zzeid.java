package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeid implements zzgdq<zzeib> {
    private final zzgeb<zzflb> zza;
    private final zzgeb<zzdnq> zzb;
    private final zzgeb<zzetk> zzc;
    private final zzgeb<String> zzd;

    public zzeid(zzgeb<zzflb> zzgebVar, zzgeb<zzdnq> zzgebVar2, zzgeb<zzetk> zzgebVar3, zzgeb<String> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeib(zzflbVar, this.zzb.zzb(), ((zzcvy) this.zzc).zza(), this.zzd.zzb());
    }
}
