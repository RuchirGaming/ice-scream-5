package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzur implements zzut {
    private final String zzb;
    private String zzc;
    private zzqq zzd;
    private int zzf;
    private int zzg;
    private long zzh;
    private zzjq zzi;
    private int zzj;
    private long zzk;
    private final zzahd zza = new zzahd(new byte[18]);
    private int zze = 0;

    public zzur(String str) {
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzc = zzwfVar.zzc();
        this.zzd = zzpuVar.zzbi(zzwfVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzk = j;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        int i;
        byte b;
        boolean z;
        int i2;
        byte b2;
        int i3;
        byte b3;
        int i4;
        byte b4;
        int i5;
        zzafs.zzf(this.zzd);
        while (zzahdVar.zzd() > 0) {
            int i6 = this.zze;
            if (i6 == 0) {
                while (zzahdVar.zzd() > 0) {
                    int i7 = this.zzg << 8;
                    this.zzg = i7;
                    int iZzn = i7 | zzahdVar.zzn();
                    this.zzg = iZzn;
                    int i8 = zznr.zza;
                    if (iZzn == 2147385345 || iZzn == -25230976 || iZzn == 536864768 || iZzn == -14745368) {
                        byte[] bArrZzi = this.zza.zzi();
                        int i9 = this.zzg;
                        bArrZzi[0] = (byte) ((i9 >> 24) & 255);
                        bArrZzi[1] = (byte) ((i9 >> 16) & 255);
                        bArrZzi[2] = (byte) ((i9 >> 8) & 255);
                        bArrZzi[3] = (byte) (i9 & 255);
                        this.zzf = 4;
                        this.zzg = 0;
                        this.zze = 1;
                        break;
                    }
                }
            } else if (i6 != 1) {
                int iMin = Math.min(zzahdVar.zzd(), this.zzj - this.zzf);
                zzqo.zzb(this.zzd, zzahdVar, iMin);
                int i10 = this.zzf + iMin;
                this.zzf = i10;
                int i11 = this.zzj;
                if (i10 == i11) {
                    this.zzd.zzd(this.zzk, 1, i11, 0, null);
                    this.zzk += this.zzh;
                    this.zze = 0;
                }
            } else {
                byte[] bArrZzi2 = this.zza.zzi();
                int iMin2 = Math.min(zzahdVar.zzd(), 18 - this.zzf);
                zzahdVar.zzm(bArrZzi2, this.zzf, iMin2);
                int i12 = this.zzf + iMin2;
                this.zzf = i12;
                if (i12 == 18) {
                    byte[] bArrZzi3 = this.zza.zzi();
                    if (this.zzi == null) {
                        zzjq zzjqVarZza = zznr.zza(bArrZzi3, this.zzc, this.zzb, null);
                        this.zzi = zzjqVarZza;
                        this.zzd.zza(zzjqVarZza);
                    }
                    int i13 = zznr.zza;
                    byte b5 = bArrZzi3[0];
                    if (b5 != -2) {
                        if (b5 == -1) {
                            i5 = ((bArrZzi3[7] & 3) << 12) | ((bArrZzi3[6] & 255) << 4) | ((bArrZzi3[9] & 60) >> 2);
                        } else if (b5 != 31) {
                            i = ((bArrZzi3[5] & 3) << 12) | ((bArrZzi3[6] & 255) << 4);
                            b = bArrZzi3[7];
                        } else {
                            i5 = ((bArrZzi3[8] & 60) >> 2) | ((3 & bArrZzi3[6]) << 12) | ((bArrZzi3[7] & 255) << 4);
                        }
                        i2 = i5 + 1;
                        z = true;
                        if (z) {
                            i2 = (i2 * 16) / 14;
                        }
                        this.zzj = i2;
                        b2 = bArrZzi3[0];
                        if (b2 != -2) {
                            if (b2 != -1) {
                                i3 = (bArrZzi3[4] & 7) << 4;
                                b4 = bArrZzi3[7];
                            } else if (b2 != 31) {
                                i3 = (bArrZzi3[4] & 1) << 6;
                                b3 = bArrZzi3[5];
                            } else {
                                i3 = (bArrZzi3[5] & 7) << 4;
                                b4 = bArrZzi3[6];
                            }
                            i4 = b4 & 60;
                            this.zzh = (int) ((((long) ((((i4 >> 2) | i3) + 1) * 32)) * 1000000) / ((long) this.zzi.zzz));
                            this.zza.zzh(0);
                            zzqo.zzb(this.zzd, this.zza, 18);
                            this.zze = 2;
                        } else {
                            i3 = (bArrZzi3[5] & 1) << 6;
                            b3 = bArrZzi3[4];
                        }
                        i4 = b3 & 252;
                        this.zzh = (int) ((((long) ((((i4 >> 2) | i3) + 1) * 32)) * 1000000) / ((long) this.zzi.zzz));
                        this.zza.zzh(0);
                        zzqo.zzb(this.zzd, this.zza, 18);
                        this.zze = 2;
                    } else {
                        i = ((bArrZzi3[4] & 3) << 12) | ((bArrZzi3[7] & 255) << 4);
                        b = bArrZzi3[6];
                    }
                    i2 = (i | ((b & 240) >> 4)) + 1;
                    z = false;
                    if (z) {
                        i2 = (i2 * 16) / 14;
                    }
                    this.zzj = i2;
                    b2 = bArrZzi3[0];
                    if (b2 != -2) {
                        if (b2 != -1) {
                            i3 = (bArrZzi3[4] & 7) << 4;
                            b4 = bArrZzi3[7];
                        } else if (b2 != 31) {
                            i3 = (bArrZzi3[4] & 1) << 6;
                            b3 = bArrZzi3[5];
                        } else {
                            i3 = (bArrZzi3[5] & 7) << 4;
                            b4 = bArrZzi3[6];
                        }
                        i4 = b4 & 60;
                        this.zzh = (int) ((((long) ((((i4 >> 2) | i3) + 1) * 32)) * 1000000) / ((long) this.zzi.zzz));
                        this.zza.zzh(0);
                        zzqo.zzb(this.zzd, this.zza, 18);
                        this.zze = 2;
                    } else {
                        i3 = (bArrZzi3[5] & 1) << 6;
                        b3 = bArrZzi3[4];
                    }
                    i4 = b3 & 252;
                    this.zzh = (int) ((((long) ((((i4 >> 2) | i3) + 1) * 32)) * 1000000) / ((long) this.zzi.zzz));
                    this.zza.zzh(0);
                    zzqo.zzb(this.zzd, this.zza, 18);
                    this.zze = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }
}
