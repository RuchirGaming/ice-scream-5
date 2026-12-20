package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgh implements zzblp<zzceu> {
    private boolean zza;

    private static int zzb(Context context, Map<String, String> map, String str, int i) {
        String str2 = map.get(str);
        if (str2 != null) {
            try {
                zzbay.zza();
                i = zzccg.zzs(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(str.length() + 34 + str2.length());
                sb.append("Could not parse ");
                sb.append(str);
                sb.append(" in a video GMSG: ");
                sb.append(str2);
                com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
            }
        }
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 48 + String.valueOf(str2).length());
            sb2.append("Parse pixels for ");
            sb2.append(str);
            sb2.append(", got string ");
            sb2.append(str2);
            sb2.append(", int ");
            sb2.append(i);
            sb2.append(".");
            com.google.android.gms.ads.internal.util.zze.zza(sb2.toString());
        }
        return i;
    }

    private static void zzc(zzcei zzceiVar, Map<String, String> map) {
        String str = map.get("minBufferMs");
        String str2 = map.get("maxBufferMs");
        String str3 = map.get("bufferForPlaybackMs");
        String str4 = map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                zzceiVar.zzw(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                com.google.android.gms.ads.internal.util.zze.zzi(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2));
                return;
            }
        }
        if (str2 != null) {
            zzceiVar.zzx(Integer.parseInt(str2));
        }
        if (str3 != null) {
            zzceiVar.zzy(Integer.parseInt(str3));
        }
        if (str4 != null) {
            zzceiVar.zzz(Integer.parseInt(str4));
        }
        if (str5 != null) {
            zzceiVar.zzA(Integer.parseInt(str5));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzceu zzceuVar, Map map) {
        int iMin;
        int iMin2;
        int i;
        zzceu zzceuVar2 = zzceuVar;
        String str = (String) map.get(Constants.ParametersKeys.ACTION);
        if (str == null) {
            com.google.android.gms.ads.internal.util.zze.zzi("Action missing from video GMSG.");
            return;
        }
        if (com.google.android.gms.ads.internal.util.zze.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb.append("Video GMSG: ");
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            com.google.android.gms.ads.internal.util.zze.zzd(sb.toString());
        }
        if ("background".equals(str)) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                com.google.android.gms.ads.internal.util.zze.zzi("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                zzceuVar2.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                com.google.android.gms.ads.internal.util.zze.zzi("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if ("playerBackground".equals(str)) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                com.google.android.gms.ads.internal.util.zze.zzi("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                zzceuVar2.zzw(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                com.google.android.gms.ads.internal.util.zze.zzi("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if ("decoderProps".equals(str)) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                com.google.android.gms.ads.internal.util.zze.zzi("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                zzceuVar2.zze("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            for (String str5 : str4.split(",")) {
                map3.put(str5, com.google.android.gms.ads.internal.util.zzci.zza(str5.trim()));
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            zzceuVar2.zze("onVideoEvent", map4);
            return;
        }
        zzcej zzcejVarZzf = zzceuVar2.zzf();
        if (zzcejVarZzf == null) {
            com.google.android.gms.ads.internal.util.zze.zzi("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = "new".equals(str);
        boolean zEquals2 = Constants.ParametersKeys.POSITION.equals(str);
        if (zEquals || zEquals2) {
            Context context = zzceuVar2.getContext();
            int iZzb = zzb(context, map, "x", 0);
            int iZzb2 = zzb(context, map, "y", 0);
            int iZzb3 = zzb(context, map, "w", -1);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzch)).booleanValue()) {
                iMin = iZzb3 == -1 ? zzceuVar2.zzz() : Math.min(iZzb3, zzceuVar2.zzz());
            } else {
                if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                    int iZzz = zzceuVar2.zzz();
                    StringBuilder sb2 = new StringBuilder(110);
                    sb2.append("Calculate width with original width ");
                    sb2.append(iZzb3);
                    sb2.append(", videoHost.getVideoBoundingWidth() ");
                    sb2.append(iZzz);
                    sb2.append(", x ");
                    sb2.append(iZzb);
                    sb2.append(".");
                    com.google.android.gms.ads.internal.util.zze.zza(sb2.toString());
                }
                iMin = Math.min(iZzb3, zzceuVar2.zzz() - iZzb);
            }
            int i2 = iMin;
            int iZzb4 = zzb(context, map, "h", -1);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzch)).booleanValue()) {
                iMin2 = iZzb4 == -1 ? zzceuVar2.zzy() : Math.min(iZzb4, zzceuVar2.zzy());
            } else {
                if (com.google.android.gms.ads.internal.util.zze.zzc()) {
                    int iZzy = zzceuVar2.zzy();
                    StringBuilder sb3 = new StringBuilder(113);
                    sb3.append("Calculate height with original height ");
                    sb3.append(iZzb4);
                    sb3.append(", videoHost.getVideoBoundingHeight() ");
                    sb3.append(iZzy);
                    sb3.append(", y ");
                    sb3.append(iZzb2);
                    sb3.append(".");
                    com.google.android.gms.ads.internal.util.zze.zza(sb3.toString());
                }
                iMin2 = Math.min(iZzb4, zzceuVar2.zzy() - iZzb2);
            }
            int i3 = iMin2;
            try {
                i = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i = 0;
            }
            boolean z = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || zzcejVarZzf.zzc() != null) {
                zzcejVarZzf.zza(iZzb, iZzb2, i2, i3);
                return;
            }
            zzcejVarZzf.zzb(iZzb, iZzb2, i2, i3, i, z, new zzcet((String) map.get("flags")));
            zzcei zzceiVarZzc = zzcejVarZzf.zzc();
            if (zzceiVarZzc != null) {
                zzc(zzceiVarZzc, map);
                return;
            }
            return;
        }
        zzcix zzcixVarZzh = zzceuVar2.zzh();
        if (zzcixVarZzh != null) {
            if ("timeupdate".equals(str)) {
                String str6 = (String) map.get(TJAdUnitConstants.String.VIDEO_CURRENT_TIME);
                if (str6 == null) {
                    com.google.android.gms.ads.internal.util.zze.zzi("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    zzcixVarZzh.zzd(Float.parseFloat(str6));
                    return;
                } catch (NumberFormatException unused4) {
                    com.google.android.gms.ads.internal.util.zze.zzi(str6.length() != 0 ? "Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6) : new String("Could not parse currentTime parameter from timeupdate video GMSG: "));
                    return;
                }
            }
            if (Tracker.Events.CREATIVE_SKIP.equals(str)) {
                zzcixVarZzh.zzr();
                return;
            }
        }
        zzcei zzceiVarZzc2 = zzcejVarZzf.zzc();
        if (zzceiVarZzc2 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            zzceuVar2.zze("onVideoEvent", map5);
            return;
        }
        if (TJAdUnitConstants.String.CLICK.equals(str)) {
            Context context2 = zzceuVar2.getContext();
            int iZzb5 = zzb(context2, map, "x", 0);
            int iZzb6 = zzb(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iZzb5, iZzb6, 0);
            zzceiVarZzc2.zzB(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if (TJAdUnitConstants.String.VIDEO_CURRENT_TIME.equals(str)) {
            String str7 = (String) map.get("time");
            if (str7 == null) {
                com.google.android.gms.ads.internal.util.zze.zzi("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzceiVarZzc2.zzs((int) (Float.parseFloat(str7) * 1000.0f));
                return;
            } catch (NumberFormatException unused5) {
                com.google.android.gms.ads.internal.util.zze.zzi(str7.length() != 0 ? "Could not parse time parameter from currentTime video GMSG: ".concat(str7) : new String("Could not parse time parameter from currentTime video GMSG: "));
                return;
            }
        }
        if ("hide".equals(str)) {
            zzceiVarZzc2.setVisibility(4);
            return;
        }
        if ("load".equals(str)) {
            zzceiVarZzc2.zzp();
            return;
        }
        if ("loadControl".equals(str)) {
            zzc(zzceiVarZzc2, map);
            return;
        }
        if ("muted".equals(str)) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                zzceiVarZzc2.zzt();
                return;
            } else {
                zzceiVarZzc2.zzu();
                return;
            }
        }
        if (Tracker.Events.CREATIVE_PAUSE.equals(str)) {
            zzceiVarZzc2.zzq();
            return;
        }
        if ("play".equals(str)) {
            zzceiVarZzc2.zzr();
            return;
        }
        if (TJAdUnitConstants.String.BEACON_SHOW_PATH.equals(str)) {
            zzceiVarZzc2.setVisibility(0);
            return;
        }
        if (!"src".equals(str)) {
            if ("touchMove".equals(str)) {
                Context context3 = zzceuVar2.getContext();
                zzceiVarZzc2.zzo(zzb(context3, map, "dx", 0), zzb(context3, map, "dy", 0));
                if (this.zza) {
                    return;
                }
                zzceuVar2.zzl();
                this.zza = true;
                return;
            }
            if (!TapjoyConstants.TJC_VOLUME.equals(str)) {
                if ("watermark".equals(str)) {
                    zzceiVarZzc2.zzC();
                    return;
                } else {
                    com.google.android.gms.ads.internal.util.zze.zzi(str.length() != 0 ? "Unknown video action: ".concat(str) : new String("Unknown video action: "));
                    return;
                }
            }
            String str8 = (String) map.get(TapjoyConstants.TJC_VOLUME);
            if (str8 == null) {
                com.google.android.gms.ads.internal.util.zze.zzi("Level parameter missing from volume video GMSG.");
                return;
            }
            try {
                zzceiVarZzc2.zzv(Float.parseFloat(str8));
                return;
            } catch (NumberFormatException unused6) {
                com.google.android.gms.ads.internal.util.zze.zzi(str8.length() != 0 ? "Could not parse volume parameter from volume video GMSG: ".concat(str8) : new String("Could not parse volume parameter from volume video GMSG: "));
                return;
            }
        }
        String str9 = (String) map.get("src");
        Integer numValueOf = null;
        if (map.containsKey("periodicReportIntervalMs")) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
            } catch (NumberFormatException unused7) {
                String str10 = (String) map.get("periodicReportIntervalMs");
                StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + 65);
                sb4.append("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ");
                sb4.append(str10);
                com.google.android.gms.ads.internal.util.zze.zzi(sb4.toString());
            }
        }
        String[] strArr = {str9};
        String str11 = (String) map.get("demuxed");
        if (str11 != null) {
            try {
                JSONArray jSONArray = new JSONArray(str11);
                String[] strArr2 = new String[jSONArray.length()];
                for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                    strArr2[i4] = jSONArray.getString(i4);
                }
                strArr = strArr2;
            } catch (JSONException unused8) {
                com.google.android.gms.ads.internal.util.zze.zzi(str11.length() != 0 ? "Malformed demuxed URL list for playback: ".concat(str11) : new String("Malformed demuxed URL list for playback: "));
                strArr = new String[]{str9};
            }
        }
        if (numValueOf != null) {
            zzceuVar2.zzo(numValueOf.intValue());
        }
        zzceiVarZzc2.zzn(str9, strArr);
    }
}
