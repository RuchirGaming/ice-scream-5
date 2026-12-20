package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzakl implements Runnable {
    final /* synthetic */ zzajt zza;
    final /* synthetic */ zzakp zzb;

    zzakl(zzakp zzakpVar, zzajt zzajtVar) {
        this.zzb = zzakpVar;
        this.zza = zzajtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzh(this.zza);
    }
}
