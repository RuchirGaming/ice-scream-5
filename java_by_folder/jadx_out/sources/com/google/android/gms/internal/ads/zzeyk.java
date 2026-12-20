package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeyk {
    private final zzebo zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final Context zze;
    private final zzetf zzf;
    private final Clock zzg;
    private final zzfb zzh;

    public zzeyk(zzebo zzeboVar, zzcct zzcctVar, String str, String str2, Context context, zzetf zzetfVar, Clock clock, zzfb zzfbVar) {
        this.zza = zzeboVar;
        this.zzb = zzcctVar.zza;
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = zzetfVar;
        this.zzg = clock;
        this.zzh = zzfbVar;
    }

    public static final List<String> zzd(int i, int i2, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            StringBuilder sb = new StringBuilder(23);
            sb.append("2.");
            sb.append(i2);
            arrayList.add(zze(str, "@gw_mpe@", sb.toString()));
        }
        return arrayList;
    }

    private static String zze(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    private static String zzf(String str) {
        return (TextUtils.isEmpty(str) || !zzccm.zzj()) ? str : "fakeForAdDebugLog";
    }

    public final List<String> zza(zzete zzeteVar, zzess zzessVar, List<String> list) {
        return zzb(zzeteVar, zzessVar, false, "", "", list);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5 A[SYNTHETIC] */
    public final List<String> zzb(zzete zzeteVar, zzess zzessVar, boolean z, String str, String str2, List<String> list) {
        Uri.Builder builderBuildUpon;
        ArrayList arrayList = new ArrayList();
        String str3 = true != z ? "0" : "1";
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strZze = zze(zze(zze(it.next(), "@gw_adlocid@", zzeteVar.zza.zza.zzf), "@gw_adnetrefresh@", str3), "@gw_sdkver@", this.zzb);
            if (zzessVar != null) {
                strZze = zzcay.zza(zze(zze(zze(strZze, "@gw_qdata@", zzessVar.zzx), "@gw_adnetid@", zzessVar.zzw), "@gw_allocid@", zzessVar.zzv), this.zze, zzessVar.zzQ);
            }
            String strZze2 = zze(zze(zze(strZze, "@gw_adnetstatus@", this.zza.zzb()), "@gw_seqnum@", this.zzc), "@gw_sessid@", this.zzd);
            boolean z2 = false;
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbT)).booleanValue() && !TextUtils.isEmpty(str)) {
                z2 = true;
            }
            boolean z3 = !TextUtils.isEmpty(str2);
            if (z2) {
                if (this.zzh.zza(Uri.parse(strZze2))) {
                    builderBuildUpon = Uri.parse(strZze2).buildUpon();
                    if (z2) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z3) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strZze2 = builderBuildUpon.build().toString();
                }
            } else if (z3) {
                z3 = true;
                if (this.zzh.zza(Uri.parse(strZze2))) {
                    builderBuildUpon = Uri.parse(strZze2).buildUpon();
                    if (z2) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z3) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strZze2 = builderBuildUpon.build().toString();
                }
            }
            arrayList.add(strZze2);
        }
        return arrayList;
    }

    public final List<String> zzc(zzess zzessVar, List<String> list, zzbxv zzbxvVar) {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = this.zzg.currentTimeMillis();
        try {
            String strZzb = zzbxvVar.zzb();
            String string = Integer.toString(zzbxvVar.zzc());
            zzetf zzetfVar = this.zzf;
            String strZzf = zzetfVar == null ? "" : zzf(zzetfVar.zza);
            zzetf zzetfVar2 = this.zzf;
            String strZzf2 = zzetfVar2 != null ? zzf(zzetfVar2.zzb) : "";
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzcay.zza(zze(zze(zze(zze(zze(zze(it.next(), "@gw_rwd_userid@", Uri.encode(strZzf)), "@gw_rwd_custom_data@", Uri.encode(strZzf2)), "@gw_tmstmp@", Long.toString(jCurrentTimeMillis)), "@gw_rwd_itm@", Uri.encode(strZzb)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.zzb), this.zze, zzessVar.zzQ));
            }
            return arrayList;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzg("Unable to determine award type and amount.", e);
            return arrayList;
        }
    }
}
