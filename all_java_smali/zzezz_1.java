package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzezz implements Runnable {
    final /* synthetic */ zzfaa zza;
    private final WebView zzb;

    zzezz(zzfaa zzfaaVar) {
        this.zza = zzfaaVar;
        this.zzb = this.zza.zza;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
