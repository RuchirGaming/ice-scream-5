package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzepb implements Runnable {
    private final zzefe zza;

    private zzepb(zzefe zzefeVar) {
        this.zza = zzefeVar;
    }

    static Runnable zza(zzefe zzefeVar) {
        return new zzepb(zzefeVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzbN();
    }
}
