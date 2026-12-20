package com.android.billingclient.api;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzaa implements Callable<Purchase.PurchasesResult> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ BillingClientImpl zzb;

    zzaa(BillingClientImpl billingClientImpl, String str) {
        this.zzb = billingClientImpl;
        this.zza = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Purchase.PurchasesResult call() throws Exception {
        return this.zzb.zzd(this.zza);
    }
}
