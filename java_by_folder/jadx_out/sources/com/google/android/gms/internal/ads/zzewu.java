package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzewu {
    final /* synthetic */ zzexd zza;
    private final Object zzb;
    private final List<zzfla<?>> zzc;

    /* synthetic */ zzewu(zzexd zzexdVar, Object obj, List list, zzews zzewsVar) {
        this.zza = zzexdVar;
        this.zzb = obj;
        this.zzc = list;
    }

    public final <O> zzexc<O> zza(Callable<O> callable) {
        zzfkr zzfkrVarZzo = zzfks.zzo(this.zzc);
        zzfla zzflaVarZza = zzfkrVarZzo.zza(zzewt.zza, zzccz.zzf);
        zzexd zzexdVar = this.zza;
        return new zzexc<>(zzexdVar, this.zzb, zzflaVarZza, this.zzc, zzfkrVarZzo.zza(callable, zzexdVar.zzb));
    }
}
