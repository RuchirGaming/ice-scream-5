package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzpz {
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[RETURN] */
    public static boolean zza(zzahd zzahdVar, zzqe zzqeVar, int i, zzpy zzpyVar) {
        int iZzd;
        int iZzg = zzahdVar.zzg();
        long jZzt = zzahdVar.zzt();
        long j = jZzt >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((jZzt >> 12) & 15);
        int i3 = (int) ((jZzt >> 8) & 15);
        int i4 = (int) (15 & (jZzt >> 4));
        int i5 = (int) ((jZzt >> 1) & 7);
        long j2 = jZzt & 1;
        if (i4 > 7 ? !(i4 > 10 || zzqeVar.zzg != 2) : i4 == zzqeVar.zzg - 1) {
            if ((i5 == 0 || i5 == zzqeVar.zzi) && j2 != 1 && zze(zzahdVar, zzqeVar, z, zzpyVar) && (iZzd = zzd(zzahdVar, i2)) != -1 && iZzd <= zzqeVar.zzb) {
                int i6 = zzqeVar.zze;
                if (i3 != 0) {
                    if (i3 <= 11) {
                        if (i3 == zzqeVar.zzf) {
                            if (zzahdVar.zzn() == zzaht.zzT(zzahdVar.zzi(), iZzg, zzahdVar.zzg() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i3 == 12) {
                        if (zzahdVar.zzn() * 1000 == i6) {
                            if (zzahdVar.zzn() == zzaht.zzT(zzahdVar.zzi(), iZzg, zzahdVar.zzg() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i3 <= 14) {
                        int iZzo = zzahdVar.zzo();
                        if (i3 == 14) {
                            iZzo *= 10;
                        }
                        if (iZzo == i6) {
                            if (zzahdVar.zzn() == zzaht.zzT(zzahdVar.zzi(), iZzg, zzahdVar.zzg() - 1, 0)) {
                                return true;
                            }
                        }
                    }
                } else if (zzahdVar.zzn() == zzaht.zzT(zzahdVar.zzi(), iZzg, zzahdVar.zzg() - 1, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean zzb(zzps zzpsVar, zzqe zzqeVar, int i, zzpy zzpyVar) throws IOException {
        long jZzm = zzpsVar.zzm();
        byte[] bArr = new byte[2];
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(bArr, 0, 2, false);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            zzpsVar.zzl();
            zzpoVar.zzj((int) (jZzm - zzpsVar.zzn()), false);
            return false;
        }
        zzahd zzahdVar = new zzahd(16);
        System.arraycopy(bArr, 0, zzahdVar.zzi(), 0, 2);
        zzahdVar.zzf(zzpv.zza(zzpsVar, zzahdVar.zzi(), 2, 14));
        zzpsVar.zzl();
        zzpoVar.zzj((int) (jZzm - zzpsVar.zzn()), false);
        return zza(zzahdVar, zzqeVar, i, zzpyVar);
    }

    public static long zzc(zzps zzpsVar, zzqe zzqeVar) throws IOException {
        zzpsVar.zzl();
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzj(1, false);
        byte[] bArr = new byte[1];
        zzpoVar.zzh(bArr, 0, 1, false);
        int i = bArr[0] & 1;
        zzpoVar.zzj(2, false);
        int i2 = 1 != i ? 6 : 7;
        zzahd zzahdVar = new zzahd(i2);
        zzahdVar.zzf(zzpv.zza(zzpsVar, zzahdVar.zzi(), 0, i2));
        zzpsVar.zzl();
        zzpy zzpyVar = new zzpy();
        if (zze(zzahdVar, zzqeVar, 1 == i, zzpyVar)) {
            return zzpyVar.zza;
        }
        throw new zzkr();
    }

    public static int zzd(zzahd zzahdVar, int i) {
        switch (i) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return zzahdVar.zzn() + 1;
            case 7:
                return zzahdVar.zzo() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    private static boolean zze(zzahd zzahdVar, zzqe zzqeVar, boolean z, zzpy zzpyVar) {
        try {
            long jZzH = zzahdVar.zzH();
            if (!z) {
                jZzH *= (long) zzqeVar.zzb;
            }
            zzpyVar.zza = jZzH;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
