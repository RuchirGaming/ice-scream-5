package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvx {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzahq zza = new zzahq(0);
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private final zzahd zzb = new zzahd();

    zzvx(int i) {
    }

    private final int zze(zzps zzpsVar) {
        zzahd zzahdVar = this.zzb;
        byte[] bArr = zzaht.zzf;
        int length = bArr.length;
        zzahdVar.zzb(bArr, 0);
        this.zzc = true;
        zzpsVar.zzl();
        return 0;
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final int zzb(zzps zzpsVar, zzqj zzqjVar, int i) throws IOException {
        if (i <= 0) {
            zze(zzpsVar);
            return 0;
        }
        boolean z = this.zze;
        long j = C.TIME_UNSET;
        if (!z) {
            long jZzo = zzpsVar.zzo();
            int iMin = (int) Math.min(112800L, jZzo);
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
            int iZze = zzahdVar.zze();
            while (true) {
                iZze--;
                if (iZze < iZzg) {
                    break;
                }
                if (zzahdVar.zzi()[iZze] == 71) {
                    long jZzb = zzwh.zzb(zzahdVar, iZze, i);
                    if (jZzb != C.TIME_UNSET) {
                        j = jZzb;
                        break;
                    }
                }
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        }
        if (this.zzg == C.TIME_UNSET) {
            zze(zzpsVar);
            return 0;
        }
        if (this.zzd) {
            long j3 = this.zzf;
            if (j3 == C.TIME_UNSET) {
                zze(zzpsVar);
                return 0;
            }
            this.zzh = this.zza.zze(this.zzg) - this.zza.zze(j3);
            zze(zzpsVar);
            return 0;
        }
        int iMin2 = (int) Math.min(112800L, zzpsVar.zzo());
        if (zzpsVar.zzn() != 0) {
            zzqjVar.zza = 0L;
            return 1;
        }
        this.zzb.zza(iMin2);
        zzpsVar.zzl();
        ((zzpo) zzpsVar).zzh(this.zzb.zzi(), 0, iMin2, false);
        zzahd zzahdVar2 = this.zzb;
        int iZze2 = zzahdVar2.zze();
        for (int iZzg2 = zzahdVar2.zzg(); iZzg2 < iZze2; iZzg2++) {
            if (zzahdVar2.zzi()[iZzg2] == 71) {
                long jZzb2 = zzwh.zzb(zzahdVar2, iZzg2, i);
                if (jZzb2 != C.TIME_UNSET) {
                    j = jZzb2;
                    break;
                }
            }
        }
        this.zzf = j;
        this.zzd = true;
        return 0;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final zzahq zzd() {
        return this.zza;
    }
}
