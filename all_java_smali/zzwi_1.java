package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzwi {
    private final List<zzjq> zza;
    private final zzqq[] zzb;

    public zzwi(List<zzjq> list) {
        this.zza = list;
        this.zzb = new zzqq[list.size()];
    }

    public final void zza(zzpu zzpuVar, zzwf zzwfVar) {
        for (int i = 0; i < this.zzb.length; i++) {
            zzwfVar.zza();
            zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 3);
            zzjq zzjqVar = this.zza.get(i);
            String str = zzjqVar.zzl;
            boolean z = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z = false;
            }
            String strValueOf = String.valueOf(str);
            zzafs.zzb(z, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            zzjp zzjpVar = new zzjp();
            zzjpVar.zza(zzwfVar.zzc());
            zzjpVar.zzj(str);
            zzjpVar.zze(zzjqVar.zzd);
            zzjpVar.zzd(zzjqVar.zzc);
            zzjpVar.zzB(zzjqVar.zzD);
            zzjpVar.zzl(zzjqVar.zzn);
            zzqqVarZzbi.zza(zzjpVar.zzD());
            this.zzb[i] = zzqqVarZzbi;
        }
    }

    public final void zzb(long j, zzahd zzahdVar) {
        if (zzahdVar.zzd() < 9) {
            return;
        }
        int iZzv = zzahdVar.zzv();
        int iZzv2 = zzahdVar.zzv();
        int iZzn = zzahdVar.zzn();
        if (iZzv == 434 && iZzv2 == 1195456820 && iZzn == 3) {
            zzpl.zzb(j, zzahdVar, this.zzb);
        }
    }
}
