package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzwh {
    public static int zza(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long zzb(zzahd zzahdVar, int i, int i2) {
        zzahdVar.zzh(i);
        if (zzahdVar.zzd() < 5) {
            return C.TIME_UNSET;
        }
        int iZzv = zzahdVar.zzv();
        if ((8388608 & iZzv) != 0 || ((iZzv >> 8) & 8191) != i2 || (iZzv & 32) == 0 || zzahdVar.zzn() < 7 || zzahdVar.zzd() < 7 || (zzahdVar.zzn() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        zzahdVar.zzm(bArr, 0, 6);
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        long j = ((long) bArr[3]) & 255;
        return ((((long) b2) & 255) << 17) | ((((long) b) & 255) << 25) | ((((long) b3) & 255) << 9) | (j + j) | ((((long) bArr[4]) & 255) >> 7);
    }
}
