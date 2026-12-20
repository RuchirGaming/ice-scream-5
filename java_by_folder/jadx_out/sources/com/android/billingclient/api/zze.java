package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zze extends BroadcastReceiver {
    private final PurchasesUpdatedListener zza;
    private boolean zzb;
    private final /* synthetic */ zzd zzc;

    private zze(zzd zzdVar, PurchasesUpdatedListener purchasesUpdatedListener) {
        this.zzc = zzdVar;
        this.zza = purchasesUpdatedListener;
    }

    public final void zza(Context context, IntentFilter intentFilter) {
        if (this.zzb) {
            return;
        }
        context.registerReceiver(this.zzc.zzb, intentFilter);
        this.zzb = true;
    }

    public final void zza(Context context) {
        if (this.zzb) {
            context.unregisterReceiver(this.zzc.zzb);
            this.zzb = false;
        } else {
            com.google.android.gms.internal.play_billing.zza.zzb("BillingBroadcastManager", "Receiver is not registered.");
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.onPurchasesUpdated(com.google.android.gms.internal.play_billing.zza.zzb(intent, "BillingBroadcastManager"), com.google.android.gms.internal.play_billing.zza.zza(intent.getExtras()));
    }
}
