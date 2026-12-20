package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzg implements Runnable {
    private final /* synthetic */ SkuDetailsResponseListener zza;

    zzg(BillingClientImpl billingClientImpl, SkuDetailsResponseListener skuDetailsResponseListener) {
        this.zza = skuDetailsResponseListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.onSkuDetailsResponse(zzak.zzp, null);
    }
}
