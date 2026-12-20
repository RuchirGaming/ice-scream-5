package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdzl implements zzdyi<zzcqo, zzbtl, zzdzw> {
    private final Context zza;
    private final zzcrl zzb;
    private View zzc;
    private zzbrn zzd;

    public zzdzl(Context context, zzcrl zzcrlVar) {
        this.zza = context;
        this.zzb = zzcrlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzbtl, zzdzw> zzdydVar) throws zzetp {
        try {
            zzdydVar.zzb.zzo(zzessVar.zzT);
            zzdzj zzdzjVar = null;
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) {
                zzdydVar.zzb.zzq(zzessVar.zzO, zzessVar.zzu.toString(), zzeteVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzdzk(this, zzdydVar, zzdzjVar), (zzbrk) zzdydVar.zzc, zzeteVar.zza.zza.zze);
            } else {
                zzdydVar.zzb.zzi(zzessVar.zzO, zzessVar.zzu.toString(), zzeteVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzdzk(this, zzdydVar, zzdzjVar), (zzbrk) zzdydVar.zzc, zzeteVar.zza.zza.zze);
            }
        } catch (RemoteException e) {
            throw new zzetp(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzcqo zzb(zzete zzeteVar, final zzess zzessVar, final zzdyd zzdydVar) throws zzetp, zzebr {
        final View view;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) {
            try {
                view = (View) ObjectWrapper.unwrap(this.zzd.zze());
                boolean zZzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzetp(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        view = (View) zzfks.zzi(zzfks.zza(null), new zzfjz(this, view, zzessVar) { // from class: com.google.android.gms.internal.ads.zzdzi
                            private final zzdzl zza;
                            private final View zzb;
                            private final zzess zzc;

                            {
                                this.zza = this;
                                this.zzb = view;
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
            view = this.zzc;
        }
        zzcqp zzcqpVarZzd = this.zzb.zzd(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzcqv(view, null, new zzcsl(zzdydVar) { // from class: com.google.android.gms.internal.ads.zzdzh
            private final zzdyd zza;

            {
                this.zza = zzdydVar;
            }

            @Override // com.google.android.gms.internal.ads.zzcsl
            public final zzbdj zza() throws zzetp {
                try {
                    return ((zzbtl) this.zza.zzb).zzh();
                } catch (RemoteException e3) {
                    throw new zzetp(e3);
                }
            }
        }, zzessVar.zzt.get(0)));
        zzcqpVarZzd.zzj().zza(view);
        ((zzdzw) zzdydVar.zzc).zzc(zzcqpVarZzd.zzg());
        return zzcqpVarZzd.zzh();
    }

    final /* synthetic */ zzfla zzc(View view, zzess zzessVar, Object obj) throws Exception {
        return zzfks.zza(zzcsc.zza(this.zza, view, zzessVar));
    }
}
