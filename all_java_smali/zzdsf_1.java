package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdsf implements zzdsn, zzdrr {
    private final zzdsm zza;
    private final zzdso zzb;
    private final zzdrs zzc;
    private final zzdsa zzd;
    private final zzdrq zze;
    private final String zzf;
    private boolean zzl;
    private int zzm;
    private boolean zzn;
    private String zzh = JsonUtils.EMPTY_JSON;
    private String zzi = "";
    private long zzj = Long.MAX_VALUE;
    private zzdsb zzk = zzdsb.NONE;
    private zzdse zzo = zzdse.UNKNOWN;
    private final Map<String, List<zzdru>> zzg = new HashMap();

    zzdsf(zzdsm zzdsmVar, zzdso zzdsoVar, zzdrs zzdrsVar, Context context, zzcct zzcctVar, zzdsa zzdsaVar) {
        this.zza = zzdsmVar;
        this.zzb = zzdsoVar;
        this.zzc = zzdrsVar;
        this.zze = new zzdrq(context);
        this.zzf = zzcctVar.zza;
        this.zzd = zzdsaVar;
        com.google.android.gms.ads.internal.zzs.zzm().zza(this);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x003d, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x001d, B:13:0x0027, B:18:0x0036, B:14:0x002b, B:16:0x0031), top: B:26:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[Catch: all -> 0x003d, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x001d, B:13:0x0027, B:18:0x0036, B:14:0x002b, B:16:0x0031), top: B:26:0x0001 }] */
    private final synchronized void zzo(boolean z, boolean z2) {
        if (this.zzl == z) {
            return;
        }
        this.zzl = z;
        if (z) {
            if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzgj)).booleanValue() || !com.google.android.gms.ads.internal.zzs.zzm().zzk()) {
                zzs();
            } else if (!zzn()) {
                zzt();
            }
        } else if (!zzn()) {
            zzt();
        }
        if (z2) {
            zzu();
        }
    }

    private final synchronized void zzp(zzdsb zzdsbVar, boolean z) {
        if (this.zzk == zzdsbVar) {
            return;
        }
        if (zzn()) {
            zzt();
        }
        this.zzk = zzdsbVar;
        if (zzn()) {
            zzs();
        }
        if (z) {
            zzu();
        }
    }

    private final synchronized JSONObject zzq() throws JSONException {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        for (Map.Entry<String, List<zzdru>> entry : this.zzg.entrySet()) {
            JSONArray jSONArray = new JSONArray();
            for (zzdru zzdruVar : entry.getValue()) {
                if (zzdruVar.zzb()) {
                    jSONArray.put(zzdruVar.zzc());
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(entry.getKey(), jSONArray);
            }
        }
        return jSONObject;
    }

    private final void zzr() {
        this.zzn = true;
        this.zzd.zza();
        this.zza.zzf(this);
        this.zzb.zza(this);
        this.zzc.zza(this);
        zzv(com.google.android.gms.ads.internal.zzs.zzg().zzl().zzF());
    }

    private final synchronized void zzs() {
        zzdsb zzdsbVar = zzdsb.NONE;
        int iOrdinal = this.zzk.ordinal();
        if (iOrdinal == 1) {
            this.zzb.zzb();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.zzc.zzb();
        }
    }

    private final synchronized void zzt() {
        zzdsb zzdsbVar = zzdsb.NONE;
        int iOrdinal = this.zzk.ordinal();
        if (iOrdinal == 1) {
            this.zzb.zzc();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.zzc.zzc();
        }
    }

    private final void zzu() {
        com.google.android.gms.ads.internal.zzs.zzg().zzl().zzG(zzh());
    }

    private final synchronized void zzv(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            zzo(jSONObject.optBoolean("isTestMode", false), false);
            zzp(zzdsb.zza(jSONObject.optString("gesture", "NONE")), false);
            this.zzh = jSONObject.optString("networkExtras", JsonUtils.EMPTY_JSON);
            this.zzj = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
        } catch (JSONException unused) {
        }
    }

    public final void zza() {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue()) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgj)).booleanValue() && com.google.android.gms.ads.internal.zzs.zzg().zzl().zzH()) {
                zzr();
                return;
            }
            String strZzF = com.google.android.gms.ads.internal.zzs.zzg().zzl().zzF();
            if (TextUtils.isEmpty(strZzF)) {
                return;
            }
            try {
                if (new JSONObject(strZzF).optBoolean("isTestMode", false)) {
                    zzr();
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    public final void zzb(boolean z) {
        if (this.zzn) {
            if (z) {
                if (!this.zzl) {
                    zzs();
                    return;
                }
            }
        } else if (z) {
            zzr();
            if (!this.zzl) {
                zzs();
                return;
            }
        }
        if (zzn()) {
            return;
        }
        zzt();
    }

    public final void zzc(boolean z) {
        if (!this.zzn && z) {
            zzr();
        }
        zzo(z, true);
    }

    public final synchronized boolean zzd() {
        return this.zzl;
    }

    public final void zze(zzdsb zzdsbVar) {
        zzp(zzdsbVar, true);
    }

    public final zzdsb zzf() {
        return this.zzk;
    }

    public final synchronized String zzg() {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue() && zzn()) {
            if (this.zzj < com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis() / 1000) {
                this.zzh = JsonUtils.EMPTY_JSON;
                this.zzj = Long.MAX_VALUE;
                return "";
            }
            if (this.zzh.equals(JsonUtils.EMPTY_JSON)) {
                return "";
            }
            return this.zzh;
        }
        return "";
    }

    public final synchronized String zzh() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("isTestMode", this.zzl);
            jSONObject.put("gesture", this.zzk);
            if (this.zzj > com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis() / 1000) {
                jSONObject.put("networkExtras", this.zzh);
                jSONObject.put("networkExtrasExpirationSecs", this.zzj);
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final synchronized void zzi(String str, long j) {
        this.zzh = str;
        this.zzj = j;
        zzu();
    }

    public final synchronized void zzj(String str, zzdru zzdruVar) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue() && zzn()) {
            if (this.zzm >= ((Integer) zzbba.zzc().zzb(zzbfq.zzfW)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zzi("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            if (!this.zzg.containsKey(str)) {
                this.zzg.put(str, new ArrayList());
            }
            this.zzm++;
            this.zzg.get(str).add(zzdruVar);
        }
    }

    public final synchronized void zzk(zzbcx zzbcxVar, zzdse zzdseVar) {
        if (!zzn()) {
            try {
                zzbcxVar.zze(zzeuf.zzd(17, null, null));
                return;
            } catch (RemoteException unused) {
                com.google.android.gms.ads.internal.util.zze.zzi("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfU)).booleanValue()) {
            this.zzo = zzdseVar;
            this.zza.zzg(zzbcxVar, new zzblq(this));
            return;
        } else {
            try {
                zzbcxVar.zze(zzeuf.zzd(1, null, null));
                return;
            } catch (RemoteException unused2) {
                com.google.android.gms.ads.internal.util.zze.zzi("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    public final synchronized void zzl(String str) {
        this.zzi = str;
    }

    public final synchronized JSONObject zzm() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put(TapjoyConstants.TJC_PLATFORM, "ANDROID");
            jSONObject.put("internalSdkVersion", this.zzf);
            jSONObject.put("adapters", this.zzd.zzb());
            if (this.zzj < com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis() / 1000) {
                this.zzh = JsonUtils.EMPTY_JSON;
            }
            jSONObject.put("networkExtras", this.zzh);
            jSONObject.put("adSlots", zzq());
            jSONObject.put("appInfo", this.zze.zza());
            String strZzd = com.google.android.gms.ads.internal.zzs.zzg().zzl().zzn().zzd();
            if (!TextUtils.isEmpty(strZzd)) {
                jSONObject.put("cld", new JSONObject(strZzd));
            }
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgk)).booleanValue() && !TextUtils.isEmpty(this.zzi)) {
                String strValueOf = String.valueOf(this.zzi);
                com.google.android.gms.ads.internal.util.zze.zzd(strValueOf.length() != 0 ? "Policy violation data: ".concat(strValueOf) : new String("Policy violation data: "));
                jSONObject.put("policyViolations", new JSONObject(this.zzi));
            }
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgj)).booleanValue()) {
                jSONObject.put("openAction", this.zzo);
                jSONObject.put("gesture", this.zzk);
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.zzs.zzg().zzh(e, "Inspector.toJson");
            com.google.android.gms.ads.internal.util.zze.zzj("Ad inspector encountered an error", e);
        }
        return jSONObject;
    }

    public final synchronized boolean zzn() {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzgj)).booleanValue()) {
            return this.zzl || com.google.android.gms.ads.internal.zzs.zzm().zzk();
        }
        return this.zzl;
    }
}
