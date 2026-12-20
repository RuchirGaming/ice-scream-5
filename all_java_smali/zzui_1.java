package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzui implements zzpr {
    public static final zzpx zza = zzuh.zza;
    private final zzuj zzb = new zzuj(null);
    private final zzahd zzc = new zzahd(2786);
    private boolean zzd;

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        zzpo zzpoVar;
        zzahd zzahdVar = new zzahd(10);
        int i = 0;
        while (true) {
            zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(zzahdVar.zzi(), 0, 10, false);
            zzahdVar.zzh(0);
            if (zzahdVar.zzr() != 4801587) {
                break;
            }
            zzahdVar.zzk(3);
            int iZzA = zzahdVar.zzA();
            i += iZzA + 10;
            zzpoVar.zzj(iZzA, false);
        }
        zzpsVar.zzl();
        zzpoVar.zzj(i, false);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                zzpoVar.zzh(zzahdVar.zzi(), 0, 6, false);
                zzahdVar.zzh(0);
                if (zzahdVar.zzo() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int iZzd = zzlx.zzd(zzahdVar.zzi());
                if (iZzd == -1) {
                    return false;
                }
                zzpoVar.zzj(iZzd - 6, false);
            }
            zzpsVar.zzl();
            i2++;
            if (i2 - i >= 8192) {
                return false;
            }
            zzpoVar.zzj(i2, false);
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
        int iZza = zzpsVar.zza(this.zzc.zzi(), 0, 2786);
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
