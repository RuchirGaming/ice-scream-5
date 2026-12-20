package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzn implements Runnable {
    final /* synthetic */ zzac zza;
    final /* synthetic */ zzo zzb;

    zzn(zzo zzoVar, zzac zzacVar) {
        this.zzb = zzoVar;
        this.zza = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzc.put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
