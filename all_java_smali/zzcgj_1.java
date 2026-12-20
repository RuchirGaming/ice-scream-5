package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcgj implements Runnable {
    final /* synthetic */ zzcgk zza;

    zzcgj(zzcgk zzcgkVar) {
        this.zza = zzcgkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzs.zzy().zzb(this.zza);
    }
}
