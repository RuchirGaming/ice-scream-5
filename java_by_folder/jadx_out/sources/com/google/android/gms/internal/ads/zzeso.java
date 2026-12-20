package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeso extends zzfaw {
    final /* synthetic */ zzbby zza;
    final /* synthetic */ zzesp zzb;

    zzeso(zzesp zzespVar, zzbby zzbbyVar) {
        this.zzb = zzespVar;
        this.zza = zzbbyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfaw
    public final void zzl() {
        if (this.zzb.zzd != null) {
            try {
                this.zza.zze();
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzl("#007 Could not call remote method.", e);
            }
        }
    }
}
