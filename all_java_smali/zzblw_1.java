package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.CollectionUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzblw implements zzblp<zzcib> {
    static final Map<String, Integer> zza = CollectionUtils.mapOfKeyValueArrays(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    private final com.google.android.gms.ads.internal.zzb zzb;
    private final zzbuh zzc;
    private final zzbuo zzd;

    public zzblw(com.google.android.gms.ads.internal.zzb zzbVar, zzbuh zzbuhVar, zzbuo zzbuoVar) {
        this.zzb = zzbVar;
        this.zzc = zzbuhVar;
        this.zzd = zzbuoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzcib zzcibVar, Map map) {
        zzcib zzcibVar2 = zzcibVar;
        int iIntValue = zza.get((String) map.get("a")).intValue();
        int iZzh = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                if (!this.zzb.zzb()) {
                    this.zzb.zzc(null);
                    return;
                }
                if (iIntValue == 1) {
                    this.zzc.zza(map);
                    return;
                }
                if (iIntValue == 3) {
                    new zzbuk(zzcibVar2, map).zza();
                    return;
                }
                if (iIntValue == 4) {
                    new zzbuf(zzcibVar2, map).zza();
                    return;
                } else if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.zzc.zzb(true);
                        return;
                    } else if (iIntValue != 7) {
                        com.google.android.gms.ads.internal.util.zze.zzh("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.zzd.zzc();
            return;
        }
        String str = (String) map.get("forceOrientation");
        boolean z = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (zzcibVar2 == null) {
            com.google.android.gms.ads.internal.util.zze.zzi("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str)) {
            iZzh = 7;
        } else if (!"landscape".equalsIgnoreCase(str)) {
            iZzh = z ? -1 : com.google.android.gms.ads.internal.zzs.zze().zzh();
        }
        zzcibVar2.zzal(iZzh);
    }
}
