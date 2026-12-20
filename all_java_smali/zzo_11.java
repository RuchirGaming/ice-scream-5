package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzo implements Runnable {
    private final /* synthetic */ int zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzm zzc;

    zzo(zzm zzmVar, int i, String str) {
        this.zzc = zzmVar;
        this.zza = i;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.onAcknowledgePurchaseResponse(BillingResult.newBuilder().setResponseCode(this.zza).setDebugMessage(this.zzb).build());
    }
}
