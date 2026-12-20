package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcvq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzepz<RequestComponentT extends zzcvq<AdT>, AdT> implements zzeqj<RequestComponentT, AdT> {
    private RequestComponentT zza;

    @Override // com.google.android.gms.internal.ads.zzeqj
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized RequestComponentT zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzeqj
    public final synchronized zzfla<AdT> zzb(zzeqk zzeqkVar, zzeqi<RequestComponentT> zzeqiVar) {
        zzctq<AdT> zzctqVarZzc;
        RequestComponentT requestcomponenttZzf = zzeqiVar.zza(zzeqkVar.zzb).zzf();
        this.zza = requestcomponenttZzf;
        zzctqVarZzc = requestcomponenttZzf.zzc();
        return zzctqVarZzc.zzc(zzctqVarZzc.zzb());
    }
}
