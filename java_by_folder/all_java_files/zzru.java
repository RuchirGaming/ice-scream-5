package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzru {
    private final byte[] zza = new byte[8];
    private final ArrayDeque<zzrt> zzb = new ArrayDeque<>();
    private final zzsd zzc = new zzsd();
    private zzrv zzd;
    private int zze;
    private int zzf;
    private long zzg;

    private final long zzd(zzps zzpsVar, int i) throws IOException {
        ((zzpo) zzpsVar).zzb(this.zza, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.zza[i2] & 255));
        }
        return j;
    }

    public final void zza(zzrv zzrvVar) {
        this.zzd = zzrvVar;
    }

    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zza();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127 A[LOOP:2: B:57:0x011f->B:60:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7 A[LOOP:0: B:3:0x0005->B:74:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0129 A[EDGE_INSN: B:83:0x0129->B:61:0x0129 BREAK  A[LOOP:2: B:57:0x011f->B:60:0x0127], SYNTHETIC] */
    public final boolean zzc(zzps zzpsVar) throws IOException {
        int iZzn;
        long j;
        long j2;
        int i;
        byte[] bArr;
        String str;
        int i2;
        long j3;
        int i3;
        long jZzd;
        double dLongBitsToDouble;
        zzpo zzpoVar;
        int iZzd;
        int iZze;
        zzafs.zzf(this.zzd);
        while (true) {
            zzrt zzrtVarPeek = this.zzb.peek();
            if (zzrtVarPeek != null && zzpsVar.zzn() >= zzrtVarPeek.zzb) {
                ((zzry) this.zzd).zza.zzb(this.zzb.pop().zza);
                return true;
            }
            int i4 = this.zze;
            if (i4 == 0) {
                long jZzb = this.zzc.zzb(zzpsVar, true, false, 4);
                if (jZzb == -2) {
                    zzpsVar.zzl();
                    while (true) {
                        zzpoVar = (zzpo) zzpsVar;
                        zzpoVar.zzh(this.zza, 0, 4, false);
                        iZzd = zzsd.zzd(this.zza[0]);
                        if (iZzd != -1 && iZzd <= 4) {
                            iZze = (int) zzsd.zze(this.zza, iZzd, false);
                            zzsb zzsbVar = ((zzry) this.zzd).zza;
                            if (zzsb.zzo(iZze)) {
                                break;
                            }
                        }
                        zzpoVar.zze(1, false);
                    }
                    zzpoVar.zze(iZzd, false);
                    jZzb = iZze;
                }
                if (jZzb == -1) {
                    return false;
                }
                this.zzf = (int) jZzb;
                this.zze = 1;
            } else {
                if (i4 == 1) {
                }
                zzrv zzrvVar = this.zzd;
                int i5 = this.zzf;
                zzsb zzsbVar2 = ((zzry) zzrvVar).zza;
                iZzn = zzsb.zzn(i5);
                if (iZzn != 0) {
                    if (iZzn != 1) {
                        long jZzn = zzpsVar.zzn();
                        this.zzb.push(new zzrt(this.zzf, this.zzg + jZzn, null));
                        ((zzry) this.zzd).zza.zza(this.zzf, jZzn, this.zzg);
                        this.zze = 0;
                        return true;
                    }
                    if (iZzn != 2) {
                        j = this.zzg;
                        if (j <= 8) {
                            StringBuilder sb = new StringBuilder(42);
                            sb.append("Invalid integer size: ");
                            sb.append(j);
                            throw new zzkr(sb.toString());
                        }
                        ((zzry) this.zzd).zza.zzc(this.zzf, zzd(zzpsVar, (int) j));
                        this.zze = 0;
                        return true;
                    }
                    if (iZzn == 3) {
                        j2 = this.zzg;
                        if (j2 <= 2147483647L) {
                            StringBuilder sb2 = new StringBuilder(41);
                            sb2.append("String element size: ");
                            sb2.append(j2);
                            throw new zzkr(sb2.toString());
                        }
                        zzrv zzrvVar2 = this.zzd;
                        int i6 = this.zzf;
                        i = (int) j2;
                        if (i == 0) {
                            str = "";
                        } else {
                            bArr = new byte[i];
                            ((zzpo) zzpsVar).zzb(bArr, 0, i, false);
                            while (i > 0) {
                                i2 = i - 1;
                                if (bArr[i2] == 0) {
                                    break;
                                }
                                i = i2;
                            }
                            str = new String(bArr, 0, i);
                        }
                        ((zzry) zzrvVar2).zza.zzi(i6, str);
                        this.zze = 0;
                        return true;
                    }
                    if (iZzn != 4) {
                        ((zzry) this.zzd).zza.zzj(this.zzf, (int) this.zzg, zzpsVar);
                        this.zze = 0;
                        return true;
                    }
                    j3 = this.zzg;
                    if (j3 == 4 && j3 != 8) {
                        StringBuilder sb3 = new StringBuilder(40);
                        sb3.append("Invalid float size: ");
                        sb3.append(j3);
                        throw new zzkr(sb3.toString());
                    }
                    zzrv zzrvVar3 = this.zzd;
                    int i7 = this.zzf;
                    i3 = (int) j3;
                    jZzd = zzd(zzpsVar, i3);
                    if (i3 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    ((zzry) zzrvVar3).zza.zzh(i7, dLongBitsToDouble);
                    this.zze = 0;
                    return true;
                }
                ((zzpo) zzpsVar).zze((int) this.zzg, false);
                this.zze = 0;
            }
            this.zzg = this.zzc.zzb(zzpsVar, false, true, 8);
            this.zze = 2;
            zzrv zzrvVar4 = this.zzd;
            int i8 = this.zzf;
            zzsb zzsbVar3 = ((zzry) zzrvVar4).zza;
            iZzn = zzsb.zzn(i8);
            if (iZzn != 0) {
                if (iZzn != 1) {
                    long jZzn2 = zzpsVar.zzn();
                    this.zzb.push(new zzrt(this.zzf, this.zzg + jZzn2, null));
                    ((zzry) this.zzd).zza.zza(this.zzf, jZzn2, this.zzg);
                    this.zze = 0;
                    return true;
                }
                if (iZzn != 2) {
                    j = this.zzg;
                    if (j <= 8) {
                        StringBuilder sb4 = new StringBuilder(42);
                        sb4.append("Invalid integer size: ");
                        sb4.append(j);
                        throw new zzkr(sb4.toString());
                    }
                    ((zzry) this.zzd).zza.zzc(this.zzf, zzd(zzpsVar, (int) j));
                    this.zze = 0;
                    return true;
                }
                if (iZzn == 3) {
                    if (iZzn != 4) {
                        ((zzry) this.zzd).zza.zzj(this.zzf, (int) this.zzg, zzpsVar);
                        this.zze = 0;
                        return true;
                    }
                    j3 = this.zzg;
                    if (j3 == 4) {
                    }
                    zzrv zzrvVar5 = this.zzd;
                    int i9 = this.zzf;
                    i3 = (int) j3;
                    jZzd = zzd(zzpsVar, i3);
                    if (i3 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    ((zzry) zzrvVar5).zza.zzh(i9, dLongBitsToDouble);
                    this.zze = 0;
                    return true;
                }
                j2 = this.zzg;
                if (j2 <= 2147483647L) {
                    StringBuilder sb5 = new StringBuilder(41);
                    sb5.append("String element size: ");
                    sb5.append(j2);
                    throw new zzkr(sb5.toString());
                }
                zzrv zzrvVar6 = this.zzd;
                int i10 = this.zzf;
                i = (int) j2;
                if (i == 0) {
                    str = "";
                } else {
                    bArr = new byte[i];
                    ((zzpo) zzpsVar).zzb(bArr, 0, i, false);
                    while (i > 0) {
                        i2 = i - 1;
                        if (bArr[i2] == 0) {
                            break;
                            break;
                        }
                        i = i2;
                    }
                    str = new String(bArr, 0, i);
                }
                ((zzry) zzrvVar6).zza.zzi(i10, str);
                this.zze = 0;
                return true;
            }
            ((zzpo) zzpsVar).zze((int) this.zzg, false);
            this.zze = 0;
        }
    }
}
