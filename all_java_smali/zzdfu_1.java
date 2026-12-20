package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdfu implements zzgdq<zzcsq<zzcqo>> {
    private final zzgeb<zzcjz> zza;
    private final zzgeb<zzcvs> zzb;
    private final zzgeb<zzdbh> zzc;
    private final zzgeb<zzdfi> zzd;
    private final zzgeb<zzcyt> zze;

    public zzdfu(zzgeb<zzcjz> zzgebVar, zzgeb<zzcvs> zzgebVar2, zzgeb<zzdbh> zzgebVar3, zzgeb<zzdfi> zzgebVar4, zzgeb<zzcyt> zzgebVar5) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcjz zzcjzVarZzb = this.zza.zzb();
        zzcvs zzcvsVarZza = ((zzcvz) this.zzb).zza();
        zzdbh zzdbhVarZza = ((zzdby) this.zzc).zza();
        zzdfi zzdfiVarZza = ((zzdfk) this.zzd).zza();
        zzcyt zzcytVarZzb = ((zzcqn) this.zze).zzb();
        zzcrk zzcrkVarZzk = zzcjzVarZzb.zzk();
        zzcrkVarZzk.zzj(zzcvsVarZza.zzd());
        zzcrkVarZzk.zzk(zzdbhVarZza);
        zzcrkVarZzk.zzb(zzdfiVarZza);
        zzcrkVarZzk.zze(new zzedp(null));
        zzcrkVarZzk.zzd(new zzcsh(zzcytVarZzb));
        zzcrkVarZzk.zzc(new zzcql(null));
        zzcsq<zzcqo> zzcsqVarZzc = zzcrkVarZzk.zza().zzc();
        zzgdw.zzb(zzcsqVarZzc);
        return zzcsqVarZzc;
    }
}
