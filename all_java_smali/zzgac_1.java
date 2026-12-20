package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgac {
    private static final zzgac zza = new zzgac();
    private final ConcurrentMap<Class<?>, zzgak<?>> zzc = new ConcurrentHashMap();
    private final zzgal zzb = new zzfzm();

    private zzgac() {
    }

    public static zzgac zza() {
        return zza;
    }

    public final <T> zzgak<T> zzb(Class<T> cls) {
        zzfyw.zzb(cls, "messageType");
        zzgak<T> zzgakVarZza = (zzgak) this.zzc.get(cls);
        if (zzgakVarZza == null) {
            zzgakVarZza = this.zzb.zza(cls);
            zzfyw.zzb(cls, "messageType");
            zzfyw.zzb(zzgakVarZza, "schema");
            zzgak<T> zzgakVar = (zzgak) this.zzc.putIfAbsent(cls, zzgakVarZza);
            if (zzgakVar != null) {
                return zzgakVar;
            }
        }
        return zzgakVarZza;
    }
}
