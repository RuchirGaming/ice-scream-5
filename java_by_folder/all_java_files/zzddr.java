package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.VideoController;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzddr extends zzdbe<VideoController.VideoLifecycleCallbacks> {
    private boolean zzb;

    protected zzddr(Set<zzdcx<VideoController.VideoLifecycleCallbacks>> set) {
        super(set);
    }

    public final void zza() {
        zzr(zzddm.zza);
    }

    public final void zzb() {
        zzr(zzddn.zza);
    }

    public final synchronized void zzc() {
        zzr(zzddo.zza);
        this.zzb = true;
    }

    public final synchronized void zzd() {
        if (!this.zzb) {
            zzr(zzddp.zza);
            this.zzb = true;
        }
        zzr(zzddq.zza);
    }
}
