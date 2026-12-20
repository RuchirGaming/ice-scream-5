package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzp implements Runnable {
    private final /* synthetic */ Exception zza;
    private final /* synthetic */ zzm zzb;

    zzp(zzm zzmVar, Exception exc) {
        this.zzb = zzmVar;
        this.zza = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 32);
        sb.append("Error acknowledge purchase; ex: ");
        sb.append(strValueOf);
        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", sb.toString());
        this.zzb.zza.onAcknowledgePurchaseResponse(zzak.zzo);
    }
}
