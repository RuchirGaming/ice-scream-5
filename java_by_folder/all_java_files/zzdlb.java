package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdlb implements zzbhw {
    final /* synthetic */ zzdlc zza;

    zzdlb(zzdlc zzdlcVar) {
        this.zza = zzdlcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhw
    public final void zza() {
        if (this.zza.zzd != null) {
            this.zza.zzd.zza("_videoMediaView");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhw
    public final void zzb(MotionEvent motionEvent) {
    }

    @Override // com.google.android.gms.internal.ads.zzbhw
    public final JSONObject zzc() {
        return null;
    }
}
