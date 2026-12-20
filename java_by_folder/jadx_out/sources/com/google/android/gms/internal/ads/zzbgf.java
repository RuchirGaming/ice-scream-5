package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbgf {
    private final List<zzbgc> zza = new LinkedList();
    private final Map<String, String> zzb = new LinkedHashMap();
    private final Object zzc = new Object();

    public zzbgf(boolean z, String str, String str2) {
        this.zzb.put(Constants.ParametersKeys.ACTION, "make_wv");
        this.zzb.put("ad_format", str2);
    }

    public static final zzbgc zzf() {
        return new zzbgc(com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime(), null, null);
    }

    public final void zza(zzbgf zzbgfVar) {
        synchronized (this.zzc) {
        }
    }

    public final boolean zzb(zzbgc zzbgcVar, long j, String... strArr) {
        synchronized (this.zzc) {
            for (String str : strArr) {
                this.zza.add(new zzbgc(j, str, zzbgcVar));
            }
        }
        return true;
    }

    public final zzbge zzc() {
        zzbge zzbgeVar;
        boolean zBooleanValue = ((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.zzc) {
            for (zzbgc zzbgcVar : this.zza) {
                long jZza = zzbgcVar.zza();
                String strZzb = zzbgcVar.zzb();
                zzbgc zzbgcVarZzc = zzbgcVar.zzc();
                if (zzbgcVarZzc != null && jZza > 0) {
                    long jZza2 = jZza - zzbgcVarZzc.zza();
                    sb.append(strZzb);
                    sb.append('.');
                    sb.append(jZza2);
                    sb.append(',');
                    if (zBooleanValue) {
                        if (map.containsKey(Long.valueOf(zzbgcVarZzc.zza()))) {
                            StringBuilder sb2 = (StringBuilder) map.get(Long.valueOf(zzbgcVarZzc.zza()));
                            sb2.append('+');
                            sb2.append(strZzb);
                        } else {
                            map.put(Long.valueOf(zzbgcVarZzc.zza()), new StringBuilder(strZzb));
                        }
                    }
                }
            }
            this.zza.clear();
            String string = null;
            if (!TextUtils.isEmpty(null)) {
                sb.append((String) null);
            } else if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            StringBuilder sb3 = new StringBuilder();
            if (zBooleanValue) {
                for (Map.Entry entry : map.entrySet()) {
                    sb3.append((CharSequence) entry.getValue());
                    sb3.append('.');
                    sb3.append(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis() + (((Long) entry.getKey()).longValue() - com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime()));
                    sb3.append(',');
                }
                if (sb3.length() > 0) {
                    sb3.setLength(sb3.length() - 1);
                }
                string = sb3.toString();
            }
            zzbgeVar = new zzbge(sb.toString(), string);
        }
        return zzbgeVar;
    }

    public final void zzd(String str, String str2) {
        zzbfv zzbfvVarZza;
        if (TextUtils.isEmpty(str2) || (zzbfvVarZza = com.google.android.gms.ads.internal.zzs.zzg().zza()) == null) {
            return;
        }
        synchronized (this.zzc) {
            zzbgb zzbgbVarZzd = zzbfvVarZza.zzd(str);
            Map<String, String> map = this.zzb;
            map.put(str, zzbgbVarZzd.zza(map.get(str), str2));
        }
    }

    public final Map<String, String> zze() {
        Map<String, String> map;
        synchronized (this.zzc) {
            com.google.android.gms.ads.internal.zzs.zzg().zza();
            map = this.zzb;
        }
        return map;
    }
}
