package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzbpa implements Runnable {
    private final zzbol zza;

    private zzbpa(zzbol zzbolVar) {
        this.zza = zzbolVar;
    }

    static Runnable zza(zzbol zzbolVar) {
        return new zzbpa(zzbolVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzi();
    }
}
