package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zztu extends zzue {
    private zzqe zza;
    private zztt zzb;

    zztu() {
    }

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final long zzb(zzahd zzahdVar) {
        if (!zzd(zzahdVar.zzi())) {
            return -1L;
        }
        int i = (zzahdVar.zzi()[2] & 255) >> 4;
        if (i == 6) {
            zzahdVar.zzk(4);
            zzahdVar.zzH();
        } else if (i == 7) {
            i = 7;
            zzahdVar.zzk(4);
            zzahdVar.zzH();
        }
        int iZzd = zzpz.zzd(zzahdVar, i);
        zzahdVar.zzh(0);
        return iZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected final boolean zzc(zzahd zzahdVar, long j, zzuc zzucVar) {
        byte[] bArrZzi = zzahdVar.zzi();
        zzqe zzqeVar = this.zza;
        if (zzqeVar == null) {
            zzqe zzqeVar2 = new zzqe(bArrZzi, 17);
            this.zza = zzqeVar2;
            zzucVar.zza = zzqeVar2.zzc(Arrays.copyOfRange(bArrZzi, 9, zzahdVar.zze()), null);
            return true;
        }
        if ((bArrZzi[0] & 127) == 3) {
            zzqd zzqdVarZzb = zzqb.zzb(zzahdVar);
            zzqe zzqeVarZze = zzqeVar.zze(zzqdVarZzb);
            this.zza = zzqeVarZze;
            this.zzb = new zztt(zzqeVarZze, zzqdVarZzb);
            return true;
        }
        if (!zzd(bArrZzi)) {
            return true;
        }
        zztt zzttVar = this.zzb;
        if (zzttVar != null) {
            zzttVar.zzd(j);
            zzucVar.zzb = this.zzb;
        }
        if (zzucVar.zza != null) {
            return false;
        }
        throw null;
    }
}
