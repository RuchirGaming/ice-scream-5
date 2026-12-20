package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdxw extends zzbvb {
    private final Context zza;
    private final zzdpn zzb;
    private final zzccs zzc;
    private final zzdxo zzd;
    private final zzexv zze;

    public zzdxw(Context context, zzdxo zzdxoVar, zzccs zzccsVar, zzdpn zzdpnVar, zzexv zzexvVar) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzc = zzccsVar;
        this.zzd = zzdxoVar;
        this.zze = zzexvVar;
    }

    public static void zzc(final Activity activity, final com.google.android.gms.ads.internal.overlay.zzl zzlVar, final com.google.android.gms.ads.internal.util.zzbs zzbsVar, final zzdxo zzdxoVar, final zzdpn zzdpnVar, final zzexv zzexvVar, final String str, final String str2) {
        com.google.android.gms.ads.internal.zzs.zzc();
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, com.google.android.gms.ads.internal.zzs.zze().zzm());
        final Resources resourcesZzf = com.google.android.gms.ads.internal.zzs.zzg().zzf();
        builder.setTitle(resourcesZzf == null ? "Open ad when you're back online." : resourcesZzf.getString(R.string.offline_opt_in_title)).setMessage(resourcesZzf == null ? "We'll send you a notification with a link to the advertiser site." : resourcesZzf.getString(R.string.offline_opt_in_message)).setPositiveButton(resourcesZzf == null ? "OK" : resourcesZzf.getString(R.string.offline_opt_in_confirm), new DialogInterface.OnClickListener(zzdpnVar, activity, zzexvVar, zzdxoVar, str, zzbsVar, str2, resourcesZzf, zzlVar) { // from class: com.google.android.gms.internal.ads.zzdxr
            private final zzdpn zza;
            private final Activity zzb;
            private final zzexv zzc;
            private final zzdxo zzd;
            private final String zze;
            private final com.google.android.gms.ads.internal.util.zzbs zzf;
            private final String zzg;
            private final Resources zzh;
            private final com.google.android.gms.ads.internal.overlay.zzl zzi;

            {
                this.zza = zzdpnVar;
                this.zzb = activity;
                this.zzc = zzexvVar;
                this.zzd = zzdxoVar;
                this.zze = str;
                this.zzf = zzbsVar;
                this.zzg = str2;
                this.zzh = resourcesZzf;
                this.zzi = zzlVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zzdpn zzdpnVar2 = this.zza;
                Activity activity2 = this.zzb;
                zzexv zzexvVar2 = this.zzc;
                zzdxo zzdxoVar2 = this.zzd;
                String str3 = this.zze;
                com.google.android.gms.ads.internal.util.zzbs zzbsVar2 = this.zzf;
                String str4 = this.zzg;
                Resources resources = this.zzh;
                final com.google.android.gms.ads.internal.overlay.zzl zzlVar2 = this.zzi;
                if (zzdpnVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "confirm");
                    zzdxw.zzh(activity2, zzdpnVar2, zzexvVar2, zzdxoVar2, str3, "dialog_click", map);
                }
                try {
                    if (!zzbsVar2.zze(ObjectWrapper.wrap(activity2), str4, str3)) {
                        zzdxoVar2.zzd(str3);
                        if (zzdpnVar2 != null) {
                            zzdxw.zzd(activity2, zzdpnVar2, zzexvVar2, zzdxoVar2, str3, "offline_notification_worker_not_scheduled");
                        }
                    }
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.zzg("Failed to schedule offline notification poster.", e);
                }
                com.google.android.gms.ads.internal.zzs.zzc();
                AlertDialog.Builder builder2 = new AlertDialog.Builder(activity2, com.google.android.gms.ads.internal.zzs.zze().zzm());
                builder2.setMessage(resources == null ? "You'll get a notification with the link when you're back online" : resources.getString(R.string.offline_opt_in_confirmation)).setOnCancelListener(new DialogInterface.OnCancelListener(zzlVar2) { // from class: com.google.android.gms.internal.ads.zzdxu
                    private final com.google.android.gms.ads.internal.overlay.zzl zza;

                    {
                        this.zza = zzlVar2;
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface2) {
                        com.google.android.gms.ads.internal.overlay.zzl zzlVar3 = this.zza;
                        if (zzlVar3 != null) {
                            zzlVar3.zzb();
                        }
                    }
                });
                AlertDialog alertDialogCreate = builder2.create();
                alertDialogCreate.show();
                Timer timer = new Timer();
                timer.schedule(new zzdxv(alertDialogCreate, timer, zzlVar2), 3000L);
            }
        }).setNegativeButton(resourcesZzf == null ? "No thanks" : resourcesZzf.getString(R.string.offline_opt_in_decline), new DialogInterface.OnClickListener(zzdxoVar, str, zzdpnVar, activity, zzexvVar, zzlVar) { // from class: com.google.android.gms.internal.ads.zzdxs
            private final zzdxo zza;
            private final String zzb;
            private final zzdpn zzc;
            private final Activity zzd;
            private final zzexv zze;
            private final com.google.android.gms.ads.internal.overlay.zzl zzf;

            {
                this.zza = zzdxoVar;
                this.zzb = str;
                this.zzc = zzdpnVar;
                this.zzd = activity;
                this.zze = zzexvVar;
                this.zzf = zzlVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zzdxo zzdxoVar2 = this.zza;
                String str3 = this.zzb;
                zzdpn zzdpnVar2 = this.zzc;
                Activity activity2 = this.zzd;
                zzexv zzexvVar2 = this.zze;
                com.google.android.gms.ads.internal.overlay.zzl zzlVar2 = this.zzf;
                zzdxoVar2.zzd(str3);
                if (zzdpnVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL);
                    zzdxw.zzh(activity2, zzdpnVar2, zzexvVar2, zzdxoVar2, str3, "dialog_click", map);
                }
                if (zzlVar2 != null) {
                    zzlVar2.zzb();
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener(zzdxoVar, str, zzdpnVar, activity, zzexvVar, zzlVar) { // from class: com.google.android.gms.internal.ads.zzdxt
            private final zzdxo zza;
            private final String zzb;
            private final zzdpn zzc;
            private final Activity zzd;
            private final zzexv zze;
            private final com.google.android.gms.ads.internal.overlay.zzl zzf;

            {
                this.zza = zzdxoVar;
                this.zzb = str;
                this.zzc = zzdpnVar;
                this.zzd = activity;
                this.zze = zzexvVar;
                this.zzf = zzlVar;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zzdxo zzdxoVar2 = this.zza;
                String str3 = this.zzb;
                zzdpn zzdpnVar2 = this.zzc;
                Activity activity2 = this.zzd;
                zzexv zzexvVar2 = this.zze;
                com.google.android.gms.ads.internal.overlay.zzl zzlVar2 = this.zzf;
                zzdxoVar2.zzd(str3);
                if (zzdpnVar2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL);
                    zzdxw.zzh(activity2, zzdpnVar2, zzexvVar2, zzdxoVar2, str3, "dialog_click", map);
                }
                if (zzlVar2 != null) {
                    zzlVar2.zzb();
                }
            }
        });
        builder.create().show();
    }

    public static void zzd(Context context, zzdpn zzdpnVar, zzexv zzexvVar, zzdxo zzdxoVar, String str, String str2) {
        zzh(context, zzdpnVar, zzexvVar, zzdxoVar, str, str2, new HashMap());
    }

    public static void zzh(Context context, zzdpn zzdpnVar, zzexv zzexvVar, zzdxo zzdxoVar, String str, String str2, Map<String, String> map) {
        String strZze;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
            zzexu zzexuVarZza = zzexu.zza(str2);
            zzexuVarZza.zzc("gqi", str);
            com.google.android.gms.ads.internal.zzs.zzc();
            zzexuVarZza.zzc("device_connectivity", true == com.google.android.gms.ads.internal.util.zzr.zzI(context) ? CustomTabsCallback.ONLINE_EXTRAS_KEY : "offline");
            zzexuVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                zzexuVarZza.zzc(entry.getKey(), entry.getValue());
            }
            strZze = zzexvVar.zzb(zzexuVarZza);
        } else {
            zzdpm zzdpmVarZza = zzdpnVar.zza();
            zzdpmVarZza.zzc("gqi", str);
            zzdpmVarZza.zzc(Constants.ParametersKeys.ACTION, str2);
            com.google.android.gms.ads.internal.zzs.zzc();
            zzdpmVarZza.zzc("device_connectivity", true == com.google.android.gms.ads.internal.util.zzr.zzI(context) ? CustomTabsCallback.ONLINE_EXTRAS_KEY : "offline");
            zzdpmVarZza.zzc("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()));
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                zzdpmVarZza.zzc(entry2.getKey(), entry2.getValue());
            }
            strZze = zzdpmVarZza.zze();
        }
        zzdxoVar.zze(new zzdxq(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis(), str, strZze, 2));
    }

    private final void zzi(String str, String str2, Map<String, String> map) {
        zzh(this.zza, this.zzb, this.zze, this.zzd, str, str2, map);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            com.google.android.gms.ads.internal.zzs.zzc();
            boolean zZzI = com.google.android.gms.ads.internal.util.zzr.zzI(this.zza);
            HashMap map = new HashMap();
            char c = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                map.put("offline_notification_action", "offline_notification_clicked");
                c = true == zZzI ? (char) 1 : (char) 2;
                map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Context context = this.zza;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    map.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    map.put("olaa", "olaf");
                }
            } else {
                map.put("offline_notification_action", "offline_notification_dismissed");
            }
            zzi(stringExtra2, "offline_notification_action", map);
            try {
                SQLiteDatabase writableDatabase = this.zzd.getWritableDatabase();
                if (c == 1) {
                    this.zzd.zzb(writableDatabase, this.zzc, stringExtra2);
                } else {
                    zzdxo.zzi(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e) {
                String strValueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 51);
                sb.append("Failed to get writable offline buffering database: ");
                sb.append(strValueOf);
                com.google.android.gms.ads.internal.util.zze.zzf(sb.toString());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzf(IObjectWrapper iObjectWrapper, String str, String str2) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        com.google.android.gms.ads.internal.zzs.zzc();
        if (PlatformVersion.isAtLeastO()) {
            NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", 2);
            notificationChannel.setShowBadge(false);
            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent();
        intent.setClass(context, AdService.class);
        intent.setAction("offline_notification_clicked");
        intent.putExtra("offline_notification_action", "offline_notification_clicked");
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str);
        PendingIntent pendingIntentZza = zzfdy.zza(context, 0, intent, zzfdy.zza | 1073741824, 0);
        Intent intent2 = new Intent();
        intent2.setClass(context, AdService.class);
        intent2.setAction("offline_notification_dismissed");
        intent2.putExtra("offline_notification_action", "offline_notification_dismissed");
        intent2.putExtra("gws_query_id", str2);
        PendingIntent pendingIntentZza2 = zzfdy.zza(context, 0, intent2, zzfdy.zza | 1073741824, 0);
        Resources resourcesZzf = com.google.android.gms.ads.internal.zzs.zzg().zzf();
        ((NotificationManager) context.getSystemService("notification")).notify(str2, 54321, new NotificationCompat.Builder(context, "offline_notification_channel").setContentTitle(resourcesZzf == null ? "View the ad you saved when you were offline" : resourcesZzf.getString(R.string.offline_notification_title)).setContentText(resourcesZzf == null ? "Tap to open ad" : resourcesZzf.getString(R.string.offline_notification_text)).setAutoCancel(true).setDeleteIntent(pendingIntentZza2).setContentIntent(pendingIntentZza).setSmallIcon(context.getApplicationInfo().icon).build());
        zzi(str2, "offline_notification_impression", new HashMap());
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzg() {
        zzdxo zzdxoVar = this.zzd;
        final zzccs zzccsVar = this.zzc;
        zzdxoVar.zza(new zzewp(zzccsVar) { // from class: com.google.android.gms.internal.ads.zzdxi
            private final zzccs zza;

            {
                this.zza = zzccsVar;
            }

            @Override // com.google.android.gms.internal.ads.zzewp
            public final Object zza(Object obj) throws Exception {
                zzdxo.zzh(this.zza, (SQLiteDatabase) obj);
                return null;
            }
        });
    }
}
