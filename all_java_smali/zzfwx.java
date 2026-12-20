package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfwx {
    static int zza(byte[] bArr, int i, zzfww zzfwwVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zzfwwVar);
        }
        zzfwwVar.zza = b;
        return i2;
    }

    static int zzb(int i, byte[] bArr, int i2, zzfww zzfwwVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzfwwVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzfwwVar.zza = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzfwwVar.zza = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzfwwVar.zza = i9 | (b4 << Ascii.FS);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzfwwVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzc(byte[] bArr, int i, zzfww zzfwwVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzfwwVar.zzb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzfwwVar.zzb = j2;
        return i3;
    }

    static int zzd(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static long zze(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int zzf(byte[] bArr, int i, zzfww zzfwwVar) throws zzfyy {
        int iZza = zza(bArr, i, zzfwwVar);
        int i2 = zzfwwVar.zza;
        if (i2 < 0) {
            throw zzfyy.zze();
        }
        if (i2 == 0) {
            zzfwwVar.zzc = "";
            return iZza;
        }
        zzfwwVar.zzc = new String(bArr, iZza, i2, zzfyw.zza);
        return iZza + i2;
    }

    static int zzg(byte[] bArr, int i, zzfww zzfwwVar) throws zzfyy {
        int iZza = zza(bArr, i, zzfwwVar);
        int i2 = zzfwwVar.zza;
        if (i2 < 0) {
            throw zzfyy.zze();
        }
        if (i2 == 0) {
            zzfwwVar.zzc = "";
            return iZza;
        }
        zzfwwVar.zzc = zzgbn.zzg(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zzh(byte[] bArr, int i, zzfww zzfwwVar) throws zzfyy {
        int iZza = zza(bArr, i, zzfwwVar);
        int i2 = zzfwwVar.zza;
        if (i2 < 0) {
            throw zzfyy.zze();
        }
        if (i2 > bArr.length - iZza) {
            throw zzfyy.zzd();
        }
        if (i2 == 0) {
            zzfwwVar.zzc = zzfxj.zzb;
            return iZza;
        }
        zzfwwVar.zzc = zzfxj.zzs(bArr, iZza, i2);
        return iZza + i2;
    }

    static int zzi(zzgak zzgakVar, byte[] bArr, int i, int i2, zzfww zzfwwVar) throws IOException {
        int iZzb = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzb = zzb(i3, bArr, iZzb, zzfwwVar);
            i3 = zzfwwVar.zza;
        }
        int i4 = iZzb;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzfyy.zzd();
        }
        Object objZza = zzgakVar.zza();
        int i5 = i3 + i4;
        zzgakVar.zzi(objZza, bArr, i4, i5, zzfwwVar);
        zzgakVar.zzj(objZza);
        zzfwwVar.zzc = objZza;
        return i5;
    }

    static int zzj(zzgak zzgakVar, byte[] bArr, int i, int i2, int i3, zzfww zzfwwVar) throws IOException {
        zzfzx zzfzxVar = (zzfzx) zzgakVar;
        Object objZza = zzfzxVar.zza();
        int iZzh = zzfzxVar.zzh(objZza, bArr, i, i2, i3, zzfwwVar);
        zzfzxVar.zzj(objZza);
        zzfwwVar.zzc = objZza;
        return iZzh;
    }

    static int zzk(int i, byte[] bArr, int i2, int i3, zzfyv<?> zzfyvVar, zzfww zzfwwVar) {
        zzfyn zzfynVar = (zzfyn) zzfyvVar;
        int iZza = zza(bArr, i2, zzfwwVar);
        zzfynVar.zzh(zzfwwVar.zza);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzfwwVar);
            if (i != zzfwwVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzfwwVar);
            zzfynVar.zzh(zzfwwVar.zza);
        }
        return iZza;
    }

    static int zzl(byte[] bArr, int i, zzfyv<?> zzfyvVar, zzfww zzfwwVar) throws IOException {
        zzfyn zzfynVar = (zzfyn) zzfyvVar;
        int iZza = zza(bArr, i, zzfwwVar);
        int i2 = zzfwwVar.zza + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzfwwVar);
            zzfynVar.zzh(zzfwwVar.zza);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw zzfyy.zzd();
    }

    static int zzm(zzgak<?> zzgakVar, int i, byte[] bArr, int i2, int i3, zzfyv<?> zzfyvVar, zzfww zzfwwVar) throws IOException {
        int iZzi = zzi(zzgakVar, bArr, i2, i3, zzfwwVar);
        zzfyvVar.add(zzfwwVar.zzc);
        while (iZzi < i3) {
            int iZza = zza(bArr, iZzi, zzfwwVar);
            if (i != zzfwwVar.zza) {
                break;
            }
            iZzi = zzi(zzgakVar, bArr, iZza, i3, zzfwwVar);
            zzfyvVar.add(zzfwwVar.zzc);
        }
        return iZzi;
    }

    static int zzn(int i, byte[] bArr, int i2, int i3, zzgaz zzgazVar, zzfww zzfwwVar) throws zzfyy {
        if ((i >>> 3) == 0) {
            throw zzfyy.zzg();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzc = zzc(bArr, i2, zzfwwVar);
            zzgazVar.zzh(i, Long.valueOf(zzfwwVar.zzb));
            return iZzc;
        }
        if (i4 == 1) {
            zzgazVar.zzh(i, Long.valueOf(zze(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzfwwVar);
            int i5 = zzfwwVar.zza;
            if (i5 < 0) {
                throw zzfyy.zze();
            }
            if (i5 > bArr.length - iZza) {
                throw zzfyy.zzd();
            }
            if (i5 == 0) {
                zzgazVar.zzh(i, zzfxj.zzb);
            } else {
                zzgazVar.zzh(i, zzfxj.zzs(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzfyy.zzg();
            }
            zzgazVar.zzh(i, Integer.valueOf(zzd(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzgaz zzgazVarZzb = zzgaz.zzb();
        int i7 = 0;
        while (i2 < i3) {
            int iZza2 = zza(bArr, i2, zzfwwVar);
            int i8 = zzfwwVar.zza;
            if (i8 == i6) {
                i7 = i8;
                i2 = iZza2;
                break;
            }
            i7 = i8;
            i2 = zzn(i8, bArr, iZza2, i3, zzgazVarZzb, zzfwwVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzfyy.zzk();
        }
        zzgazVar.zzh(i, zzgazVarZzb);
        return i2;
    }
}
