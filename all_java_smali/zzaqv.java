package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaqv {
    private static final byte[] zza = {0, 0, 0, 1};
    private static final int[] zzb = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static Pair<Integer, Integer> zza(byte[] bArr) {
        zzarb zzarbVar = new zzarb(bArr, bArr.length);
        int iZzc = zzc(zzarbVar);
        int iZzd = zzd(zzarbVar);
        int iZza = zzarbVar.zza(4);
        if (iZzc == 5 || iZzc == 29) {
            iZzd = zzd(zzarbVar);
            if (zzc(zzarbVar) == 22) {
                iZza = zzarbVar.zza(4);
            }
        }
        int i = zzc[iZza];
        zzaqu.zza(i != -1);
        return Pair.create(Integer.valueOf(iZzd), Integer.valueOf(i));
    }

    public static byte[] zzb(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zza, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }

    private static int zzc(zzarb zzarbVar) {
        int iZza = zzarbVar.zza(5);
        return iZza == 31 ? zzarbVar.zza(6) + 32 : iZza;
    }

    private static int zzd(zzarb zzarbVar) {
        int iZza = zzarbVar.zza(4);
        if (iZza == 15) {
            return zzarbVar.zza(24);
        }
        zzaqu.zza(iZza < 13);
        return zzb[iZza];
    }
}
