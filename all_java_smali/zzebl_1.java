package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebl extends zzebg<zzdmb> {
    private final zzcjz zza;
    private final zzcvs zzb;
    private final zzdbh zzc;

    public zzebl(zzcjz zzcjzVar, zzcvs zzcvsVar, zzdbh zzdbhVar) {
        this.zza = zzcjzVar;
        this.zzb = zzcvsVar;
        this.zzc = zzdbhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzebg
    protected final zzfla<zzdmb> zzc(zzetk zzetkVar, Bundle bundle) {
        zzdmf zzdmfVarZzs = this.zza.zzs();
        zzcvs zzcvsVar = this.zzb;
        zzcvsVar.zzb(zzetkVar);
        zzcvsVar.zzc(bundle);
        zzdmfVarZzs.zzb(zzcvsVar.zzd());
        zzdmfVarZzs.zzc(this.zzc);
        zzctq<zzdmb> zzctqVarZzc = zzdmfVarZzs.zza().zzc();
        return zzctqVarZzc.zzc(zzctqVarZzc.zzb());
    }
}
