package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzatd implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzath zzb;

    zzatd(zzath zzathVar, View view) {
        this.zzb = zzathVar;
        this.zza = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
