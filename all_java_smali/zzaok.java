package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaok implements Runnable {
    final /* synthetic */ zzaoq zza;

    zzaok(zzaoq zzaoqVar) {
        this.zza = zzaoqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzF) {
            return;
        }
        this.zza.zzo.zzn(this.zza);
    }
}
