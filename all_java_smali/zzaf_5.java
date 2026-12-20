package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzaf implements Runnable {
    private final /* synthetic */ BillingClientImpl.zza zza;

    zzaf(BillingClientImpl.zza zzaVar) {
        this.zza = zzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BillingClientImpl.this.zza = 0;
        BillingClientImpl.this.zzg = null;
        this.zza.zza(zzak.zzp);
    }
}
