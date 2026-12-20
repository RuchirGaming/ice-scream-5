package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzanj {
    public zzamx zza;
    public long zzb;
    public long zzc;
    public int zzd;
    public int zze;
    public long[] zzf;
    public int[] zzg;
    public int[] zzh;
    public int[] zzi;
    public long[] zzj;
    public boolean[] zzk;
    public boolean zzl;
    public boolean[] zzm;
    public zzani zzn;
    public int zzo;
    public zzarc zzp;
    public boolean zzq;
    public long zzr;

    zzanj() {
    }

    public final void zza(int i) {
        zzarc zzarcVar = this.zzp;
        if (zzarcVar == null || zzarcVar.zze() < i) {
            this.zzp = new zzarc(i);
        }
        this.zzo = i;
        this.zzl = true;
        this.zzq = true;
    }
}
