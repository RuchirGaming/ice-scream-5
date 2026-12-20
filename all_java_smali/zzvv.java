package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvv implements zzpj {
    private final zzahq zza;
    private final zzahd zzb = new zzahd();
    private final int zzc;

    public zzvv(int i, zzahq zzahqVar, int i2) {
        this.zzc = i;
        this.zza = zzahqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpj
    public final zzpi zza(zzps zzpsVar, long j) throws IOException {
        int iZza;
        int iZza2;
        long j2;
        long jZzn = zzpsVar.zzn();
        int iMin = (int) Math.min(112800L, zzpsVar.zzo() - jZzn);
        this.zzb.zza(iMin);
        ((zzpo) zzpsVar).zzh(this.zzb.zzi(), 0, iMin, false);
        zzahd zzahdVar = this.zzb;
        int iZze = zzahdVar.zze();
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (zzahdVar.zzd() >= 188 && (iZza2 = (iZza = zzwh.zza(zzahdVar.zzi(), zzahdVar.zzg(), iZze)) + TsExtractor.TS_PACKET_SIZE) <= iZze) {
            long jZzb = zzwh.zzb(zzahdVar, iZza, this.zzc);
            if (jZzb != C.TIME_UNSET) {
                long jZze = this.zza.zze(jZzb);
                if (jZze > j) {
                    if (j5 == C.TIME_UNSET) {
                        return zzpi.zza(jZze, jZzn);
                    }
                    j2 = jZzn + j4;
                } else if (100000 + jZze > j) {
                    j2 = jZzn + ((long) iZza);
                } else {
                    j4 = iZza;
                    j5 = jZze;
                }
                return zzpi.zzc(j2);
            }
            zzahdVar.zzh(iZza2);
            j3 = iZza2;
        }
        return j5 != C.TIME_UNSET ? zzpi.zzb(j5, jZzn + j3) : zzpi.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzpj
    public final void zzb() {
        zzahd zzahdVar = this.zzb;
        byte[] bArr = zzaht.zzf;
        int length = bArr.length;
        zzahdVar.zzb(bArr, 0);
    }
}
