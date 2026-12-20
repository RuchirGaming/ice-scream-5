package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzdni {
    private final Map<String, zzdnh> zza = new HashMap();

    zzdni() {
    }

    final synchronized void zza(String str, zzeub zzeubVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdnh(str, zzeubVar.zzz(), zzeubVar.zzA()));
        } catch (zzetp unused) {
        }
    }

    final synchronized void zzb(String str, zzbtl zzbtlVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdnh(str, zzbtlVar.zzf(), zzbtlVar.zzg()));
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public final synchronized zzdnh zzc(String str) {
        return this.zza.get(str);
    }

    @Nullable
    public final zzdnh zzd(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            zzdnh zzdnhVarZzc = zzc(it.next());
            if (zzdnhVarZzc != null) {
                return zzdnhVarZzc;
            }
        }
        return null;
    }
}
