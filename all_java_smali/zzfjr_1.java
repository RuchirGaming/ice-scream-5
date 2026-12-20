package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfjr implements Runnable {
    final /* synthetic */ zzfgu zza;
    final /* synthetic */ zzfjs zzb;

    zzfjr(zzfjs zzfjsVar, zzfgu zzfguVar) {
        this.zzb = zzfjsVar;
        this.zza = zzfguVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfjs.zzA(this.zzb, this.zza);
    }
}
