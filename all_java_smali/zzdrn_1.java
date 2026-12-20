package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdrn extends zzbnm {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzcde zzd;
    final /* synthetic */ zzdro zze;

    zzdrn(zzdro zzdroVar, Object obj, String str, long j, zzcde zzcdeVar) {
        this.zze = zzdroVar;
        this.zza = obj;
        this.zzb = str;
        this.zzc = j;
        this.zzd = zzcdeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnn
    public final void zze() {
        synchronized (this.zza) {
            this.zze.zzu(this.zzb, true, "", (int) (com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - this.zzc));
            this.zze.zzl.zzb(this.zzb);
            this.zze.zzo.zzb(this.zzb);
            this.zzd.zzc(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnn
    public final void zzf(String str) {
        synchronized (this.zza) {
            this.zze.zzu(this.zzb, false, str, (int) (com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime() - this.zzc));
            this.zze.zzl.zzc(this.zzb, "error");
            this.zze.zzo.zzc(this.zzb, "error");
            this.zzd.zzc(false);
        }
    }
}
