package com.android.billingclient.api;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzm implements Callable<Void> {
    final /* synthetic */ AcknowledgePurchaseResponseListener zza;
    private final /* synthetic */ AcknowledgePurchaseParams zzb;
    private final /* synthetic */ BillingClientImpl zzc;

    zzm(BillingClientImpl billingClientImpl, AcknowledgePurchaseParams acknowledgePurchaseParams, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        this.zzc = billingClientImpl;
        this.zzb = acknowledgePurchaseParams;
        this.zza = acknowledgePurchaseResponseListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Void call() {
        try {
            Bundle bundleZzd = this.zzc.zzg.zzd(9, this.zzc.zzf.getPackageName(), this.zzb.getPurchaseToken(), com.google.android.gms.internal.play_billing.zza.zza(this.zzb, this.zzc.zzb));
            this.zzc.zza(new zzo(this, com.google.android.gms.internal.play_billing.zza.zza(bundleZzd, "BillingClient"), com.google.android.gms.internal.play_billing.zza.zzb(bundleZzd, "BillingClient")));
            return null;
        } catch (Exception e) {
            this.zzc.zza(new zzp(this, e));
            return null;
        }
    }
}
