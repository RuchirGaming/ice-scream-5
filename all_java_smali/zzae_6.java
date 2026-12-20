package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzae implements Runnable {
    private final /* synthetic */ BillingResult zza;
    private final /* synthetic */ BillingClientImpl.zza zzb;

    zzae(BillingClientImpl.zza zzaVar, BillingResult billingResult) {
        this.zzb = zzaVar;
        this.zza = billingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb.zzb) {
            if (this.zzb.zzd != null) {
                this.zzb.zzd.onBillingSetupFinished(this.zza);
            }
        }
    }
}
