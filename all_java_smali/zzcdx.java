package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcdx implements Runnable {
    final /* synthetic */ zzcdz zza;

    zzcdx(zzcdz zzcdzVar) {
        this.zza = zzcdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzs != null) {
            if (!this.zza.zzt) {
                this.zza.zzs.zzk();
                zzcdz.zzv(this.zza, true);
            }
            this.zza.zzs.zzc();
        }
    }
}
