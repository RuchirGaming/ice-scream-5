package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfa;
import com.google.android.gms.internal.ads.zzfb;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzo implements Callable<zzfb> {
    final /* synthetic */ zzr zza;

    zzo(zzr zzrVar) {
        this.zza = zzrVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ zzfb call() throws Exception {
        return new zzfb(zzfa.zzs(this.zza.zza.zza, this.zza.zzd, false, 1));
    }
}
