package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzddt implements Runnable {
    private final zzcib zza;

    private zzddt(zzcib zzcibVar) {
        this.zza = zzcibVar;
    }

    static Runnable zza(zzcib zzcibVar) {
        return new zzddt(zzcibVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.destroy();
    }
}
