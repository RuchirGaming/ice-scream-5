package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzdgo implements Runnable {
    private final zzdhh zza;

    private zzdgo(zzdhh zzdhhVar) {
        this.zza = zzdhhVar;
    }

    static Runnable zza(zzdhh zzdhhVar) {
        return new zzdgo(zzdhhVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzu();
    }
}
