package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdlw extends VideoController.VideoLifecycleCallbacks {
    private final zzdgz zza;

    public zzdlw(zzdgz zzdgzVar) {
        this.zza = zzdgzVar;
    }

    private static zzbdm zza(zzdgz zzdgzVar) {
        zzbdj zzbdjVarZzw = zzdgzVar.zzw();
        if (zzbdjVarZzw == null) {
            return null;
        }
        try {
            return zzbdjVarZzw.zzo();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        zzbdm zzbdmVarZza = zza(this.zza);
        if (zzbdmVarZza == null) {
            return;
        }
        try {
            zzbdmVarZza.zzh();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Unable to call onVideoEnd()", e);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        zzbdm zzbdmVarZza = zza(this.zza);
        if (zzbdmVarZza == null) {
            return;
        }
        try {
            zzbdmVarZza.zzg();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Unable to call onVideoEnd()", e);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
        zzbdm zzbdmVarZza = zza(this.zza);
        if (zzbdmVarZza == null) {
            return;
        }
        try {
            zzbdmVarZza.zze();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Unable to call onVideoEnd()", e);
        }
    }
}
