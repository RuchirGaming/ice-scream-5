package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcnn {
    private final Map<String, zzcnq> zza;
    private final Map<String, zzcnp> zzb;

    zzcnn(Map<String, zzcnq> map, Map<String, zzcnp> map2) {
        this.zza = map;
        this.zzb = map2;
    }

    public final void zza(zzete zzeteVar) throws Exception {
        for (zzetc zzetcVar : zzeteVar.zzb.zzc) {
            if (this.zza.containsKey(zzetcVar.zza)) {
                this.zza.get(zzetcVar.zza).zza(zzetcVar.zzb);
            } else if (this.zzb.containsKey(zzetcVar.zza)) {
                zzcnp zzcnpVar = this.zzb.get(zzetcVar.zza);
                JSONObject jSONObject = zzetcVar.zzb;
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (strOptString != null) {
                        map.put(next, strOptString);
                    }
                }
                zzcnpVar.zza(map);
            }
        }
    }
}
