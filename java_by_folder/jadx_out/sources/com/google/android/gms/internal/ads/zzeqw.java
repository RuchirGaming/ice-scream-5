package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeqw implements zzfko<zzddu> {
    final /* synthetic */ zzeft zza;
    final /* synthetic */ zzder zzb;
    final /* synthetic */ zzeqx zzc;

    zzeqw(zzeqx zzeqxVar, zzeft zzeftVar, zzder zzderVar) {
        this.zzc = zzeqxVar;
        this.zza = zzeftVar;
        this.zzb = zzderVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        final zzazm zzazmVarZzg = this.zzb.zzb().zzg(th);
        synchronized (this.zzc) {
            zzeqx.zze(this.zzc, null);
            this.zzb.zza().zzbM(zzazmVarZzg);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfv)).booleanValue()) {
                this.zzc.zzb.execute(new Runnable(this, zzazmVarZzg) { // from class: com.google.android.gms.internal.ads.zzequ
                    private final zzeqw zza;
                    private final zzazm zzb;

                    {
                        this.zza = this;
                        this.zzb = zzazmVarZzg;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeqw zzeqwVar = this.zza;
                        zzeqwVar.zzc.zzd.zzbM(this.zzb);
                    }
                });
                this.zzc.zzb.execute(new Runnable(this, zzazmVarZzg) { // from class: com.google.android.gms.internal.ads.zzeqv
                    private final zzeqw zza;
                    private final zzazm zzb;

                    {
                        this.zza = this;
                        this.zzb = zzazmVarZzg;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeqw zzeqwVar = this.zza;
                        zzeqwVar.zzc.zze.zzbM(this.zzb);
                    }
                });
            }
            zzeua.zza(zzazmVarZzg.zza, th, "InterstitialAdLoader.onFailure");
            this.zza.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzddu zzdduVar) {
        zzddu zzdduVar2 = zzdduVar;
        synchronized (this.zzc) {
            zzeqx.zze(this.zzc, null);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfv)).booleanValue()) {
                zzdac zzdacVarZzo = zzdduVar2.zzo();
                zzdacVarZzo.zza(this.zzc.zzd);
                zzdacVarZzo.zzd(this.zzc.zze);
            }
            this.zza.zzb(zzdduVar2);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfv)).booleanValue()) {
                this.zzc.zzb.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzeqs
                    private final zzeqw zza;

                    {
                        this.zza = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzc.zzd.zzbN();
                    }
                });
                this.zzc.zzb.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzeqt
                    private final zzeqw zza;

                    {
                        this.zza = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzc.zze.zzbN();
                    }
                });
            }
        }
    }
}
