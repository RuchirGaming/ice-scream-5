package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdzf implements zzdyi<zzcqo, zzeub, zzdzw> {
    private final Context zza;
    private final zzcrl zzb;
    private final Executor zzc;

    public zzdzf(Context context, zzcrl zzcrlVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcrlVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzeub, zzdzw> zzdydVar) throws zzetp {
        zzazx zzazxVar;
        zzazx zzazxVar2 = zzeteVar.zza.zza.zze;
        if (zzazxVar2.zzn) {
            zzazxVar = new zzazx(this.zza, com.google.android.gms.ads.zza.zzb(zzazxVar2.zze, zzazxVar2.zzb));
        } else {
            zzazxVar = (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) ? new zzazx(this.zza, com.google.android.gms.ads.zza.zzc(zzazxVar2.zze, zzazxVar2.zzb)) : zzeto.zzb(this.zza, zzessVar.zzt);
        }
        zzazx zzazxVar3 = zzazxVar;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) {
            zzdydVar.zzb.zzb(this.zza, zzazxVar3, zzeteVar.zza.zza.zzd, zzessVar.zzu.toString(), com.google.android.gms.ads.internal.util.zzbv.zzk(zzessVar.zzr), (zzbrk) zzdydVar.zzc);
        } else {
            zzdydVar.zzb.zzg(this.zza, zzazxVar3, zzeteVar.zza.zza.zzd, zzessVar.zzu.toString(), com.google.android.gms.ads.internal.util.zzbv.zzk(zzessVar.zzr), (zzbrk) zzdydVar.zzc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzcqo zzb(zzete zzeteVar, final zzess zzessVar, zzdyd zzdydVar) throws zzetp, zzebr {
        final View viewZza;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) {
            zzbrn zzbrnVarZzc = ((zzeub) zzdydVar.zzb).zzc();
            if (zzbrnVarZzc == null) {
                com.google.android.gms.ads.internal.util.zze.zzf("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzetp(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewZza = (View) ObjectWrapper.unwrap(zzbrnVarZzc.zze());
                boolean zZzf = zzbrnVarZzc.zzf();
                if (viewZza == null) {
                    throw new zzetp(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        viewZza = (View) zzfks.zzi(zzfks.zza(null), new zzfjz(this, viewZza, zzessVar) { // from class: com.google.android.gms.internal.ads.zzdze
                            private final zzdzf zza;
                            private final View zzb;
                            private final zzess zzc;

                            {
                                this.zza = this;
                                this.zzb = viewZza;
                                this.zzc = zzessVar;
                            }

                            @Override // com.google.android.gms.internal.ads.zzfjz
                            public final zzfla zza(Object obj) {
                                return this.zza.zzc(this.zzb, this.zzc, obj);
                            }
                        }, zzccz.zze).get();
                    } catch (InterruptedException | ExecutionException e) {
                        throw new zzetp(e);
                    }
                }
            } catch (RemoteException e2) {
                throw new zzetp(e2);
            }
        } else {
            viewZza = ((zzeub) zzdydVar.zzb).zza();
        }
        zzcqp zzcqpVarZzd = this.zzb.zzd(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzcqv(viewZza, null, zzdzd.zzb((zzeub) zzdydVar.zzb), zzessVar.zzt.get(0)));
        zzcqpVarZzd.zzj().zza(viewZza);
        zzcqpVarZzd.zza().zzh(new zzcof((zzeub) zzdydVar.zzb), this.zzc);
        ((zzdzw) zzdydVar.zzc).zzc(zzcqpVarZzd.zzf());
        return zzcqpVarZzd.zzh();
    }

    final /* synthetic */ zzfla zzc(View view, zzess zzessVar, Object obj) throws Exception {
        return zzfks.zza(zzcsc.zza(this.zza, view, zzessVar));
    }
}
