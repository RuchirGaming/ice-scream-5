package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeob implements zzfko {
    final /* synthetic */ zzeft zza;
    final /* synthetic */ zzeoc zzb;
    final /* synthetic */ zzeod zzc;

    zzeob(zzeod zzeodVar, zzeft zzeftVar, zzeoc zzeocVar) {
        this.zzc = zzeodVar;
        this.zza = zzeftVar;
        this.zzb = zzeocVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        zzcpw zzcpwVar = (zzcpw) this.zzc.zze.zzc();
        final zzazm zzazmVarZzb = zzcpwVar == null ? zzeuf.zzb(th, null) : zzcpwVar.zzc().zzg(th);
        synchronized (this.zzc) {
            zzeod.zzf(this.zzc, null);
            if (zzcpwVar != null) {
                zzcpwVar.zzb().zzbM(zzazmVarZzb);
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfu)).booleanValue()) {
                    this.zzc.zzc.execute(new Runnable(this, zzazmVarZzb) { // from class: com.google.android.gms.internal.ads.zzeoa
                        private final zzeob zza;
                        private final zzazm zzb;

                        {
                            this.zza = this;
                            this.zzb = zzazmVarZzb;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzeob zzeobVar = this.zza;
                            zzeobVar.zzc.zzd.zzbM(this.zzb);
                        }
                    });
                }
            } else {
                this.zzc.zzd.zzbM(zzazmVarZzb);
                ((zzcpw) this.zzc.zzk(this.zzb).zzf()).zzc().zzd().zzp();
            }
            zzeua.zza(zzazmVarZzb.zza, th, "AppOpenAdLoader.onFailure");
            this.zza.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcsn zzcsnVar = (zzcsn) obj;
        synchronized (this.zzc) {
            zzeod.zzf(this.zzc, null);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfu)).booleanValue()) {
                zzcsnVar.zzo().zzc(this.zzc.zzd);
            }
            this.zza.zzb(zzcsnVar);
        }
    }
}
