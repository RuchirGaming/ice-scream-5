package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbef implements Runnable {
    final /* synthetic */ zzbeg zza;

    zzbef(zzbeg zzbegVar) {
        this.zza = zzbegVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zza.zza != null) {
            try {
                this.zza.zza.zza.zzc(1);
            } catch (RemoteException e) {
                zzccn.zzj("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
