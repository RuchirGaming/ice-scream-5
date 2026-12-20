package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvo {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzahq zza = new zzahq(0);
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private final zzahd zzb = new zzahd();

    zzvo() {
    }

    public static long zze(zzahd zzahdVar) {
        int iZzg = zzahdVar.zzg();
        if (zzahdVar.zzd() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzahdVar.zzm(bArr, 0, 9);
        zzahdVar.zzh(iZzg);
        if ((bArr[0] & 196) != 68 || (bArr[2] & 4) != 4 || (bArr[4] & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return C.TIME_UNSET;
        }
        long j = bArr[0];
        byte b = bArr[1];
        long j2 = bArr[2];
        return ((((long) bArr[3]) & 255) << 5) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) b) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((((long) bArr[4]) & 248) >> 3);
    }

    private final int zzf(zzps zzpsVar) {
        zzahd zzahdVar = this.zzb;
        byte[] bArr = zzaht.zzf;
        int length = bArr.length;
        zzahdVar.zzb(bArr, 0);
        this.zzc = true;
        zzpsVar.zzl();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final zzahq zzb() {
        return this.zza;
    }

    public final int zzc(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        boolean z = this.zze;
        long j = C.TIME_UNSET;
        if (!z) {
            long jZzo = zzpsVar.zzo();
            int iMin = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, jZzo);
            long j2 = jZzo - ((long) iMin);
            if (zzpsVar.zzn() != j2) {
                zzqjVar.zza = j2;
                return 1;
            }
            this.zzb.zza(iMin);
            zzpsVar.zzl();
            ((zzpo) zzpsVar).zzh(this.zzb.zzi(), 0, iMin, false);
            zzahd zzahdVar = this.zzb;
            int iZzg = zzahdVar.zzg();
            for (int iZze = zzahdVar.zze() - 4; iZze >= iZzg; iZze--) {
                if (zzg(zzahdVar.zzi(), iZze) == 442) {
                    zzahdVar.zzh(iZze + 4);
                    long jZze = zze(zzahdVar);
                    if (jZze != C.TIME_UNSET) {
                        j = jZze;
                        break;
                    }
                }
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        }
        if (this.zzg == C.TIME_UNSET) {
            zzf(zzpsVar);
            return 0;
        }
        if (this.zzd) {
            long j3 = this.zzf;
            if (j3 == C.TIME_UNSET) {
                zzf(zzpsVar);
                return 0;
            }
            this.zzh = this.zza.zze(this.zzg) - this.zza.zze(j3);
            zzf(zzpsVar);
            return 0;
        }
        int iMin2 = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, zzpsVar.zzo());
        if (zzpsVar.zzn() != 0) {
            zzqjVar.zza = 0L;
            return 1;
        }
        this.zzb.zza(iMin2);
        zzpsVar.zzl();
        ((zzpo) zzpsVar).zzh(this.zzb.zzi(), 0, iMin2, false);
        zzahd zzahdVar2 = this.zzb;
        int iZze2 = zzahdVar2.zze();
        for (int iZzg2 = zzahdVar2.zzg(); iZzg2 < iZze2 - 3; iZzg2++) {
            if (zzg(zzahdVar2.zzi(), iZzg2) == 442) {
                zzahdVar2.zzh(iZzg2 + 4);
                long jZze2 = zze(zzahdVar2);
                if (jZze2 != C.TIME_UNSET) {
                    j = jZze2;
                    break;
                }
            }
        }
        this.zzf = j;
        this.zzd = true;
        return 0;
    }

    public final long zzd() {
        return this.zzh;
    }
}
