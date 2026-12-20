package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbvs {
    public final boolean zza;
    public final String zzb;

    public zzbvs(boolean z, String str) {
        this.zza = z;
        this.zzb = str;
    }

    public static zzbvs zza(JSONObject jSONObject) {
        return new zzbvs(jSONObject.optBoolean("enable_prewarming", false), jSONObject.optString("prefetch_url", ""));
    }
}
