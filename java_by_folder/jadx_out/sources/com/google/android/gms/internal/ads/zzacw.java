package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzacw implements Comparable<zzacw> {
    public final boolean zza;
    private final String zzb;
    private final zzacz zzc;
    private final boolean zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final boolean zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;

    public zzacw(zzjq zzjqVar, zzacz zzaczVar, int i) {
        int i2;
        int iZzf;
        int i3;
        int iZzf2;
        this.zzc = zzaczVar;
        this.zzb = zzadf.zze(zzjqVar.zzc);
        this.zzd = zzadf.zzd(i, false);
        int i4 = 0;
        while (true) {
            i2 = Integer.MAX_VALUE;
            if (i4 >= zzaczVar.zzE.size()) {
                i4 = Integer.MAX_VALUE;
                iZzf = 0;
                break;
            } else {
                iZzf = zzadf.zzf(zzjqVar, zzaczVar.zzE.get(i4), false);
                if (iZzf > 0) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.zzf = i4;
        this.zze = iZzf;
        this.zzg = Integer.bitCount(zzjqVar.zze & zzaczVar.zzF);
        boolean z = true;
        this.zzj = 1 == (zzjqVar.zzd & 1);
        this.zzk = zzjqVar.zzy;
        this.zzl = zzjqVar.zzz;
        this.zzm = zzjqVar.zzh;
        int i5 = zzjqVar.zzh;
        if ((i5 != -1 && i5 > zzaczVar.zzr) || ((i3 = zzjqVar.zzy) != -1 && i3 > zzaczVar.zzq)) {
            z = false;
        }
        this.zza = z;
        String[] strArrZzV = zzaht.zzV();
        int i6 = 0;
        while (true) {
            if (i6 >= strArrZzV.length) {
                i6 = Integer.MAX_VALUE;
                iZzf2 = 0;
                break;
            } else {
                iZzf2 = zzadf.zzf(zzjqVar, strArrZzV[i6], false);
                if (iZzf2 > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.zzh = i6;
        this.zzi = iZzf2;
        for (int i7 = 0; i7 < zzaczVar.zzw.size(); i7++) {
            String str = zzjqVar.zzl;
            if (str != null && str.equals(zzaczVar.zzw.get(i7))) {
                i2 = i7;
                break;
            }
        }
        this.zzn = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzacw zzacwVar) {
        zzfil zzfilVarZza = (this.zza && this.zzd) ? zzadf.zzc : zzadf.zzc.zza();
        zzfgo zzfgoVarZza = zzfgo.zzg().zzd(this.zzd, zzacwVar.zzd).zza(Integer.valueOf(this.zzf), Integer.valueOf(zzacwVar.zzf), zzfil.zzb().zza()).zzb(this.zze, zzacwVar.zze).zzb(this.zzg, zzacwVar.zzg).zzd(this.zza, zzacwVar.zza).zza(Integer.valueOf(this.zzn), Integer.valueOf(zzacwVar.zzn), zzfil.zzb().zza()).zza(Integer.valueOf(this.zzm), Integer.valueOf(zzacwVar.zzm), this.zzc.zzx ? zzadf.zzc.zza() : zzadf.zzd).zzd(this.zzj, zzacwVar.zzj).zza(Integer.valueOf(this.zzh), Integer.valueOf(zzacwVar.zzh), zzfil.zzb().zza()).zzb(this.zzi, zzacwVar.zzi).zza(Integer.valueOf(this.zzk), Integer.valueOf(zzacwVar.zzk), zzfilVarZza).zza(Integer.valueOf(this.zzl), Integer.valueOf(zzacwVar.zzl), zzfilVarZza);
        Integer numValueOf = Integer.valueOf(this.zzm);
        Integer numValueOf2 = Integer.valueOf(zzacwVar.zzm);
        if (!zzaht.zzc(this.zzb, zzacwVar.zzb)) {
            zzfilVarZza = zzadf.zzd;
        }
        return zzfgoVarZza.zza(numValueOf, numValueOf2, zzfilVarZza).zze();
    }
}
