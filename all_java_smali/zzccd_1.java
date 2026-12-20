package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzccd extends Thread {
    final /* synthetic */ String zza;

    zzccd(zzcce zzcceVar, String str) {
        this.zza = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzccs(null).zza(this.zza);
    }
}
