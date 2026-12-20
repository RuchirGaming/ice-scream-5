package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdgd implements zzgdq<JSONObject> {
    private final zzdgb zza;

    public zzdgd(zzdgb zzdgbVar) {
        this.zza = zzdgbVar;
    }

    public final JSONObject zza() {
        JSONObject jSONObjectZza = this.zza.zza();
        zzgdw.zzb(jSONObjectZza);
        return jSONObjectZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        JSONObject jSONObjectZza = this.zza.zza();
        zzgdw.zzb(jSONObjectZza);
        return jSONObjectZza;
    }
}
