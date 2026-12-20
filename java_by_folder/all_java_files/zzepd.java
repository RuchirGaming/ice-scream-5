package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzepd implements zzfko<zzcqo> {
    final /* synthetic */ zzeft zza;
    final /* synthetic */ zzcrl zzb;
    final /* synthetic */ zzepe zzc;

    zzepd(zzepe zzepeVar, zzeft zzeftVar, zzcrl zzcrlVar) {
        this.zzc = zzepeVar;
        this.zza = zzeftVar;
        this.zzb = zzcrlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final void zza(Throwable th) {
        final zzazm zzazmVarZzg = this.zzb.zzb().zzg(th);
        synchronized (this.zzc) {
            zzepe.zzk(this.zzc, null);
            this.zzb.zza().zzbM(zzazmVarZzg);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzft)).booleanValue()) {
                this.zzc.zzb.execute(new Runnable(this, zzazmVarZzg) { // from class: com.google.android.gms.internal.ads.zzepc
                    private final zzepd zza;
                    private final zzazm zzb;

                    {
                        this.zza = this;
                        this.zzb = zzazmVarZzg;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzepd zzepdVar = this.zza;
                        zzepdVar.zzc.zzd.zzbM(this.zzb);
                    }
                });
            }
            this.zzc.zzh.zzd(60);
            zzeua.zza(zzazmVarZzg.zza, th, "BannerAdLoader.onFailure");
            this.zza.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfko
    public final /* bridge */ /* synthetic */ void zzb(zzcqo zzcqoVar) {
        zzcqo zzcqoVar2 = zzcqoVar;
        synchronized (this.zzc) {
            zzepe.zzk(this.zzc, null);
            this.zzc.zzf.removeAllViews();
            if (zzcqoVar2.zza() != null) {
                ViewParent parent = zzcqoVar2.zza().getParent();
                if (parent instanceof ViewGroup) {
                    String strZze = zzcqoVar2.zzm() != null ? zzcqoVar2.zzm().zze() : "";
                    StringBuilder sb = new StringBuilder(String.valueOf(strZze).length() + 78);
                    sb.append("Banner view provided from ");
                    sb.append(strZze);
                    sb.append(" already has a parent view. Removing its old parent.");
                    com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
                    ((ViewGroup) parent).removeView(zzcqoVar2.zza());
                }
            }
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzft)).booleanValue()) {
                zzdac zzdacVarZzo = zzcqoVar2.zzo();
                zzdacVarZzo.zza(this.zzc.zzd);
                zzdacVarZzo.zzb(this.zzc.zze);
            }
            this.zzc.zzf.addView(zzcqoVar2.zza());
            this.zza.zzb(zzcqoVar2);
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzft)).booleanValue()) {
                Executor executor = this.zzc.zzb;
                zzefe zzefeVar = this.zzc.zzd;
                zzefeVar.getClass();
                executor.execute(zzepb.zza(zzefeVar));
            }
            this.zzc.zzh.zzd(zzcqoVar2.zzg());
        }
    }
}
