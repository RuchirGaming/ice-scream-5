package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcdt implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcdz zzc;

    zzcdt(zzcdz zzcdzVar, String str, String str2) {
        this.zzc = zzcdzVar;
        this.zza = str;
        this.zzb = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zzs != null) {
            this.zzc.zzs.zzf(this.zza, this.zzb);
        }
    }
}
