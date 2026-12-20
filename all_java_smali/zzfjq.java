package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfjq implements Runnable {
    final /* synthetic */ zzfla zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzfjs zzc;

    zzfjq(zzfjs zzfjsVar, zzfla zzflaVar, int i) {
        this.zzc = zzfjsVar;
        this.zza = zzflaVar;
        this.zzb = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.zza.isCancelled()) {
                zzfjs.zzy(this.zzc, null);
                this.zzc.cancel(false);
            } else {
                this.zzc.zzK(this.zzb, this.zza);
            }
        } finally {
            zzfjs.zzA(this.zzc, (zzfgu) null);
        }
    }
}
