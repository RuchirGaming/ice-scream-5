package com.google.android.gms.internal.ads;

import com.ironsource.sdk.ISNAdView.ISNAdViewConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzceh implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcei zzb;

    zzceh(zzcei zzceiVar, boolean z) {
        this.zzb = zzceiVar;
        this.zza = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzI("windowVisibilityChanged", ISNAdViewConstants.IS_VISIBLE_KEY, String.valueOf(this.zza));
    }
}
