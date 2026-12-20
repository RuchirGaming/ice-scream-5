package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcvq;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeqa<RequestComponentT extends zzcvq<AdT>, AdT> implements zzeqj<RequestComponentT, AdT> {
    private final zzeqj<RequestComponentT, AdT> zza;
    private RequestComponentT zzb;

    public zzeqa(zzeqj<RequestComponentT, AdT> zzeqjVar) {
        this.zza = zzeqjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqj
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized RequestComponentT zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzeqj
    public final synchronized zzfla<AdT> zzb(zzeqk zzeqkVar, zzeqi<RequestComponentT> zzeqiVar) {
        if (zzeqkVar.zza == null) {
            zzfla<AdT> zzflaVarZzb = this.zza.zzb(zzeqkVar, zzeqiVar);
            this.zzb = (RequestComponentT) ((zzepz) this.zza).zzc();
            return zzflaVarZzb;
        }
        RequestComponentT requestcomponenttZzf = zzeqiVar.zza(zzeqkVar.zzb).zzf();
        this.zzb = requestcomponenttZzf;
        zzctq<AdT> zzctqVarZzc = requestcomponenttZzf.zzc();
        return zzctqVarZzc.zzc(zzctqVarZzc.zza(zzfks.zza(zzeqkVar.zza)));
    }
}
