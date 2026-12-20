package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcbc {
    private final Map<String, zzcba> zza = new HashMap();
    private final List<zzcbb> zzb = new ArrayList();
    private final Context zzc;
    private final zzbzz zzd;

    zzcbc(Context context, zzbzz zzbzzVar) {
        this.zzc = context;
        this.zzd = zzbzzVar;
    }

    final synchronized void zza(zzcbb zzcbbVar) {
        this.zzb.add(zzcbbVar);
    }

    final synchronized void zzb(String str) {
        if (this.zza.containsKey(str)) {
            return;
        }
        SharedPreferences defaultSharedPreferences = "__default__".equals(str) ? PreferenceManager.getDefaultSharedPreferences(this.zzc) : this.zzc.getSharedPreferences(str, 0);
        zzcba zzcbaVar = new zzcba(this, str);
        this.zza.put(str, zzcbaVar);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(zzcbaVar);
    }

    final /* synthetic */ void zzc(Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            this.zzd.zzb();
        }
    }
}
