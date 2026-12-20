package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeww {
    public static final <O> zzexc<O> zza(zzfla<O> zzflaVar, Object obj, zzexd zzexdVar) {
        return new zzexc<>(zzexdVar, obj, zzexd.zza, Collections.emptyList(), zzflaVar);
    }

    public static final <O> zzexc<O> zzb(Callable<O> callable, Object obj, zzexd zzexdVar) {
        return zzc(callable, zzexdVar.zzb, obj, zzexdVar);
    }

    public static final <O> zzexc<O> zzc(Callable<O> callable, zzflb zzflbVar, Object obj, zzexd zzexdVar) {
        return new zzexc<>(zzexdVar, obj, zzexd.zza, Collections.emptyList(), zzflbVar.zzb(callable));
    }

    public static final zzexc zzd(final zzewq zzewqVar, zzflb zzflbVar, Object obj, zzexd zzexdVar) {
        return zzc(new Callable(zzewqVar) { // from class: com.google.android.gms.internal.ads.zzewv
            private final zzewq zza;

            {
                this.zza = zzewqVar;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                this.zza.zza();
                return null;
            }
        }, zzflbVar, obj, zzexdVar);
    }
}
