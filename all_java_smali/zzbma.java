package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationManagerCompat;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzazi;
import com.google.android.gms.internal.ads.zzbog;
import com.google.android.gms.internal.ads.zzchs;
import com.google.android.gms.internal.ads.zzcib;
import com.google.android.gms.internal.ads.zzciy;
import com.google.android.gms.internal.ads.zzcjd;
import com.google.android.gms.internal.ads.zzcjh;
import com.google.android.gms.internal.ads.zzcjk;
import com.google.android.gms.internal.ads.zzcjm;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbma<T extends zzazi & zzchs & zzcib & zzbog & zzciy & zzcjd & zzcjh & zzcjk & zzcjm> implements zzblp<T> {
    private final com.google.android.gms.ads.internal.zzb zza;
    private final zzdpn zzb;
    private final zzexv zzc;
    private final zzbuh zze;
    private final zzdxo zzf;
    private com.google.android.gms.ads.internal.overlay.zzt zzg = null;
    private final zzccs zzd = new zzccs(null);

    public zzbma(com.google.android.gms.ads.internal.zzb zzbVar, zzbuh zzbuhVar, zzdxo zzdxoVar, zzdpn zzdpnVar, zzexv zzexvVar) {
        this.zza = zzbVar;
        this.zze = zzbuhVar;
        this.zzf = zzdxoVar;
        this.zzb = zzdpnVar;
        this.zzc = zzexvVar;
    }

    public static boolean zzc(Map<String, String> map) {
        return "1".equals(map.get("custom_close"));
    }

    public static int zzd(Map<String, String> map) {
        String str = map.get("o");
        if (str == null) {
            return -1;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("c".equalsIgnoreCase(str)) {
            return com.google.android.gms.ads.internal.zzs.zze().zzh();
        }
        return -1;
    }

    static Uri zze(Context context, zzfb zzfbVar, Uri uri, View view, Activity activity) {
        if (zzfbVar == null) {
            return uri;
        }
        try {
            return zzfbVar.zzf(uri) ? zzfbVar.zze(uri, context, view, activity) : uri;
        } catch (zzfc unused) {
            return uri;
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzs.zzg().zzg(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    static Uri zzf(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e) {
            String strValueOf = String.valueOf(uri.toString());
            com.google.android.gms.ads.internal.util.zze.zzg(strValueOf.length() != 0 ? "Error adding click uptime parameter to url: ".concat(strValueOf) : new String("Error adding click uptime parameter to url: "), e);
        }
        return uri;
    }

    private final boolean zzh(T t, Context context, String str, String str2) {
        com.google.android.gms.ads.internal.zzs.zzc();
        boolean zZzI = com.google.android.gms.ads.internal.util.zzr.zzI(context);
        com.google.android.gms.ads.internal.zzs.zzc();
        com.google.android.gms.ads.internal.util.zzbs zzbsVarZzD = com.google.android.gms.ads.internal.util.zzr.zzD(context);
        zzdpn zzdpnVar = this.zzb;
        if (zzdpnVar != null) {
            zzdxw.zzd(context, zzdpnVar, this.zzc, this.zzf, str2, "offline_open");
        }
        T t2 = t;
        boolean z = t2.zzP().zzg() && t2.zzj() == null;
        if (zZzI) {
            this.zzf.zzc(this.zzd, str2);
            return false;
        }
        com.google.android.gms.ads.internal.zzs.zzc();
        if (NotificationManagerCompat.from(context).areNotificationsEnabled() && zzbsVarZzD != null && !z) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfF)).booleanValue()) {
                if (t2.zzP().zzg()) {
                    zzdxw.zzc(t2.zzj(), null, zzbsVarZzD, this.zzf, this.zzb, this.zzc, str2, str);
                } else {
                    t.zzaJ(zzbsVarZzD, this.zzf, this.zzb, this.zzc, str2, str, com.google.android.gms.ads.internal.zzs.zze().zzh());
                }
                zzdpn zzdpnVar2 = this.zzb;
                if (zzdpnVar2 != null) {
                    zzdxw.zzd(context, zzdpnVar2, this.zzc, this.zzf, str2, "dialog_impression");
                }
                t.onAdClicked();
                return true;
            }
        }
        this.zzf.zzd(str2);
        if (this.zzb != null) {
            HashMap map = new HashMap();
            com.google.android.gms.ads.internal.zzs.zzc();
            if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                map.put("dialog_not_shown_reason", "notifications_disabled");
            } else if (zzbsVarZzD == null) {
                map.put("dialog_not_shown_reason", "work_manager_unavailable");
            } else {
                if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzfF)).booleanValue()) {
                    map.put("dialog_not_shown_reason", "notification_flow_disabled");
                } else if (z) {
                    map.put("dialog_not_shown_reason", "fullscreen_no_activity");
                }
            }
            zzdxw.zzh(context, this.zzb, this.zzc, this.zzf, str2, "dialog_not_shown", map);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    private final void zzi(T t, Map<String, String> map, boolean z, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzb;
        boolean z2 = true;
        zzj(true);
        T t2 = t;
        Context context = t2.getContext();
        zzfb zzfbVarZzU = t2.zzU();
        View viewZzH = t2.zzH();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = map.get("u");
        Intent intentZzd = null;
        Uri uriBuild = null;
        if (!TextUtils.isEmpty(str2)) {
            Uri uriZzf = zzf(zze(context, zzfbVarZzU, Uri.parse(str2), viewZzH, null));
            boolean z3 = Boolean.parseBoolean(map.get("use_first_package"));
            boolean z4 = Boolean.parseBoolean(map.get("use_running_process"));
            if (!Boolean.parseBoolean(map.get("use_custom_tabs"))) {
                if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzcJ)).booleanValue()) {
                    z2 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriZzf.getScheme())) {
                uriBuild = uriZzf.buildUpon().scheme("https").build();
            } else if ("https".equalsIgnoreCase(uriZzf.getScheme())) {
                uriBuild = uriZzf.buildUpon().scheme("http").build();
            }
            ArrayList arrayList = new ArrayList();
            Intent intentZza = zzblz.zza(uriZzf, context, zzfbVarZzU, viewZzH);
            Intent intentZza2 = zzblz.zza(uriBuild, context, zzfbVarZzU, viewZzH);
            if (z2) {
                com.google.android.gms.ads.internal.zzs.zzc();
                com.google.android.gms.ads.internal.util.zzr.zzu(context, intentZza);
                com.google.android.gms.ads.internal.zzs.zzc();
                com.google.android.gms.ads.internal.util.zzr.zzu(context, intentZza2);
            }
            ResolveInfo resolveInfoZzc = zzblz.zzc(intentZza, arrayList, context, zzfbVarZzU, viewZzH);
            if (resolveInfoZzc != null) {
                intentZzd = zzblz.zzd(intentZza, resolveInfoZzc, context, zzfbVarZzU, viewZzH);
            } else if (intentZza2 != null && (resolveInfoZzb = zzblz.zzb(intentZza2, context, zzfbVarZzU, viewZzH)) != null) {
                intentZzd = zzblz.zzd(intentZza, resolveInfoZzb, context, zzfbVarZzU, viewZzH);
                if (zzblz.zzb(intentZzd, context, zzfbVarZzU, viewZzH) == null) {
                    if (arrayList.size() != 0) {
                        intentZzd = intentZza;
                    } else if (!z4) {
                        if (z3) {
                            intentZzd = zzblz.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzfbVarZzU, viewZzH);
                        } else {
                            intentZzd = intentZza;
                        }
                    } else if (z3) {
                        intentZzd = zzblz.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzfbVarZzU, viewZzH);
                    } else {
                        intentZzd = intentZza;
                    }
                }
            } else if (arrayList.size() != 0) {
                intentZzd = intentZza;
            } else if (!z4 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            int i2 = i + 1;
                            if (!it.hasNext()) {
                                i = i2;
                            } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                intentZzd = zzblz.zzd(intentZza, resolveInfo, context, zzfbVarZzU, viewZzH);
                            }
                        }
                    } else if (z3) {
                        intentZzd = zzblz.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzfbVarZzU, viewZzH);
                    } else {
                        intentZzd = intentZza;
                    }
                }
            } else if (z3) {
                intentZzd = zzblz.zzd(intentZza, (ResolveInfo) arrayList.get(0), context, zzfbVarZzU, viewZzH);
            } else {
                intentZzd = intentZza;
            }
        }
        if (!z || this.zzf == null || intentZzd == null || !zzh(t, t2.getContext(), intentZzd.getData().toString(), str)) {
            try {
                t.zzaF(new com.google.android.gms.ads.internal.overlay.zzc(intentZzd, this.zzg));
            } catch (ActivityNotFoundException e) {
                com.google.android.gms.ads.internal.util.zze.zzi(e.getMessage());
            }
        }
    }

    private final void zzj(boolean z) {
        zzbuh zzbuhVar = this.zze;
        if (zzbuhVar != null) {
            zzbuhVar.zzb(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(int i) {
        if (this.zzb == null) {
            return;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
            zzexv zzexvVar = this.zzc;
            zzexu zzexuVarZza = zzexu.zza("cct_action");
            zzexuVarZza.zzc("cct_open_status", zzbgn.zza(i));
            zzexvVar.zza(zzexuVarZza);
            return;
        }
        zzdpm zzdpmVarZza = this.zzb.zza();
        zzdpmVarZza.zzc(Constants.ParametersKeys.ACTION, "cct_action");
        zzdpmVarZza.zzc("cct_open_status", zzbgn.zza(i));
        zzdpmVarZza.zzd();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02cf  */
    @Override // com.google.android.gms.internal.ads.zzblp
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(T t, Map<String, String> map) {
        boolean z;
        T t2 = t;
        String strZza = zzcay.zza(map.get("u"), t2.getContext(), true);
        String str = map.get("a");
        if (str == null) {
            com.google.android.gms.ads.internal.util.zze.zzi("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.zza;
        if (zzbVar != null && !zzbVar.zzb()) {
            this.zza.zzc(strZza);
            return;
        }
        zzess zzessVarZzF = t2.zzF();
        zzesv zzesvVarZzaB = t2.zzaB();
        boolean z2 = false;
        String str2 = "";
        if (zzessVarZzF == null || zzesvVarZzaB == null) {
            z = false;
        } else {
            boolean z3 = zzessVarZzF.zzad;
            str2 = zzesvVarZzaB.zzb;
            z = z3;
        }
        if (Tracker.Events.CREATIVE_EXPAND.equalsIgnoreCase(str)) {
            if (t2.zzW()) {
                com.google.android.gms.ads.internal.util.zze.zzi("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzj(false);
                t.zzaG(zzc(map), zzd(map));
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str)) {
            zzj(false);
            if (strZza != null) {
                t.zzaH(zzc(map), zzd(map), strZza);
                return;
            } else {
                t.zzaI(zzc(map), zzd(map), map.get(TJAdUnitConstants.String.HTML), map.get("baseurl"));
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str)) {
            Context context = t2.getContext();
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzcL)).booleanValue()) {
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzcR)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
                } else {
                    if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzcP)).booleanValue()) {
                        z2 = true;
                        break;
                    }
                    String str3 = (String) zzbba.zzc().zzb(zzbfq.zzcQ);
                    if (!str3.isEmpty() && context != null) {
                        String packageName = context.getPackageName();
                        Iterator<String> it = zzfey.zza(zzfef.zzb(';')).zzb(str3).iterator();
                        while (it.hasNext()) {
                            if (it.next().equals(packageName)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                }
            }
            boolean zZza = zzbgo.zza(t2.getContext());
            if (z2) {
                if (zZza) {
                    zzj(true);
                    if (TextUtils.isEmpty(strZza)) {
                        com.google.android.gms.ads.internal.util.zze.zzi("Cannot open browser with null or empty url");
                        zzk(7);
                        return;
                    }
                    Uri uriZzf = zzf(zze(t2.getContext(), t2.zzU(), Uri.parse(strZza), t2.zzH(), t2.zzj()));
                    if (z && this.zzf != null && zzh(t, t2.getContext(), uriZzf.toString(), str2)) {
                        return;
                    }
                    this.zzg = new zzblx(this);
                    t.zzaF(new com.google.android.gms.ads.internal.overlay.zzc(null, uriZzf.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true));
                    return;
                }
                zzk(4);
            }
            map.put("use_first_package", "true");
            map.put("use_running_process", "true");
            zzi(t, map, z, str2);
            return;
        }
        if (TapjoyConstants.TJC_APP_PLACEMENT.equalsIgnoreCase(str) && "true".equalsIgnoreCase(map.get("system_browser"))) {
            zzi(t, map, z, str2);
            return;
        }
        if ("open_app".equalsIgnoreCase(str)) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfx)).booleanValue()) {
                zzj(true);
                String str4 = map.get(TtmlNode.TAG_P);
                if (str4 == null) {
                    com.google.android.gms.ads.internal.util.zze.zzi("Package name missing from open app action.");
                    return;
                }
                if (z && this.zzf != null && zzh(t, t2.getContext(), str4, str2)) {
                    return;
                }
                PackageManager packageManager = t2.getContext().getPackageManager();
                if (packageManager == null) {
                    com.google.android.gms.ads.internal.util.zze.zzi("Cannot get package manager from open app action.");
                    return;
                }
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str4);
                if (launchIntentForPackage != null) {
                    t.zzaF(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.zzg));
                    return;
                }
                return;
            }
            return;
        }
        zzj(true);
        String str5 = map.get("intent_url");
        Intent uri = null;
        if (!TextUtils.isEmpty(str5)) {
            try {
                uri = Intent.parseUri(str5, 0);
            } catch (URISyntaxException e) {
                String strValueOf = String.valueOf(str5);
                com.google.android.gms.ads.internal.util.zze.zzg(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e);
            }
        }
        if (uri != null && uri.getData() != null) {
            Uri data = uri.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriZzf2 = zzf(zze(t2.getContext(), t2.zzU(), data, t2.zzH(), t2.zzj()));
                if (TextUtils.isEmpty(uri.getType())) {
                    uri.setData(uriZzf2);
                } else {
                    if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfy)).booleanValue()) {
                        uri.setDataAndType(uriZzf2, uri.getType());
                    } else {
                        uri.setData(uriZzf2);
                    }
                }
            }
        }
        boolean z4 = ((Boolean) zzbba.zzc().zzb(zzbfq.zzfJ)).booleanValue() && "intent_async".equalsIgnoreCase(str) && map.containsKey("event_id");
        HashMap map2 = new HashMap();
        if (z4) {
            this.zzg = new zzbly(this, map2, map, t);
        }
        if (uri != null) {
            if (!z || this.zzf == null || !zzh(t, t2.getContext(), uri.getData().toString(), str2)) {
                t.zzaF(new com.google.android.gms.ads.internal.overlay.zzc(uri, this.zzg));
                return;
            } else {
                if (z4) {
                    map2.put(map.get("event_id"), true);
                    t.zze("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(strZza)) {
            strZza = zzf(zze(t2.getContext(), t2.zzU(), Uri.parse(strZza), t2.zzH(), t2.zzj())).toString();
        }
        if (!z || this.zzf == null || !zzh(t, t2.getContext(), strZza, str2)) {
            t.zzaF(new com.google.android.gms.ads.internal.overlay.zzc(map.get("i"), strZza, map.get(InneractiveMediationDefs.GENDER_MALE), map.get(TtmlNode.TAG_P), map.get("c"), map.get(InneractiveMediationDefs.GENDER_FEMALE), map.get("e"), this.zzg));
        } else if (z4) {
            map2.put(map.get("event_id"), true);
            t.zze("openIntentAsync", map2);
        }
    }
}
