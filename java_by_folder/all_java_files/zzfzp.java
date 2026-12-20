package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzp {
    zzfzp() {
    }

    public static final int zza(int i, Object obj, Object obj2) {
        zzfzo zzfzoVar = (zzfzo) obj;
        if (zzfzoVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzfzoVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzfzo) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzfzo zzfzoVarZzc = (zzfzo) obj;
        zzfzo zzfzoVar = (zzfzo) obj2;
        if (!zzfzoVar.isEmpty()) {
            if (!zzfzoVarZzc.zze()) {
                zzfzoVarZzc = zzfzoVarZzc.zzc();
            }
            zzfzoVarZzc.zzb(zzfzoVar);
        }
        return zzfzoVarZzc;
    }
}
