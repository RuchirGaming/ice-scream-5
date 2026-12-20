package com.google.android.gms.internal.ads;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzemp implements zzeld<zzelc<JSONObject>> {
    private final JSONObject zza;

    zzemp(Context context) {
        this.zza = zzbxp.zzb(context);
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzelc<JSONObject>> zza() {
        return zzfks.zza(new zzelc(this) { // from class: com.google.android.gms.internal.ads.zzemo
            private final zzemp zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.internal.ads.zzelc
            public final void zzd(Object obj) {
                this.zza.zzb((JSONObject) obj);
            }
        });
    }

    final /* synthetic */ void zzb(JSONObject jSONObject) {
        try {
            jSONObject.put("gms_sdk_env", this.zza);
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed putting version constants.");
        }
    }
}
