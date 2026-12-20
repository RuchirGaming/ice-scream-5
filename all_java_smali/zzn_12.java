package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzn implements Runnable {
    private final /* synthetic */ PurchaseHistoryResponseListener zza;

    zzn(BillingClientImpl billingClientImpl, PurchaseHistoryResponseListener purchaseHistoryResponseListener) {
        this.zza = purchaseHistoryResponseListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.onPurchaseHistoryResponse(zzak.zzp, null);
    }
}
