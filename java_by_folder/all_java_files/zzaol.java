package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaol implements Runnable {
    final /* synthetic */ zzaoo zza;
    final /* synthetic */ zzaoq zzb;

    zzaol(zzaoq zzaoqVar, zzaoo zzaooVar) {
        this.zzb = zzaoqVar;
        this.zza = zzaooVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza();
        int size = this.zzb.zzn.size();
        for (int i = 0; i < size; i++) {
            ((zzapf) this.zzb.zzn.valueAt(i)).zzg();
        }
    }
}
