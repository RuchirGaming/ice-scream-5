package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbmf implements zzblp<Object> {
    private final zzbme zza;

    public zzbmf(zzbme zzbmeVar) {
        this.zza = zzbmeVar;
    }

    public static void zzb(zzcib zzcibVar, zzbme zzbmeVar) {
        zzcibVar.zzab("/reward", new zzbmf(zzbmeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        String str = map.get(Constants.ParametersKeys.ACTION);
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.zza.zza();
                return;
            } else {
                if ("video_complete".equals(str)) {
                    this.zza.zzc();
                    return;
                }
                return;
            }
        }
        zzbyh zzbyhVar = null;
        try {
            int i = Integer.parseInt(map.get("amount"));
            String str2 = map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                zzbyhVar = new zzbyh(str2, i);
            }
        } catch (NumberFormatException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Unable to parse reward amount.", e);
        }
        this.zza.zzb(zzbyhVar);
    }
}
