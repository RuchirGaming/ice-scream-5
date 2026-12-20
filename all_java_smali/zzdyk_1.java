package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzdyk implements Runnable {
    private final zzdnc zza;

    private zzdyk(zzdnc zzdncVar) {
        this.zza = zzdncVar;
    }

    static Runnable zza(zzdnc zzdncVar) {
        return new zzdyk(zzdncVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}
