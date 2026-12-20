package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdvv implements zzewp<zzdvu, zzdvq> {
    private final String zza;

    public zzdvv(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzewp
    public final /* bridge */ /* synthetic */ zzdvq zza(zzdvu zzdvuVar) throws Exception {
        zzdvu zzdvuVar2 = zzdvuVar;
        int iOptInt = zzdvuVar2.zza.optInt("http_timeout_millis", 60000);
        zzbxi zzbxiVar = zzdvuVar2.zzb;
        if (zzbxiVar.zza() != -2) {
            if (zzbxiVar.zza() != 1) {
                throw new zzdsp(1);
            }
            if (zzbxiVar.zzb() != null) {
                com.google.android.gms.ads.internal.util.zze.zzf(TextUtils.join(", ", zzbxiVar.zzb()));
            }
            throw new zzdsp(2, "Error building request URL.");
        }
        HashMap map = new HashMap();
        if (zzdvuVar2.zzb.zzg() && !TextUtils.isEmpty(this.zza)) {
            map.put("Cookie", this.zza);
        }
        String strZzd = "";
        if (zzdvuVar2.zzb.zzf()) {
            JSONObject jSONObjectOptJSONObject = zzdvuVar2.zza.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                com.google.android.gms.ads.internal.util.zze.zza("DSID signal does not exist.");
            }
        }
        if (zzdvuVar2.zzb != null && !TextUtils.isEmpty(zzdvuVar2.zzb.zzd())) {
            strZzd = zzdvuVar2.zzb.zzd();
        }
        return new zzdvq(zzdvuVar2.zzb.zze(), iOptInt, map, strZzd);
    }
}
