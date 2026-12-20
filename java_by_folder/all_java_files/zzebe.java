package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebe extends zzebg<zzcsu> {
    private final zzcjz zza;
    private final zzdfi zzb;
    private final zzcvs zzc;
    private final zzdbh zzd;

    public zzebe(zzcjz zzcjzVar, zzdfi zzdfiVar, zzcvs zzcvsVar, zzdbh zzdbhVar) {
        this.zza = zzcjzVar;
        this.zzb = zzdfiVar;
        this.zzc = zzcvsVar;
        this.zzd = zzdbhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzebg
    protected final zzfla<zzcsu> zzc(zzetk zzetkVar, Bundle bundle) {
        zzdfm zzdfmVarZzr = this.zza.zzr();
        zzcvs zzcvsVar = this.zzc;
        zzcvsVar.zzb(zzetkVar);
        zzcvsVar.zzc(bundle);
        zzdfmVarZzr.zzd(zzcvsVar.zzd());
        zzdfmVarZzr.zze(this.zzd);
        zzdfmVarZzr.zzc(this.zzb);
        zzdfmVarZzr.zzb(new zzcql(null));
        zzctq<zzcsu> zzctqVarZza = zzdfmVarZzr.zza().zza();
        return zzctqVarZza.zzc(zzctqVarZza.zzb());
    }
}
