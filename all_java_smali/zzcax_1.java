package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzcax {
    static zzcax zza;

    public static synchronized zzcax zzd(Context context) {
        if (zza != null) {
            return zza;
        }
        Context applicationContext = context.getApplicationContext();
        zzbfq.zza(applicationContext);
        com.google.android.gms.ads.internal.util.zzg zzgVarZzl = com.google.android.gms.ads.internal.zzs.zzg().zzl();
        zzgVarZzl.zza(applicationContext);
        zzcac zzcacVar = new zzcac(null);
        zzcacVar.zza(applicationContext);
        zzcacVar.zzb(com.google.android.gms.ads.internal.zzs.zzj());
        zzcacVar.zzc(zzgVarZzl);
        zzcacVar.zzd(com.google.android.gms.ads.internal.zzs.zzA());
        zzcax zzcaxVarZze = zzcacVar.zze();
        zza = zzcaxVarZze;
        zzcaxVarZze.zza().zza();
        zza.zzb().zze();
        final zzcbc zzcbcVarZzc = zza.zzc();
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzal)).booleanValue()) {
            final HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject((String) zzbba.zzc().zzb(zzbfq.zzan));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (strOptString != null) {
                                hashSet.add(strOptString);
                            }
                        }
                        map.put(next, hashSet);
                    }
                }
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    zzcbcVarZzc.zzb((String) it.next());
                }
                zzcbcVarZzc.zza(new zzcbb(zzcbcVarZzc, map) { // from class: com.google.android.gms.internal.ads.zzcaz
                    private final zzcbc zza;
                    private final Map zzb;

                    {
                        this.zza = zzcbcVarZzc;
                        this.zzb = map;
                    }

                    @Override // com.google.android.gms.internal.ads.zzcbb
                    public final void zza(SharedPreferences sharedPreferences, String str, String str2) {
                        this.zza.zzc(this.zzb, sharedPreferences, str, str2);
                    }
                });
            } catch (JSONException e) {
                com.google.android.gms.ads.internal.util.zze.zze("Failed to parse listening list", e);
            }
        }
        return zza;
    }

    abstract zzbzv zza();

    abstract zzbzz zzb();

    abstract zzcbc zzc();
}
