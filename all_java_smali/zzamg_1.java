package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Stack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzamg {
    private final byte[] zza = new byte[8];
    private final Stack<zzamf> zzb = new Stack<>();
    private final zzamm zzc = new zzamm();
    private int zzd;
    private int zze;
    private long zzf;
    private zzami zzg;

    zzamg() {
    }

    private final long zzd(zzalt zzaltVar, int i) throws InterruptedException, IOException {
        zzaltVar.zzb(this.zza, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.zza[i2] & 255));
        }
        return j;
    }

    public final void zza() {
        this.zzd = 0;
        this.zzb.clear();
        this.zzc.zza();
    }

    public final void zzb(zzami zzamiVar) {
        this.zzg = zzamiVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193 A[LOOP:0: B:7:0x000c->B:73:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00a5 A[SYNTHETIC] */
    public final boolean zzc(zzalt zzaltVar) throws InterruptedException, IOException {
        int iZzl;
        long j;
        long j2;
        int i;
        String str;
        long j3;
        int i2;
        long jZzd;
        double dLongBitsToDouble;
        int iZzc;
        int iZzd;
        zzaqu.zzd(this.zzg != null);
        while (true) {
            if (!this.zzb.isEmpty() && zzaltVar.zzh() >= this.zzb.peek().zzb) {
                this.zzg.zza.zzb(this.zzb.pop().zza);
                return true;
            }
            int i3 = this.zzd;
            if (i3 == 0) {
                long jZze = this.zzc.zze(zzaltVar, true, false, 4);
                if (jZze == -2) {
                    zzaltVar.zzg();
                    while (true) {
                        zzaltVar.zze(this.zza, 0, 4, false);
                        iZzc = zzamm.zzc(this.zza[0]);
                        if (iZzc != -1 && iZzc <= 4) {
                            iZzd = (int) zzamm.zzd(this.zza, iZzc, false);
                            zzamk zzamkVar = this.zzg.zza;
                            if (zzamk.zzm(iZzd)) {
                                break;
                            }
                        }
                        zzaltVar.zzd(1, false);
                    }
                    zzaltVar.zzd(iZzc, false);
                    jZze = iZzd;
                }
                if (jZze == -1) {
                    return false;
                }
                this.zze = (int) jZze;
                this.zzd = 1;
            } else {
                if (i3 == 1) {
                }
                zzami zzamiVar = this.zzg;
                int i4 = this.zze;
                zzamk zzamkVar2 = zzamiVar.zza;
                iZzl = zzamk.zzl(i4);
                if (iZzl != 0) {
                    if (iZzl != 1) {
                        long jZzh = zzaltVar.zzh();
                        this.zzb.add(new zzamf(this.zze, this.zzf + jZzh, null));
                        this.zzg.zza.zza(this.zze, jZzh, this.zzf);
                        this.zzd = 0;
                        return true;
                    }
                    if (iZzl != 2) {
                        j = this.zzf;
                        if (j <= 8) {
                            this.zzg.zza.zzc(this.zze, zzd(zzaltVar, (int) j));
                            this.zzd = 0;
                            return true;
                        }
                        StringBuilder sb = new StringBuilder(42);
                        sb.append("Invalid integer size: ");
                        sb.append(j);
                        throw new zzajw(sb.toString());
                    }
                    if (iZzl == 3) {
                        j2 = this.zzf;
                        if (j2 <= 2147483647L) {
                            StringBuilder sb2 = new StringBuilder(41);
                            sb2.append("String element size: ");
                            sb2.append(j2);
                            throw new zzajw(sb2.toString());
                        }
                        zzami zzamiVar2 = this.zzg;
                        int i5 = this.zze;
                        i = (int) j2;
                        if (i == 0) {
                            str = "";
                        } else {
                            byte[] bArr = new byte[i];
                            zzaltVar.zzb(bArr, 0, i, false);
                            str = new String(bArr);
                        }
                        zzamiVar2.zza.zzi(i5, str);
                        this.zzd = 0;
                        return true;
                    }
                    if (iZzl != 4) {
                        this.zzg.zza.zzk(this.zze, (int) this.zzf, zzaltVar);
                        this.zzd = 0;
                        return true;
                    }
                    j3 = this.zzf;
                    if (j3 == 4 && j3 != 8) {
                        StringBuilder sb3 = new StringBuilder(40);
                        sb3.append("Invalid float size: ");
                        sb3.append(j3);
                        throw new zzajw(sb3.toString());
                    }
                    zzami zzamiVar3 = this.zzg;
                    int i6 = this.zze;
                    i2 = (int) j3;
                    jZzd = zzd(zzaltVar, i2);
                    if (i2 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    zzamiVar3.zza.zzh(i6, dLongBitsToDouble);
                    this.zzd = 0;
                    return true;
                }
                zzaltVar.zzd((int) this.zzf, false);
                this.zzd = 0;
            }
            this.zzf = this.zzc.zze(zzaltVar, false, true, 8);
            this.zzd = 2;
            zzami zzamiVar4 = this.zzg;
            int i7 = this.zze;
            zzamk zzamkVar3 = zzamiVar4.zza;
            iZzl = zzamk.zzl(i7);
            if (iZzl != 0) {
                if (iZzl != 1) {
                    long jZzh2 = zzaltVar.zzh();
                    this.zzb.add(new zzamf(this.zze, this.zzf + jZzh2, null));
                    this.zzg.zza.zza(this.zze, jZzh2, this.zzf);
                    this.zzd = 0;
                    return true;
                }
                if (iZzl != 2) {
                    j = this.zzf;
                    if (j <= 8) {
                        this.zzg.zza.zzc(this.zze, zzd(zzaltVar, (int) j));
                        this.zzd = 0;
                        return true;
                    }
                    StringBuilder sb4 = new StringBuilder(42);
                    sb4.append("Invalid integer size: ");
                    sb4.append(j);
                    throw new zzajw(sb4.toString());
                }
                if (iZzl == 3) {
                    if (iZzl != 4) {
                        this.zzg.zza.zzk(this.zze, (int) this.zzf, zzaltVar);
                        this.zzd = 0;
                        return true;
                    }
                    j3 = this.zzf;
                    if (j3 == 4) {
                    }
                    zzami zzamiVar5 = this.zzg;
                    int i8 = this.zze;
                    i2 = (int) j3;
                    jZzd = zzd(zzaltVar, i2);
                    if (i2 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    zzamiVar5.zza.zzh(i8, dLongBitsToDouble);
                    this.zzd = 0;
                    return true;
                }
                j2 = this.zzf;
                if (j2 <= 2147483647L) {
                    StringBuilder sb5 = new StringBuilder(41);
                    sb5.append("String element size: ");
                    sb5.append(j2);
                    throw new zzajw(sb5.toString());
                }
                zzami zzamiVar6 = this.zzg;
                int i9 = this.zze;
                i = (int) j2;
                if (i == 0) {
                    str = "";
                } else {
                    byte[] bArr2 = new byte[i];
                    zzaltVar.zzb(bArr2, 0, i, false);
                    str = new String(bArr2);
                }
                zzamiVar6.zza.zzi(i9, str);
                this.zzd = 0;
                return true;
            }
            zzaltVar.zzd((int) this.zzf, false);
            this.zzd = 0;
        }
    }
}
