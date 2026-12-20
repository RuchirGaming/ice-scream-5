package com.google.android.gms.internal.ads;

import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzup implements zzut {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;
    private final zzahc zzc = new zzahc(new byte[7], 7);
    private final zzahd zzd = new zzahd(Arrays.copyOf(zza, 10));
    private final String zze;
    private String zzf;
    private zzqq zzg;
    private zzqq zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private long zzr;
    private int zzs;
    private long zzt;
    private zzqq zzu;
    private long zzv;

    public zzup(boolean z, String str) {
        zzi();
        this.zzn = -1;
        this.zzo = -1;
        this.zzr = C.TIME_UNSET;
        this.zzb = z;
        this.zze = str;
    }

    public static boolean zzf(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzm = false;
        zzi();
    }

    private final boolean zzh(zzahd zzahdVar, byte[] bArr, int i) {
        int iMin = Math.min(zzahdVar.zzd(), i - this.zzj);
        zzahdVar.zzm(bArr, this.zzj, iMin);
        int i2 = this.zzj + iMin;
        this.zzj = i2;
        return i2 == i;
    }

    private final void zzi() {
        this.zzi = 0;
        this.zzj = 0;
        this.zzk = 256;
    }

    private final void zzj(zzqq zzqqVar, long j, int i, int i2) {
        this.zzi = 4;
        this.zzj = i;
        this.zzu = zzqqVar;
        this.zzv = j;
        this.zzs = i2;
    }

    private final void zzk() {
        this.zzi = 3;
        this.zzj = 0;
    }

    private static final boolean zzl(byte b, byte b2) {
        return zzf((b2 & 255) | MotionEventCompat.ACTION_POINTER_INDEX_MASK);
    }

    private static final boolean zzm(zzahd zzahdVar, byte[] bArr, int i) {
        if (zzahdVar.zzd() < i) {
            return false;
        }
        zzahdVar.zzm(bArr, 0, i);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzf = zzwfVar.zzc();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 1);
        this.zzg = zzqqVarZzbi;
        this.zzu = zzqqVarZzbi;
        if (!this.zzb) {
            this.zzh = new zzpq();
            return;
        }
        zzwfVar.zza();
        zzqq zzqqVarZzbi2 = zzpuVar.zzbi(zzwfVar.zzb(), 5);
        this.zzh = zzqqVarZzbi2;
        zzjp zzjpVar = new zzjp();
        zzjpVar.zza(zzwfVar.zzc());
        zzjpVar.zzj(MimeTypes.APPLICATION_ID3);
        zzqqVarZzbi2.zza(zzjpVar.zzD());
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzt = j;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0275  */
    /* JADX WARN: Code duplicated, block: B:106:0x0279  */
    /* JADX WARN: Code duplicated, block: B:108:0x027d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0281  */
    /* JADX WARN: Code duplicated, block: B:112:0x0285  */
    /* JADX WARN: Code duplicated, block: B:113:0x028d  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:143:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0202  */
    /* JADX WARN: Code duplicated, block: B:72:0x0211  */
    /* JADX WARN: Code duplicated, block: B:74:0x021c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0220  */
    /* JADX WARN: Code duplicated, block: B:83:0x0234  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) throws zzkr {
        int i;
        int i2;
        int i3;
        int iZzh;
        byte[] bArrZzi;
        int iZze;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        if (this.zzg == null) {
            throw null;
        }
        int i8 = zzaht.zza;
        while (zzahdVar.zzd() > 0) {
            int i9 = this.zzi;
            int i10 = 13;
            int i11 = 2;
            if (i9 == 0) {
                byte[] bArrZzi2 = zzahdVar.zzi();
                int iZzg = zzahdVar.zzg();
                int iZze2 = zzahdVar.zze();
                while (true) {
                    if (iZzg < iZze2) {
                        int i12 = iZzg + 1;
                        int i13 = bArrZzi2[iZzg] & 255;
                        if (this.zzk == 512 && zzl((byte) -1, (byte) i13)) {
                            if (!this.zzm) {
                                int i14 = i12 - 2;
                                zzahdVar.zzh(i14 + 1);
                                if (zzm(zzahdVar, this.zzc.zza, 1)) {
                                    this.zzc.zzd(4);
                                    int iZzh2 = this.zzc.zzh(1);
                                    int i15 = this.zzn;
                                    if (i15 == -1 || iZzh2 == i15) {
                                        if (this.zzo == -1) {
                                            if (zzm(zzahdVar, this.zzc.zza, 4)) {
                                                this.zzc.zzd(14);
                                                iZzh = this.zzc.zzh(i10);
                                                if (iZzh >= 7) {
                                                    bArrZzi = zzahdVar.zzi();
                                                    iZze = zzahdVar.zze();
                                                    i4 = i14 + iZzh;
                                                    if (i4 >= iZze) {
                                                        b = bArrZzi[i4];
                                                        if (b == -1) {
                                                            i7 = i4 + 1;
                                                            if (i7 != iZze || (zzl((byte) -1, bArrZzi[i7]) && ((bArrZzi[i7] & 8) >> 3) == iZzh2)) {
                                                            }
                                                        } else if (b == 73 || ((i5 = i4 + 1) != iZze && (bArrZzi[i5] != 68 || ((i6 = i4 + 2) != iZze && bArrZzi[i6] != 51)))) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (zzm(zzahdVar, this.zzc.zza, 1)) {
                                            this.zzc.zzd(i11);
                                            if (this.zzc.zzh(4) == this.zzo) {
                                                zzahdVar.zzh(i14 + 2);
                                                if (zzm(zzahdVar, this.zzc.zza, 4)) {
                                                    this.zzc.zzd(14);
                                                    iZzh = this.zzc.zzh(i10);
                                                    if (iZzh >= 7) {
                                                        bArrZzi = zzahdVar.zzi();
                                                        iZze = zzahdVar.zze();
                                                        i4 = i14 + iZzh;
                                                        if (i4 >= iZze) {
                                                            b = bArrZzi[i4];
                                                            if (b == -1) {
                                                                i7 = i4 + 1;
                                                                if (i7 != iZze) {
                                                                }
                                                            } else if (b == 73) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i = this.zzk;
                                i2 = i | i13;
                                if (i2 != 329) {
                                    i3 = 768;
                                } else if (i2 != 511) {
                                    if (i2 != 836) {
                                        i3 = 1024;
                                    } else if (i2 != 1075) {
                                        this.zzi = 2;
                                        this.zzj = 3;
                                        this.zzs = 0;
                                        this.zzd.zzh(0);
                                        zzahdVar.zzh(i12);
                                    } else if (i != 256) {
                                        this.zzk = 256;
                                        iZzg = i12 - 1;
                                        i10 = 13;
                                    } else {
                                        iZzg = i12;
                                        i10 = 13;
                                    }
                                    i11 = 2;
                                } else {
                                    i3 = 512;
                                }
                                this.zzk = i3;
                                iZzg = i12;
                                i10 = 13;
                                i11 = 2;
                            }
                            this.zzp = (i13 & 8) >> 3;
                            this.zzl = 1 == ((i13 & 1) ^ 1);
                            if (this.zzm) {
                                zzk();
                            } else {
                                this.zzi = 1;
                                this.zzj = 0;
                            }
                            zzahdVar.zzh(i12);
                        } else {
                            i = this.zzk;
                            i2 = i | i13;
                            if (i2 != 329) {
                                i3 = 768;
                            } else if (i2 != 511) {
                                if (i2 != 836) {
                                    i3 = 1024;
                                } else if (i2 != 1075) {
                                    this.zzi = 2;
                                    this.zzj = 3;
                                    this.zzs = 0;
                                    this.zzd.zzh(0);
                                    zzahdVar.zzh(i12);
                                } else if (i != 256) {
                                    this.zzk = 256;
                                    iZzg = i12 - 1;
                                    i10 = 13;
                                } else {
                                    iZzg = i12;
                                    i10 = 13;
                                }
                                i11 = 2;
                            } else {
                                i3 = 512;
                            }
                            this.zzk = i3;
                            iZzg = i12;
                            i10 = 13;
                            i11 = 2;
                        }
                    } else {
                        zzahdVar.zzh(iZzg);
                    }
                }
            } else if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        int iMin = Math.min(zzahdVar.zzd(), this.zzs - this.zzj);
                        this.zzu.zzf(zzahdVar, iMin);
                        int i16 = this.zzj + iMin;
                        this.zzj = i16;
                        int i17 = this.zzs;
                        if (i16 == i17) {
                            this.zzu.zzd(this.zzt, 1, i17, 0, null);
                            this.zzt += this.zzv;
                            zzi();
                        }
                    } else {
                        if (zzh(zzahdVar, this.zzc.zza, true != this.zzl ? 5 : 7)) {
                            this.zzc.zzd(0);
                            if (this.zzq) {
                                this.zzc.zzf(10);
                            } else {
                                int iZzh3 = this.zzc.zzh(2) + 1;
                                if (iZzh3 != 2) {
                                    StringBuilder sb = new StringBuilder(61);
                                    sb.append("Detected audio object type: ");
                                    sb.append(iZzh3);
                                    sb.append(", but assuming AAC LC.");
                                    Log.w("AdtsReader", sb.toString());
                                }
                                this.zzc.zzf(5);
                                int iZzh4 = this.zzc.zzh(3);
                                int i18 = this.zzo;
                                int i19 = zzlu.zza;
                                byte[] bArr = {(byte) (((i18 >> 1) & 7) | 16), (byte) (((iZzh4 << 3) & 120) | ((i18 << 7) & 128))};
                                zzlt zzltVarZza = zzlu.zza(bArr);
                                zzjp zzjpVar = new zzjp();
                                zzjpVar.zza(this.zzf);
                                zzjpVar.zzj(MimeTypes.AUDIO_AAC);
                                zzjpVar.zzh(zzltVarZza.zzc);
                                zzjpVar.zzw(zzltVarZza.zzb);
                                zzjpVar.zzx(zzltVarZza.zza);
                                zzjpVar.zzl(Collections.singletonList(bArr));
                                zzjpVar.zzd(this.zze);
                                zzjq zzjqVarZzD = zzjpVar.zzD();
                                this.zzr = 1024000000 / ((long) zzjqVarZzD.zzz);
                                this.zzg.zza(zzjqVarZzD);
                                this.zzq = true;
                            }
                            this.zzc.zzf(4);
                            int iZzh5 = this.zzc.zzh(13) - 7;
                            if (this.zzl) {
                                iZzh5 -= 2;
                            }
                            zzj(this.zzg, this.zzr, 0, iZzh5);
                        }
                    }
                } else if (zzh(zzahdVar, this.zzd.zzi(), 10)) {
                    this.zzh.zzf(this.zzd, 10);
                    this.zzd.zzh(6);
                    zzj(this.zzh, 0L, 10, 10 + this.zzd.zzA());
                }
            } else if (zzahdVar.zzd() != 0) {
                this.zzc.zza[0] = zzahdVar.zzi()[zzahdVar.zzg()];
                this.zzc.zzd(2);
                int iZzh6 = this.zzc.zzh(4);
                int i20 = this.zzo;
                if (i20 == -1 || iZzh6 == i20) {
                    if (!this.zzm) {
                        this.zzm = true;
                        this.zzn = this.zzp;
                        this.zzo = iZzh6;
                    }
                    zzk();
                } else {
                    zzg();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }
}
