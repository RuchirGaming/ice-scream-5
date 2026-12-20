package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzet implements Runnable {
    final /* synthetic */ zzeu zza;

    zzet(zzeu zzeuVar) {
        this.zza = zzeuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzl) {
            if (this.zza.zzm) {
                return;
            }
            this.zza.zzm = true;
            try {
                zzeu.zzo(this.zza);
            } catch (Exception e) {
                this.zza.zzh.zzd(2023, -1L, e);
            }
            synchronized (this.zza.zzl) {
                this.zza.zzm = false;
            }
        }
    }
}
