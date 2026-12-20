package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzra implements zzpj {
    private final zzqe zza;
    private final int zzb;
    private final zzpy zzc = new zzpy();

    /* synthetic */ zzra(zzqe zzqeVar, int i, zzqz zzqzVar) {
        this.zza = zzqeVar;
        this.zzb = i;
    }

    private final long zzc(zzps zzpsVar) throws IOException {
        while (zzpsVar.zzm() < zzpsVar.zzo() - 6 && !zzpz.zzb(zzpsVar, this.zza, this.zzb, this.zzc)) {
            ((zzpo) zzpsVar).zzj(1, false);
        }
        if (zzpsVar.zzm() < zzpsVar.zzo() - 6) {
            return this.zzc.zza;
        }
        ((zzpo) zzpsVar).zzj((int) (zzpsVar.zzo() - zzpsVar.zzm()), false);
        return this.zza.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzpj
    public final zzpi zza(zzps zzpsVar, long j) throws IOException {
        long jZzn = zzpsVar.zzn();
        long jZzc = zzc(zzpsVar);
        long jZzm = zzpsVar.zzm();
        ((zzpo) zzpsVar).zzj(Math.max(6, this.zza.zzc), false);
        long jZzc2 = zzc(zzpsVar);
        long jZzm2 = zzpsVar.zzm();
        if (jZzc > j || jZzc2 <= j) {
            return jZzc2 <= j ? zzpi.zzb(jZzc2, jZzm2) : zzpi.zza(jZzc, jZzn);
        }
        return zzpi.zzc(jZzm);
    }

    @Override // com.google.android.gms.internal.ads.zzpj
    public final void zzb() {
    }
}
