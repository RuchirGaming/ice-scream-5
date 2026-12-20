package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zznw {
    public int zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public final boolean zza(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!zznx.zzl(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.zza = i2;
        this.zzb = zznx.zza[3 - i3];
        int i6 = zznx.zzb[i5];
        this.zzd = i6;
        if (i2 == 2) {
            this.zzd = i6 / 2;
        } else if (i2 == 0) {
            this.zzd = i6 / 4;
        }
        int i7 = (i >>> 9) & 1;
        this.zzg = zznx.zzm(i2, i3);
        if (i3 == 3) {
            int i8 = i2 == 3 ? zznx.zzc[i4 - 1] : zznx.zzd[i4 - 1];
            this.zzf = i8;
            this.zzc = (((i8 * 12) / this.zzd) + i7) * 4;
        } else {
            if (i2 == 3) {
                int i9 = i3 == 2 ? zznx.zze[i4 - 1] : zznx.zzf[i4 - 1];
                this.zzf = i9;
                this.zzc = ((i9 * 144) / this.zzd) + i7;
            } else {
                int i10 = zznx.zzg[i4 - 1];
                this.zzf = i10;
                this.zzc = (((i3 == 1 ? 72 : 144) * i10) / this.zzd) + i7;
            }
        }
        this.zze = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
