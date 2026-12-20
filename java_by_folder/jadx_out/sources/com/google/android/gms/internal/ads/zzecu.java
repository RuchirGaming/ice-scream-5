package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzecu implements zzdyc<zzbtl, zzdzw> {
    private final zzedy zza;

    public zzecu(zzedy zzedyVar) {
        this.zza = zzedyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyc
    public final zzdyd<zzbtl, zzdzw> zza(String str, JSONObject jSONObject) throws zzetp {
        zzbtl zzbtlVarZzb = this.zza.zzb(str);
        if (zzbtlVarZzb == null) {
            return null;
        }
        return new zzdyd<>(zzbtlVarZzb, new zzdzw(), str);
    }
}
