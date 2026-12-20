package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaun implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzauo zza;

    zzaun(zzauo zzauoVar) {
        this.zza = zzauoVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        synchronized (this.zza.zzb) {
            this.zza.zze = null;
            if (this.zza.zzc != null) {
                zzauo.zzj(this.zza, null);
            }
            this.zza.zzb.notifyAll();
        }
    }
}
