package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzarx implements Runnable {
    final /* synthetic */ zzajt zza;
    final /* synthetic */ zzasc zzb;

    zzarx(zzasc zzascVar, zzajt zzajtVar) {
        this.zzb = zzascVar;
        this.zza = zzajtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzl(this.zza);
    }
}
