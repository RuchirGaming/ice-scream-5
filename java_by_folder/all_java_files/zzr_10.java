package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzr implements Runnable {
    private final /* synthetic */ AcknowledgePurchaseResponseListener zza;

    zzr(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        this.zza = acknowledgePurchaseResponseListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.onAcknowledgePurchaseResponse(zzak.zzp);
    }
}
