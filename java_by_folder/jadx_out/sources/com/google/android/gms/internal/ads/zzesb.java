package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzesb implements Runnable {
    private final zzerw zza;

    private zzesb(zzerw zzerwVar) {
        this.zza = zzerwVar;
    }

    static Runnable zza(zzerw zzerwVar) {
        return new zzesb(zzerwVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzbN();
    }
}
