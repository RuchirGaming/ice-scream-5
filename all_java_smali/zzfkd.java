package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfkd extends zzfke {
    final /* synthetic */ zzfkf zza;
    private final Callable zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfkd(zzfkf zzfkfVar, Callable callable, Executor executor) {
        super(zzfkfVar, executor);
        this.zza = zzfkfVar;
        if (callable == null) {
            throw null;
        }
        this.zzc = callable;
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final Object zza() throws Exception {
        return this.zzc.call();
    }

    @Override // com.google.android.gms.internal.ads.zzfke
    final void zzb(Object obj) {
        this.zza.zzh(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfkz
    final String zzc() {
        return this.zzc.toString();
    }
}
