package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbei implements Runnable {
    final /* synthetic */ zzbej zza;

    zzbei(zzbej zzbejVar) {
        this.zza = zzbejVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zza != null) {
            try {
                this.zza.zza.zzc(1);
            } catch (RemoteException e) {
                zzccn.zzj("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
