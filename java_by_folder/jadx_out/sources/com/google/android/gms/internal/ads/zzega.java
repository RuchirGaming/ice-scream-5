package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzega implements zzfko<zzcsn> {
    final /* synthetic */ zzeft zza;
    final /* synthetic */ zzdfn zzb;
    final /* synthetic */ zzegb zzc;

    zzega(zzegb zzegbVar, zzeft zzeftVar, zzdfn zzdfnVar) {
        this.zzc = zzegbVar;
        this.zza = zzeftVar;
        this.zzb = zzdfnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        final zzazm zzazmVarZzg = this.zzb.zza().zzg(th);
        this.zzb.zzb().zzbM(zzazmVarZzg);
        this.zzc.zzb.zze().execute(new Runnable(this, zzazmVarZzg) { // from class: com.google.android.gms.internal.ads.zzefz
            private final zzega zza;
            private final zzazm zzb;

            {
                this.zza = this;
                this.zzb = zzazmVarZzg;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzega zzegaVar = this.zza;
                zzegaVar.zzc.zzd.zze().zzbM(this.zzb);
            }
        });
        zzeua.zza(zzazmVarZzg.zza, th, "NativeAdLoader.onFailure");
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzcsn zzcsnVar) {
        zzcsn zzcsnVar2 = zzcsnVar;
        synchronized (this.zzc) {
            zzcsnVar2.zzo().zza(this.zzc.zzd.zzc());
            this.zza.zzb(zzcsnVar2);
            this.zzc.zzb.zze().execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzefy
                private final zzega zza;

                {
                    this.zza = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc.zzd.zzd().zzbN();
                }
            });
        }
    }
}
