package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzvz implements zzvs {
    final /* synthetic */ zzwb zza;
    private final zzahc zzb = new zzahc(new byte[4], 4);

    public zzvz(zzwb zzwbVar) {
        this.zza = zzwbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zza(zzahq zzahqVar, zzpu zzpuVar, zzwf zzwfVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzb(zzahd zzahdVar) {
        if (zzahdVar.zzn() == 0 && (zzahdVar.zzn() & 128) != 0) {
            zzahdVar.zzk(6);
            int iZzd = zzahdVar.zzd() / 4;
            for (int i = 0; i < iZzd; i++) {
                zzahdVar.zzl(this.zzb, 4);
                int iZzh = this.zzb.zzh(16);
                this.zzb.zzf(3);
                if (iZzh == 0) {
                    this.zzb.zzf(13);
                } else {
                    int iZzh2 = this.zzb.zzh(13);
                    if (this.zza.zzf.get(iZzh2) == null) {
                        this.zza.zzf.put(iZzh2, new zzvt(new zzwa(this.zza, iZzh2)));
                        zzwb.zzb(this.zza);
                    }
                }
            }
            this.zza.zzf.remove(0);
        }
    }
}
