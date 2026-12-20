package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdjm implements zzgdq<zzdjl> {
    private final zzgeb<zzflb> zza;
    private final zzgeb<zzdjy> zzb;
    private final zzgeb<zzdkd> zzc;

    public zzdjm(zzgeb<zzflb> zzgebVar, zzgeb<zzdjy> zzgebVar2, zzgeb<zzdkd> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdjl zzb() {
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzdjl(zzflbVar, ((zzdjz) this.zzb).zzb(), ((zzdke) this.zzc).zzb());
    }
}
