package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzced implements Runnable {
    private final zzceb zza;

    private zzced(zzceb zzcebVar) {
        this.zza = zzcebVar;
    }

    static Runnable zza(zzceb zzcebVar) {
        return new zzced(zzcebVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd();
    }
}
