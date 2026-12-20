package com.google.android.gms.ads.internal.util;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzm implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzr zzb;

    zzm(zzr zzrVar, Context context) {
        this.zzb = zzrVar;
        this.zza = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb.zzf) {
            this.zzb.zzg = zzr.zzT(this.zza);
            this.zzb.zzf.notifyAll();
        }
    }
}
