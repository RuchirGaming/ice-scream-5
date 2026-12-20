package com.android.billingclient.api;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzag implements Callable<Void> {
    private final /* synthetic */ BillingClientImpl.zza zza;

    zzag(BillingClientImpl.zza zzaVar) {
        this.zza = zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Void call() {
        int iZza;
        synchronized (this.zza.zzb) {
            if (this.zza.zzc) {
                return null;
            }
            int i = 3;
            try {
                String packageName = BillingClientImpl.this.zzf.getPackageName();
                int i2 = 14;
                iZza = 3;
                while (true) {
                    if (i2 < 3) {
                        i2 = 0;
                        break;
                    }
                    try {
                        iZza = BillingClientImpl.this.zzg.zza(i2, packageName, BillingClient.SkuType.SUBS);
                        if (iZza == 0) {
                            break;
                        }
                        i2--;
                    } catch (Exception unused) {
                        i = iZza;
                        com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "Exception while checking if billing is supported; try to reconnect");
                        BillingClientImpl.this.zza = 0;
                        BillingClientImpl.this.zzg = null;
                        iZza = i;
                    }
                }
                boolean z = true;
                BillingClientImpl.this.zzj = i2 >= 5;
                BillingClientImpl.this.zzi = i2 >= 3;
                if (i2 < 3) {
                    com.google.android.gms.internal.play_billing.zza.zza("BillingClient", "In-app billing API does not support subscription on this device.");
                }
                for (int i3 = 14; i3 >= 3; i3--) {
                    iZza = BillingClientImpl.this.zzg.zza(i3, packageName, BillingClient.SkuType.INAPP);
                    if (iZza == 0) {
                        BillingClientImpl.this.zzk = i3;
                        break;
                    }
                }
                BillingClientImpl.this.zzr = BillingClientImpl.this.zzk >= 14;
                BillingClientImpl.this.zzq = BillingClientImpl.this.zzk >= 13;
                BillingClientImpl.this.zzp = BillingClientImpl.this.zzk >= 12;
                BillingClientImpl.this.zzo = BillingClientImpl.this.zzk >= 10;
                BillingClientImpl.this.zzn = BillingClientImpl.this.zzk >= 9;
                BillingClientImpl.this.zzm = BillingClientImpl.this.zzk >= 8;
                BillingClientImpl billingClientImpl = BillingClientImpl.this;
                if (BillingClientImpl.this.zzk < 6) {
                    z = false;
                }
                billingClientImpl.zzl = z;
                if (BillingClientImpl.this.zzk < 3) {
                    com.google.android.gms.internal.play_billing.zza.zzb("BillingClient", "In-app billing API version 3 is not supported on this device.");
                }
                if (iZza == 0) {
                    BillingClientImpl.this.zza = 2;
                } else {
                    BillingClientImpl.this.zza = 0;
                    BillingClientImpl.this.zzg = null;
                }
            } catch (Exception unused2) {
            }
            if (iZza == 0) {
                this.zza.zza(zzak.zzn);
            } else {
                this.zza.zza(zzak.zza);
            }
            return null;
        }
    }
}
