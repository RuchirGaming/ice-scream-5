package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzesd implements zzfko<zzdmb> {
    final /* synthetic */ zzeft zza;
    final /* synthetic */ zzese zzb;
    final /* synthetic */ zzesf zzc;

    zzesd(zzesf zzesfVar, zzeft zzeftVar, zzese zzeseVar) {
        this.zzc = zzesfVar;
        this.zza = zzeftVar;
        this.zzb = zzeseVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        zzdmg zzdmgVar = (zzdmg) this.zzc.zze.zzc();
        final zzazm zzazmVarZzb = zzdmgVar == null ? zzeuf.zzb(th, null) : zzdmgVar.zzc().zzg(th);
        synchronized (this.zzc) {
            try {
                if (zzdmgVar != null) {
                    zzdmgVar.zzb().zzbM(zzazmVarZzb);
                    this.zzc.zzb.execute(new Runnable(this, zzazmVarZzb) { // from class: com.google.android.gms.internal.ads.zzesc
                        private final zzesd zza;
                        private final zzazm zzb;

                        {
                            this.zza = this;
                            this.zzb = zzazmVarZzb;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzesd zzesdVar = this.zza;
                            zzesdVar.zzc.zzd.zzbM(this.zzb);
                        }
                    });
                } else {
                    this.zzc.zzd.zzbM(zzazmVarZzb);
                    this.zzc.zzh(this.zzb).zza().zzc().zzd().zzp();
                }
                zzeua.zza(zzazmVarZzb.zza, th, "RewardedAdLoader.onFailure");
                this.zza.zza();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzdmb zzdmbVar) {
        zzdmb zzdmbVar2 = zzdmbVar;
        synchronized (this.zzc) {
            zzdmbVar2.zzo().zzd(this.zzc.zzd);
            this.zza.zzb(zzdmbVar2);
            Executor executor = this.zzc.zzb;
            zzerw zzerwVar = this.zzc.zzd;
            zzerwVar.getClass();
            executor.execute(zzesb.zza(zzerwVar));
            this.zzc.zzd.zzl();
        }
    }
}
