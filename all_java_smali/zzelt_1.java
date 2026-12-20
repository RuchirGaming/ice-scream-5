package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzelt implements zzelc<JSONObject> {
    private final AdvertisingIdClient.Info zza;
    private final String zzb;

    public zzelt(AdvertisingIdClient.Info info, String str) {
        this.zza = info;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzelc
    public final /* bridge */ /* synthetic */ void zzd(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectZzg = com.google.android.gms.ads.internal.util.zzbv.zzg(jSONObject, "pii");
            AdvertisingIdClient.Info info = this.zza;
            if (info == null || TextUtils.isEmpty(info.getId())) {
                jSONObjectZzg.put("pdid", this.zzb);
                jSONObjectZzg.put("pdidtype", "ssaid");
            } else {
                jSONObjectZzg.put("rdid", this.zza.getId());
                jSONObjectZzg.put("is_lat", this.zza.isLimitAdTrackingEnabled());
                jSONObjectZzg.put("idtype", "adid");
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Failed putting Ad ID.", e);
        }
    }
}
