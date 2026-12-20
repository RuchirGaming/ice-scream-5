package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzk implements Runnable {
    private final /* synthetic */ BillingClientImpl.zzb zza;
    private final /* synthetic */ zzl zzb;

    zzk(zzl zzlVar, BillingClientImpl.zzb zzbVar) {
        this.zzb = zzlVar;
        this.zza = zzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onPurchaseHistoryResponse(this.zza.zza(), this.zza.zzb());
    }
}
