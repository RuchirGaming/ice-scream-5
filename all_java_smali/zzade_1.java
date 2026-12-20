package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzade implements Comparable<zzade> {
    public final boolean zza;
    private final zzacz zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:41:0x005e  */
    public zzade(zzjq zzjqVar, zzacz zzaczVar, int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        this.zzb = zzaczVar;
        boolean z3 = true;
        int i8 = 0;
        if (!z || (((i5 = zzjqVar.zzq) != -1 && i5 > zzaczVar.zzb) || ((i6 = zzjqVar.zzr) != -1 && i6 > zzaczVar.zzc))) {
            z2 = false;
        } else {
            float f = zzjqVar.zzs;
            if ((f == -1.0f || f <= zzaczVar.zzd) && ((i7 = zzjqVar.zzh) == -1 || i7 <= zzaczVar.zze)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.zza = z2;
        if (!z || (((i2 = zzjqVar.zzq) != -1 && i2 < zzaczVar.zzf) || ((i3 = zzjqVar.zzr) != -1 && i3 < zzaczVar.zzg))) {
            z3 = false;
        } else {
            float f2 = zzjqVar.zzs;
            if ((f2 != -1.0f && f2 < zzaczVar.zzh) || ((i4 = zzjqVar.zzh) != -1 && i4 < zzaczVar.zzi)) {
                z3 = false;
            }
        }
        this.zzc = z3;
        this.zzd = zzadf.zzd(i, false);
        this.zze = zzjqVar.zzh;
        this.zzf = zzjqVar.zzc();
        while (i8 < zzaczVar.zzp.size()) {
            String str = zzjqVar.zzl;
            if (str != null && str.equals(zzaczVar.zzp.get(i8))) {
                this.zzg = i8;
            }
            i8++;
        }
        i8 = Integer.MAX_VALUE;
        this.zzg = i8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzade zzadeVar) {
        zzfil zzfilVarZza = (this.zza && this.zzd) ? zzadf.zzc : zzadf.zzc.zza();
        return zzfgo.zzg().zzd(this.zzd, zzadeVar.zzd).zzd(this.zza, zzadeVar.zza).zzd(this.zzc, zzadeVar.zzc).zza(Integer.valueOf(this.zzg), Integer.valueOf(zzadeVar.zzg), zzfil.zzb().zza()).zza(Integer.valueOf(this.zze), Integer.valueOf(zzadeVar.zze), this.zzb.zzx ? zzadf.zzc.zza() : zzadf.zzd).zza(Integer.valueOf(this.zzf), Integer.valueOf(zzadeVar.zzf), zzfilVarZza).zza(Integer.valueOf(this.zze), Integer.valueOf(zzadeVar.zze), zzfilVarZza).zze();
    }
}
