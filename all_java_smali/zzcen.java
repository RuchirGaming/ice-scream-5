package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcen implements Runnable {
    final /* synthetic */ zzcea zza;

    zzcen(zzceo zzceoVar, zzcea zzceaVar) {
        this.zza = zzceaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzi();
    }
}
