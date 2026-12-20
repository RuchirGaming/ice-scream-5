package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebj extends zzebg<zzddu> {
    private final zzcjz zza;
    private final zzcvs zzb;
    private final zzedp zzc;
    private final zzdbh zzd;

    public zzebj(zzcjz zzcjzVar, zzcvs zzcvsVar, zzedp zzedpVar, zzdbh zzdbhVar) {
        this.zza = zzcjzVar;
        this.zzb = zzcvsVar;
        this.zzc = zzedpVar;
        this.zzd = zzdbhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzebg
    protected final zzfla<zzddu> zzc(zzetk zzetkVar, Bundle bundle) {
        zzdeq zzdeqVarZzp = this.zza.zzp();
        zzcvs zzcvsVar = this.zzb;
        zzcvsVar.zzb(zzetkVar);
        zzcvsVar.zzc(bundle);
        zzdeqVarZzp.zzc(zzcvsVar.zzd());
        zzdeqVarZzp.zzd(this.zzd);
        zzdeqVarZzp.zzb(this.zzc);
        zzctq<zzddu> zzctqVarZzb = zzdeqVarZzp.zza().zzb();
        return zzctqVarZzb.zzc(zzctqVarZzb.zzb());
    }
}
