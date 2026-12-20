package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvj implements zzvs {
    private zzjq zza;
    private zzahq zzb;
    private zzqq zzc;

    public zzvj(String str) {
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(str);
        this.zza = zzjpVar.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zza(zzahq zzahqVar, zzpu zzpuVar, zzwf zzwfVar) {
        this.zzb = zzahqVar;
        zzwfVar.zza();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 5);
        this.zzc = zzqqVarZzbi;
        zzqqVarZzbi.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzb(zzahd zzahdVar) {
        zzafs.zzf(this.zzb);
        int i = zzaht.zza;
        long jZzc = this.zzb.zzc();
        if (jZzc == C.TIME_UNSET) {
            return;
        }
        zzjq zzjqVar = this.zza;
        if (jZzc != zzjqVar.zzp) {
            zzjp zzjpVarZza = zzjqVar.zza();
            zzjpVarZza.zzn(jZzc);
            zzjq zzjqVarZzD = zzjpVarZza.zzD();
            this.zza = zzjqVarZzD;
            this.zzc.zza(zzjqVarZzD);
        }
        int iZzd = zzahdVar.zzd();
        zzqo.zzb(this.zzc, zzahdVar, iZzd);
        this.zzc.zzd(this.zzb.zzb(), 1, iZzd, 0, null);
    }
}
