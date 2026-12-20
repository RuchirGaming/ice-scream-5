package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzfzi {
    private static final zzfzi zza;
    private static final zzfzi zzb;

    static {
        zzfzf zzfzfVar = null;
        zza = new zzfzg(zzfzfVar);
        zzb = new zzfzh(zzfzfVar);
    }

    /* synthetic */ zzfzi(zzfzf zzfzfVar) {
    }

    static zzfzi zzd() {
        return zza;
    }

    static zzfzi zze() {
        return zzb;
    }

    abstract <L> List<L> zza(Object obj, long j);

    abstract void zzb(Object obj, long j);

    abstract <L> void zzc(Object obj, Object obj2, long j);
}
