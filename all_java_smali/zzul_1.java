package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzul implements zzpr {
    public static final zzpx zza = zzuk.zza;
    private final zzum zzb = new zzum(null);
    private final zzahd zzc = new zzahd(16384);
    private boolean zzd;

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        zzpo zzpoVar;
        int i;
        zzahd zzahdVar = new zzahd(10);
        int i2 = 0;
        while (true) {
            zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(zzahdVar.zzi(), 0, 10, false);
            zzahdVar.zzh(0);
            if (zzahdVar.zzr() != 4801587) {
                break;
            }
            zzahdVar.zzk(3);
            int iZzA = zzahdVar.zzA();
            i2 += iZzA + 10;
            zzpoVar.zzj(iZzA, false);
        }
        zzpsVar.zzl();
        zzpoVar.zzj(i2, false);
        int i3 = i2;
        while (true) {
            int i4 = 0;
            while (true) {
                int i5 = 7;
                zzpoVar.zzh(zzahdVar.zzi(), 0, 7, false);
                zzahdVar.zzh(0);
                int iZzo = zzahdVar.zzo();
                if (iZzo == 44096 || iZzo == 44097) {
                    i4++;
                    if (i4 >= 4) {
                        return true;
                    }
                    byte[] bArrZzi = zzahdVar.zzi();
                    int i6 = zzma.zza;
                    if (bArrZzi.length < 7) {
                        i = -1;
                    } else {
                        int i7 = ((bArrZzi[2] & 255) << 8) | (bArrZzi[3] & 255);
                        if (i7 == 65535) {
                            i7 = ((bArrZzi[4] & 255) << 16) | ((bArrZzi[5] & 255) << 8) | (bArrZzi[6] & 255);
                        } else {
                            i5 = 4;
                        }
                        if (iZzo == 44097) {
                            i5 += 2;
                        }
                        i = i7 + i5;
                    }
                    if (i == -1) {
                        return false;
                    }
                    zzpoVar.zzj(i - 7, false);
                }
            }
            zzpsVar.zzl();
            i3++;
            if (i3 - i2 >= 8192) {
                return false;
            }
            zzpoVar.zzj(i3, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzb.zzb(zzpuVar, new zzwf(Integer.MIN_VALUE, 0, 1));
        zzpuVar.zzbj();
        zzpuVar.zzbk(new zzql(C.TIME_UNSET, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        int iZza = zzpsVar.zza(this.zzc.zzi(), 0, 16384);
        if (iZza == -1) {
            return -1;
        }
        this.zzc.zzh(0);
        this.zzc.zzf(iZza);
        if (!this.zzd) {
            this.zzb.zzc(0L, 4);
            this.zzd = true;
        }
        this.zzb.zzd(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzd = false;
        this.zzb.zza();
    }
}
