package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcko implements zzgdq<zzeuc<zzdlt>> {
    private final zzgeb<zzdlr> zza;
    private final zzgeb<zzflb> zzb;

    public zzcko(zzgeb<zzdlr> zzgebVar, zzgeb<zzflb> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdlr zzdlrVarZzb = this.zza.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeuc(zzdlrVarZzb, zzflbVar);
    }
}
