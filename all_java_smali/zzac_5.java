package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzac implements Runnable {
    private final /* synthetic */ SkuDetails.zza zza;
    private final /* synthetic */ zzad zzb;

    zzac(zzad zzadVar, SkuDetails.zza zzaVar) {
        this.zzb = zzadVar;
        this.zza = zzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.onSkuDetailsResponse(BillingResult.newBuilder().setResponseCode(this.zza.zzb()).setDebugMessage(this.zza.zzc()).build(), this.zza.zza());
    }
}
