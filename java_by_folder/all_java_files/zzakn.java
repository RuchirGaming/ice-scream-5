package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzakn implements Runnable {
    final /* synthetic */ zzall zza;
    final /* synthetic */ zzakp zzb;

    zzakn(zzakp zzakpVar, zzall zzallVar) {
        this.zzb = zzakpVar;
        this.zza = zzallVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza();
    }
}
