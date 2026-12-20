package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzwm implements zzwl {
    private final zzpu zza;
    private final zzqq zzb;
    private final zzwo zzc;
    private final zzjq zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzwm(zzpu zzpuVar, zzqq zzqqVar, zzwo zzwoVar, String str, int i) throws zzkr {
        this.zza = zzpuVar;
        this.zzb = zzqqVar;
        this.zzc = zzwoVar;
        int i2 = (zzwoVar.zzb * zzwoVar.zze) / 8;
        int i3 = zzwoVar.zzd;
        if (i3 != i2) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i3);
            throw new zzkr(sb.toString());
        }
        int i4 = zzwoVar.zzc * i2;
        int i5 = i4 * 8;
        this.zze = Math.max(i2, i4 / 10);
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(str);
        zzjpVar.zzf(i5);
        zzjpVar.zzg(i5);
        zzjpVar.zzk(this.zze);
        zzjpVar.zzw(zzwoVar.zzb);
        zzjpVar.zzx(zzwoVar.zzc);
        zzjpVar.zzy(i);
        this.zzd = zzjpVar.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final void zza(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final void zzb(int i, long j) {
        this.zza.zzbk(new zzwr(this.zzc, 1, i, j));
        this.zzb.zza(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final boolean zzc(zzps zzpsVar, long j) throws IOException {
        long j2;
        int i;
        int i2;
        long j3 = j;
        while (j3 > 0 && (i = this.zzg) < (i2 = this.zze)) {
            int iZza = zzqo.zza(this.zzb, zzpsVar, (int) Math.min(i2 - i, j3), true);
            if (iZza == -1) {
                j3 = 0;
            } else {
                this.zzg += iZza;
                j3 -= (long) iZza;
            }
        }
        zzwo zzwoVar = this.zzc;
        int i3 = zzwoVar.zzd;
        int i4 = this.zzg / i3;
        if (i4 > 0) {
            long j4 = this.zzf;
            long jZzG = zzaht.zzG(this.zzh, 1000000L, zzwoVar.zzc);
            int i5 = i4 * i3;
            int i6 = this.zzg - i5;
            this.zzb.zzd(j4 + jZzG, 1, i5, i6, null);
            this.zzh += (long) i4;
            this.zzg = i6;
            j2 = 0;
        } else {
            j2 = 0;
        }
        return j3 <= j2;
    }
}
