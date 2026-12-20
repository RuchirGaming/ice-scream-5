package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbkl implements Runnable {
    final /* synthetic */ AdManagerAdView zza;
    final /* synthetic */ zzbbu zzb;
    final /* synthetic */ zzbkm zzc;

    zzbkl(zzbkm zzbkmVar, AdManagerAdView adManagerAdView, zzbbu zzbbuVar) {
        this.zzc = zzbkmVar;
        this.zza = adManagerAdView;
        this.zzb = zzbbuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zza(this.zzb)) {
            this.zzc.zza.onAdManagerAdViewLoaded(this.zza);
        } else {
            zzccn.zzi("Could not bind.");
        }
    }
}
