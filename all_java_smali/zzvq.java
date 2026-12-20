package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvq {
    private final zzut zza;
    private final zzahq zzb;
    private final zzahc zzc = new zzahc(new byte[64], 64);
    private boolean zzd;
    private boolean zze;
    private boolean zzf;

    public zzvq(zzut zzutVar, zzahq zzahqVar) {
        this.zza = zzutVar;
        this.zzb = zzahqVar;
    }

    public final void zza() {
        this.zzf = false;
        this.zza.zza();
    }

    public final void zzb(zzahd zzahdVar) throws zzkr {
        long jZze;
        zzahdVar.zzm(this.zzc.zza, 0, 3);
        this.zzc.zzd(0);
        this.zzc.zzf(8);
        this.zzd = this.zzc.zzg();
        this.zze = this.zzc.zzg();
        this.zzc.zzf(6);
        zzahdVar.zzm(this.zzc.zza, 0, this.zzc.zzh(8));
        this.zzc.zzd(0);
        if (this.zzd) {
            this.zzc.zzf(4);
            int iZzh = this.zzc.zzh(3);
            this.zzc.zzf(1);
            int iZzh2 = this.zzc.zzh(15);
            this.zzc.zzf(1);
            long jZzh = (((long) iZzh) << 30) | ((long) (iZzh2 << 15)) | ((long) this.zzc.zzh(15));
            this.zzc.zzf(1);
            if (!this.zzf && this.zze) {
                this.zzc.zzf(4);
                int iZzh3 = this.zzc.zzh(3);
                this.zzc.zzf(1);
                int iZzh4 = this.zzc.zzh(15);
                this.zzc.zzf(1);
                int iZzh5 = this.zzc.zzh(15);
                this.zzc.zzf(1);
                this.zzb.zze((((long) iZzh3) << 30) | ((long) (iZzh4 << 15)) | ((long) iZzh5));
                this.zzf = true;
            }
            jZze = this.zzb.zze(jZzh);
        } else {
            jZze = 0;
        }
        this.zza.zzc(jZze, 4);
        this.zza.zzd(zzahdVar);
        this.zza.zze();
    }
}
