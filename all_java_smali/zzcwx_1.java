package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcwx extends zzdbe<zzcwz> {
    private boolean zzb;

    public zzcwx(Set<zzdcx<zzcwz>> set) {
        super(set);
        this.zzb = false;
    }

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzr(zzcww.zza);
        this.zzb = true;
    }
}
