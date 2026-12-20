package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbkp implements zzblp<Object> {
    private final zzbkq zza;

    public zzbkp(zzbkq zzbkqVar) {
        this.zza = zzbkqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        if (this.zza == null) {
            return;
        }
        String str = map.get("name");
        if (str == null) {
            com.google.android.gms.ads.internal.util.zze.zzh("Ad metadata with no name parameter.");
            str = "";
        }
        Bundle bundleZzj = null;
        if (map.containsKey(TJAdUnitConstants.String.VIDEO_INFO)) {
            try {
                bundleZzj = com.google.android.gms.ads.internal.util.zzbv.zzj(new JSONObject(map.get(TJAdUnitConstants.String.VIDEO_INFO)));
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.util.zze.zzg("Failed to convert ad metadata to JSON.", e);
            }
        }
        if (bundleZzj == null) {
            com.google.android.gms.ads.internal.util.zze.zzf("Failed to convert ad metadata to Bundle.");
        } else {
            this.zza.zza(str, bundleZzj);
        }
    }
}
