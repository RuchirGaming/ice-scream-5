package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzuo implements zzpr {
    public static final zzpx zza = zzun.zza;
    private final zzup zzb;
    private final zzahd zzc;
    private final zzahd zzd;
    private final zzahc zze;
    private zzpu zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    public zzuo() {
        this(0);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        zzpo zzpoVar;
        int i = 0;
        while (true) {
            zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(this.zzd.zzi(), 0, 10, false);
            this.zzd.zzh(0);
            if (this.zzd.zzr() != 4801587) {
                break;
            }
            this.zzd.zzk(3);
            int iZzA = this.zzd.zzA();
            i += iZzA + 10;
            zzpoVar.zzj(iZzA, false);
        }
        zzpsVar.zzl();
        zzpoVar.zzj(i, false);
        if (this.zzh == -1) {
            this.zzh = i;
        }
        int i2 = i;
        while (true) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                zzpoVar.zzh(this.zzd.zzi(), 0, 2, false);
                this.zzd.zzh(0);
                if (!zzup.zzf(this.zzd.zzo())) {
                    break;
                }
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                zzpoVar.zzh(this.zzd.zzi(), 0, 4, false);
                this.zze.zzd(14);
                int iZzh = this.zze.zzh(13);
                if (iZzh <= 6) {
                    return false;
                }
                zzpoVar.zzj(iZzh - 6, false);
                i4 += iZzh;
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
        this.zzf = zzpuVar;
        this.zzb.zzb(zzpuVar, new zzwf(Integer.MIN_VALUE, 0, 1));
        zzpuVar.zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        zzafs.zzf(this.zzf);
        int iZza = zzpsVar.zza(this.zzc.zzi(), 0, 2048);
        if (!this.zzj) {
            this.zzf.zzbk(new zzql(C.TIME_UNSET, 0L));
            this.zzj = true;
        }
        if (iZza == -1) {
            return -1;
        }
        this.zzc.zzh(0);
        this.zzc.zzf(iZza);
        if (!this.zzi) {
            this.zzb.zzc(this.zzg, 4);
            this.zzi = true;
        }
        this.zzb.zzd(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzi = false;
        this.zzb.zza();
        this.zzg = j2;
    }

    public zzuo(int i) {
        this.zzb = new zzup(true, null);
        this.zzc = new zzahd(2048);
        this.zzh = -1L;
        zzahd zzahdVar = new zzahd(10);
        this.zzd = zzahdVar;
        byte[] bArrZzi = zzahdVar.zzi();
        this.zze = new zzahc(bArrZzi, bArrZzi.length);
    }
}
