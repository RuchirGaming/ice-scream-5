package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzadd implements Comparable<zzadd> {
    public final boolean zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final boolean zzi;

    public zzadd(zzjq zzjqVar, zzacz zzaczVar, int i, String str) {
        int iZzf;
        boolean z = false;
        this.zzb = zzadf.zzd(i, false);
        int i2 = zzjqVar.zzd & (zzaczVar.zzJ ^ (-1));
        this.zzc = 1 == (i2 & 1);
        this.zzd = (i2 & 2) != 0;
        zzfgz<String> zzfgzVarZzj = zzaczVar.zzG.isEmpty() ? zzfgz.zzj("") : zzaczVar.zzG;
        int i3 = 0;
        while (true) {
            if (i3 >= zzfgzVarZzj.size()) {
                i3 = Integer.MAX_VALUE;
                iZzf = 0;
                break;
            } else {
                iZzf = zzadf.zzf(zzjqVar, zzfgzVarZzj.get(i3), zzaczVar.zzI);
                if (iZzf > 0) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.zze = i3;
        this.zzf = iZzf;
        this.zzg = Integer.bitCount(zzjqVar.zze & zzaczVar.zzH);
        this.zzi = (zzjqVar.zze & 1088) != 0;
        this.zzh = zzadf.zzf(zzjqVar, str, zzadf.zze(str) == null);
        if (this.zzf > 0 || ((zzaczVar.zzG.isEmpty() && this.zzg > 0) || this.zzc || (this.zzd && this.zzh > 0))) {
            z = true;
        }
        this.zza = z;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzadd zzaddVar) {
        zzfgo zzfgoVarZzb = zzfgo.zzg().zzd(this.zzb, zzaddVar.zzb).zza(Integer.valueOf(this.zze), Integer.valueOf(zzaddVar.zze), zzfil.zzb().zza()).zzb(this.zzf, zzaddVar.zzf).zzb(this.zzg, zzaddVar.zzg).zzd(this.zzc, zzaddVar.zzc).zza(Boolean.valueOf(this.zzd), Boolean.valueOf(zzaddVar.zzd), this.zzf == 0 ? zzfil.zzb() : zzfil.zzb().zza()).zzb(this.zzh, zzaddVar.zzh);
        if (this.zzg == 0) {
            zzfgoVarZzb = zzfgoVarZzb.zzc(this.zzi, zzaddVar.zzi);
        }
        return zzfgoVarZzb.zze();
    }
}
