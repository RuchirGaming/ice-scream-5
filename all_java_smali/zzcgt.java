package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgt implements zzblp<zzceu> {
    private static final Integer zzb(Map<String, String> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = map.get(str);
            StringBuilder sb = new StringBuilder(str.length() + 39 + String.valueOf(str2).length());
            sb.append("Precache invalid numeric parameter '");
            sb.append(str);
            sb.append("': ");
            sb.append(str2);
            com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzceu zzceuVar, Map map) {
        zzcgs zzcgvVar;
        zzceu zzceuVar2 = zzceuVar;
        if (com.google.android.gms.ads.internal.util.zze.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String strValueOf = String.valueOf(jSONObject);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 15);
            sb.append("Precache GMSG: ");
            sb.append(strValueOf);
            com.google.android.gms.ads.internal.util.zze.zzd(sb.toString());
        }
        com.google.android.gms.ads.internal.zzs.zzy();
        if (map.containsKey("abort")) {
            if (zzcgl.zzd(zzceuVar2)) {
                return;
            }
            com.google.android.gms.ads.internal.util.zze.zzi("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numZzb = zzb(map, "periodicReportIntervalMs");
        Integer numZzb2 = zzb(map, "exoPlayerRenderingIntervalMs");
        Integer numZzb3 = zzb(map, "exoPlayerIdleIntervalMs");
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr2[i] = jSONArray.getString(i);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.zze.zzi(str2.length() != 0 ? "Malformed demuxed URL list for precache: ".concat(str2) : new String("Malformed demuxed URL list for precache: "));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (zzcgl.zzc(zzceuVar2) != null) {
                com.google.android.gms.ads.internal.util.zze.zzi("Precache task is already running.");
                return;
            }
            if (zzceuVar2.zzk() == null) {
                com.google.android.gms.ads.internal.util.zze.zzi("Precache requires a dependency provider.");
                return;
            }
            zzcet zzcetVar = new zzcet((String) map.get("flags"));
            Integer numZzb4 = zzb(map, "player");
            if (numZzb4 == null) {
                numZzb4 = 0;
            }
            if (numZzb != null) {
                zzceuVar2.zzo(numZzb.intValue());
            }
            if (numZzb2 != null) {
                zzceuVar2.zzB(numZzb2.intValue());
            }
            if (numZzb3 != null) {
                zzceuVar2.zzC(numZzb3.intValue());
            }
            int iIntValue = numZzb4.intValue();
            zzcgf zzcgfVar = zzceuVar2.zzk().zzc;
            if (iIntValue > 0) {
                int iZzQ = zzcel.zzQ();
                zzcgvVar = iZzQ < zzcetVar.zzh ? new zzcha(zzceuVar2, zzcetVar) : iZzQ < zzcetVar.zzb ? new zzcgy(zzceuVar2, zzcetVar) : new zzcgw(zzceuVar2);
            } else {
                zzcgvVar = new zzcgv(zzceuVar2);
            }
            new zzcgk(zzceuVar2, zzcgvVar, str, strArr).zzb();
        } else {
            zzcgk zzcgkVarZzc = zzcgl.zzc(zzceuVar2);
            if (zzcgkVarZzc == null) {
                com.google.android.gms.ads.internal.util.zze.zzi("Precache must specify a source.");
                return;
            }
            zzcgvVar = zzcgkVarZzc.zzb;
        }
        Integer numZzb5 = zzb(map, "minBufferMs");
        if (numZzb5 != null) {
            zzcgvVar.zzd(numZzb5.intValue());
        }
        Integer numZzb6 = zzb(map, "maxBufferMs");
        if (numZzb6 != null) {
            zzcgvVar.zzc(numZzb6.intValue());
        }
        Integer numZzb7 = zzb(map, "bufferForPlaybackMs");
        if (numZzb7 != null) {
            zzcgvVar.zze(numZzb7.intValue());
        }
        Integer numZzb8 = zzb(map, "bufferForPlaybackAfterRebufferMs");
        if (numZzb8 != null) {
            zzcgvVar.zzf(numZzb8.intValue());
        }
    }
}
