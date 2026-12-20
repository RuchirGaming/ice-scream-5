package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzsc {
    private final zzahd zza = new zzahd(8);
    private int zzb;

    private final long zzb(zzps zzpsVar) throws IOException {
        zzpo zzpoVar = (zzpo) zzpsVar;
        int i = 0;
        zzpoVar.zzh(this.zza.zzi(), 0, 1, false);
        int i2 = this.zza.zzi()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (i3 ^ (-1));
        zzpoVar.zzh(this.zza.zzi(), 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (this.zza.zzi()[i] & 255) + (i5 << 8);
        }
        this.zzb += i4 + 1;
        return i5;
    }

    public final boolean zza(zzps zzpsVar) throws IOException {
        long jZzo = zzpsVar.zzo();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (jZzo != -1 && jZzo <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = jZzo;
        }
        int i = (int) j;
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(this.zza.zzi(), 0, 4, false);
        long jZzt = this.zza.zzt();
        this.zzb = 4;
        while (jZzt != 440786851) {
            int i2 = this.zzb + 1;
            this.zzb = i2;
            if (i2 == i) {
                return false;
            }
            zzpoVar.zzh(this.zza.zzi(), 0, 1, false);
            jZzt = ((jZzt << 8) & (-256)) | ((long) (this.zza.zzi()[0] & 255));
        }
        long jZzb = zzb(zzpsVar);
        long j2 = this.zzb;
        if (jZzb != Long.MIN_VALUE && (jZzo == -1 || j2 + jZzb < jZzo)) {
            while (true) {
                long j3 = this.zzb;
                long j4 = j2 + jZzb;
                if (j3 < j4) {
                    if (zzb(zzpsVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jZzb2 = zzb(zzpsVar);
                    if (jZzb2 < 0) {
                        return false;
                    }
                    if (jZzb2 != 0) {
                        int i3 = (int) jZzb2;
                        zzpoVar.zzj(i3, false);
                        this.zzb += i3;
                    }
                } else if (j3 == j4) {
                    return true;
                }
            }
        }
        return false;
    }
}
