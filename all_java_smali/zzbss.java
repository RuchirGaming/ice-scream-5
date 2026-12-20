package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.AdRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbss implements Runnable {
    final /* synthetic */ AdRequest.ErrorCode zza;
    final /* synthetic */ zzbsu zzb;

    zzbss(zzbsu zzbsuVar, AdRequest.ErrorCode errorCode) {
        this.zzb = zzbsuVar;
        this.zza = errorCode;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zza.zzg(zzbsv.zza(this.zza));
        } catch (RemoteException e) {
            zzccn.zzl("#007 Could not call remote method.", e);
        }
    }
}
