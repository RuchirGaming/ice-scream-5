package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzlu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzlt zza(byte[] bArr) throws zzkr {
        return zzb(new zzahc(bArr, bArr.length), false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00be, code lost:
    
        if (r12 != 3) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzlt zzb(com.google.android.gms.internal.ads.zzahc r12, boolean r13) throws com.google.android.gms.internal.ads.zzkr {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlu.zzb(com.google.android.gms.internal.ads.zzahc, boolean):com.google.android.gms.internal.ads.zzlt");
    }

    private static int zzc(zzahc zzahcVar) {
        int iZzh = zzahcVar.zzh(5);
        return iZzh == 31 ? zzahcVar.zzh(6) + 32 : iZzh;
    }

    private static int zzd(zzahc zzahcVar) throws zzkr {
        int iZzh = zzahcVar.zzh(4);
        if (iZzh == 15) {
            return zzahcVar.zzh(24);
        }
        if (iZzh < 13) {
            return zzb[iZzh];
        }
        throw new zzkr();
    }
}
