package com.google.android.gms.internal.ads;

import android.view.Surface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzasa implements Runnable {
    final /* synthetic */ Surface zza;
    final /* synthetic */ zzasc zzb;

    zzasa(zzasc zzascVar, Surface surface) {
        this.zzb = zzascVar;
        this.zza = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzo(this.zza);
    }
}
