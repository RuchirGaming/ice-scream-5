package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcdv implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcdz zzc;

    zzcdv(zzcdz zzcdzVar, int i, int i2) {
        this.zzc = zzcdzVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zzs != null) {
            this.zzc.zzs.zzj(this.zza, this.zzb);
        }
    }
}
