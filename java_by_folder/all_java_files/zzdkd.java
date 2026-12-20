package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdkd {
    private final Executor zza;
    private final zzdjy zzb;

    public zzdkd(Executor executor, zzdjy zzdjyVar) {
        this.zza = executor;
        this.zzb = zzdjyVar;
    }

    public final zzfla<List<zzdkc>> zza(JSONObject jSONObject, String str) {
        zzfla zzflaVarZza;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzfks.zza(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                zzflaVarZza = zzfks.zza(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    zzflaVarZza = zzfks.zza(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    zzflaVarZza = "string".equals(strOptString2) ? zzfks.zza(new zzdkc(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? zzfks.zzj(this.zzb.zza(jSONObjectOptJSONObject, "image_value"), new zzfei(strOptString) { // from class: com.google.android.gms.internal.ads.zzdkb
                        private final String zza;

                        {
                            this.zza = strOptString;
                        }

                        @Override // com.google.android.gms.internal.ads.zzfei
                        public final Object apply(Object obj) {
                            return new zzdkc(this.zza, (zzbhu) obj);
                        }
                    }, this.zza) : zzfks.zza(null);
                }
            }
            arrayList.add(zzflaVarZza);
        }
        return zzfks.zzj(zzfks.zzk(arrayList), zzdka.zza, this.zza);
    }
}
