package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzma {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    public static zzlz zza(zzahc zzahcVar) {
        int i;
        int i2;
        int iZzh;
        int iZzh2 = zzahcVar.zzh(16);
        int iZzh3 = zzahcVar.zzh(16);
        if (iZzh3 == 65535) {
            iZzh3 = zzahcVar.zzh(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iZzh3 + i;
        if (iZzh2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iZzh4 = zzahcVar.zzh(2);
        if (iZzh4 == 3) {
            int i5 = 0;
            while (true) {
                iZzh = i5 + zzahcVar.zzh(2);
                if (!zzahcVar.zzg()) {
                    break;
                }
                i5 = (iZzh + 1) << 2;
            }
            iZzh4 = iZzh + 3;
        }
        int iZzh5 = zzahcVar.zzh(10);
        if (zzahcVar.zzg() && zzahcVar.zzh(3) > 0) {
            zzahcVar.zzf(2);
        }
        int i6 = true != zzahcVar.zzg() ? 44100 : OpusUtil.SAMPLE_RATE;
        int iZzh6 = zzahcVar.zzh(4);
        if (i6 == 44100 && iZzh6 == 13) {
            i2 = zzb[13];
        } else if (i6 != 48000 || iZzh6 >= 14) {
            i2 = 0;
        } else {
            int i7 = zzb[iZzh6];
            int i8 = iZzh5 % 5;
            if (i8 == 1) {
                if (iZzh6 != 3 || iZzh6 == 8) {
                    i7++;
                }
            } else if (i8 != 2) {
                if (i8 != 3) {
                    if (i8 == 4 && (iZzh6 == 3 || iZzh6 == 8 || iZzh6 == 11)) {
                        i7++;
                    }
                } else if (iZzh6 != 3) {
                    i7++;
                } else {
                    i7++;
                }
            } else if (iZzh6 == 8 || iZzh6 == 11) {
                i7++;
            }
            i2 = i7;
        }
        return new zzlz(iZzh4, 2, i6, i4, i2, null);
    }

    public static void zzb(int i, zzahd zzahdVar) {
        zzahdVar.zza(7);
        byte[] bArrZzi = zzahdVar.zzi();
        bArrZzi[0] = -84;
        bArrZzi[1] = SignedBytes.MAX_POWER_OF_TWO;
        bArrZzi[2] = -1;
        bArrZzi[3] = -1;
        bArrZzi[4] = (byte) ((i >> 16) & 255);
        bArrZzi[5] = (byte) ((i >> 8) & 255);
        bArrZzi[6] = (byte) (i & 255);
    }
}
