package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzdrm implements zzfko<String> {
    final /* synthetic */ zzdro zza;

    zzdrm(zzdro zzdroVar) {
        this.zza = zzdroVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        synchronized (this) {
            zzdro.zzl(this.zza, true);
            this.zza.zzu("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - this.zza.zzd));
            this.zza.zze.zzd(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(@Nullable String str) {
        final String str2 = str;
        synchronized (this) {
            zzdro.zzl(this.zza, true);
            this.zza.zzu("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - this.zza.zzd));
            this.zza.zzi.execute(new Runnable(this, str2) { // from class: com.google.android.gms.internal.ads.zzdrl
                private final zzdrm zza;
                private final String zzb;

                {
                    this.zza = this;
                    this.zzb = str2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzdrm zzdrmVar = this.zza;
                    zzdro.zzq(zzdrmVar.zza, this.zzb);
                }
            });
        }
    }
}
