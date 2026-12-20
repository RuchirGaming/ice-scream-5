package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcys implements Runnable {
    private final WeakReference<zzcyt> zza;

    /* synthetic */ zzcys(zzcyt zzcytVar, zzcyr zzcyrVar) {
        this.zza = new WeakReference<>(zzcytVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcyt zzcytVar = this.zza.get();
        if (zzcytVar != null) {
            zzcytVar.zzr(zzcyq.zza);
        }
    }
}
