package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaom implements Runnable {
    final /* synthetic */ IOException zza;
    final /* synthetic */ zzaoq zzb;

    zzaom(zzaoq zzaoqVar, IOException iOException) {
        this.zzb = zzaoqVar;
        this.zza = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zze.zzi(this.zza);
    }
}
