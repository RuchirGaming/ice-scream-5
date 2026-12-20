package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebv implements zzdyi<zzdmb, zzeub, zzdzw> {
    private final Context zza;
    private final Executor zzb;
    private final zzdmg zzc;

    public zzebv(Context context, Executor executor, zzdmg zzdmgVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdmgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzeub, zzdzw> zzdydVar) throws zzetp {
        try {
            zzetk zzetkVar = zzeteVar.zza.zza;
            if (zzetkVar.zzo.zza == 3) {
                zzdydVar.zzb.zzx(this.zza, zzetkVar.zzd, zzessVar.zzu.toString(), (zzbrk) zzdydVar.zzc);
            } else {
                zzdydVar.zzb.zzv(this.zza, zzetkVar.zzd, zzessVar.zzu.toString(), (zzbrk) zzdydVar.zzc);
            }
        } catch (Exception e) {
            String strValueOf = String.valueOf(zzdydVar.zza);
            com.google.android.gms.ads.internal.util.zze.zzj(strValueOf.length() != 0 ? "Fail to load ad from adapter ".concat(strValueOf) : new String("Fail to load ad from adapter "), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzdmb zzb(zzete zzeteVar, zzess zzessVar, final zzdyd zzdydVar) throws zzetp, zzebr {
        zzdmc zzdmcVarZze = this.zzc.zze(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzdmd(new zzdez(zzdydVar) { // from class: com.google.android.gms.internal.ads.zzebu
            private final zzdyd zza;

            {
                this.zza = zzdydVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.internal.ads.zzdez
            public final void zza(boolean z, Context context) throws zzdey {
                zzdyd zzdydVar2 = this.zza;
                try {
                    ((zzeub) zzdydVar2.zzb).zzs(z);
                    ((zzeub) zzdydVar2.zzb).zzw(context);
                } catch (zzetp e) {
                    throw new zzdey(e.getCause());
                }
            }
        }));
        zzdmcVarZze.zza().zzh(new zzcof((zzeub) zzdydVar.zzb), this.zzb);
        ((zzdzw) zzdydVar.zzc).zzc(zzdmcVarZze.zzm());
        return zzdmcVarZze.zzh();
    }
}
