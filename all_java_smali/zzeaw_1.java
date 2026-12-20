package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeaw implements zzgdq<zzeav> {
    private final zzgeb<zzdfn> zza;
    private final zzgeb<zzflb> zzb;
    private final zzgeb<zzdjl> zzc;
    private final zzgeb<zzeuc<zzdlt>> zzd;

    public zzeaw(zzgeb<zzdfn> zzgebVar, zzgeb<zzflb> zzgebVar2, zzgeb<zzdjl> zzgebVar3, zzgeb<zzeuc<zzdlt>> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdfn zzdfnVarZzb = this.zza.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeav(zzdfnVarZzb, zzflbVar, ((zzdjm) this.zzc).zzb(), this.zzd.zzb());
    }
}
