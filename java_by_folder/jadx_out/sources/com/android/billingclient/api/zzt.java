package com.android.billingclient.api;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzt implements Runnable {
    private final /* synthetic */ Future zza;
    private final /* synthetic */ Runnable zzb;

    zzt(BillingClientImpl billingClientImpl, Future future, Runnable runnable) {
        this.zza = future;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.isDone() || this.zza.isCancelled()) {
            return;
        }
        this.zza.cancel(true);
        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Async task is taking too long, cancel it!");
        Runnable runnable = this.zzb;
        if (runnable != null) {
            runnable.run();
        }
    }
}
