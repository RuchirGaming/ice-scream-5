package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdzb implements zzdya<zzcqo> {
    private final zzcrl zza;
    private final Context zzb;
    private final zzdmy zzc;
    private final zzetk zzd;
    private final Executor zze;
    private final zzfei<zzess, com.google.android.gms.ads.internal.util.zzau> zzf;

    public zzdzb(zzcrl zzcrlVar, Context context, Executor executor, zzdmy zzdmyVar, zzetk zzetkVar, zzfei<zzess, com.google.android.gms.ads.internal.util.zzau> zzfeiVar) {
        this.zzb = context;
        this.zza = zzcrlVar;
        this.zze = executor;
        this.zzc = zzdmyVar;
        this.zzd = zzetkVar;
        this.zzf = zzfeiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final boolean zza(zzete zzeteVar, zzess zzessVar) {
        zzesx zzesxVar = zzessVar.zzr;
        return (zzesxVar == null || zzesxVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final zzfla<zzcqo> zzb(final zzete zzeteVar, final zzess zzessVar) {
        return zzfks.zzi(zzfks.zza(null), new zzfjz(this, zzeteVar, zzessVar) { // from class: com.google.android.gms.internal.ads.zzdyv
            private final zzdzb zza;
            private final zzete zzb;
            private final zzess zzc;

            {
                this.zza = this;
                this.zzb = zzeteVar;
                this.zzc = zzessVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return this.zza.zzd(this.zzb, this.zzc, obj);
            }
        }, this.zze);
    }

    final /* synthetic */ void zzc(zzcib zzcibVar) {
        zzcibVar.zzL();
        zzcix zzcixVarZzh = zzcibVar.zzh();
        zzbey zzbeyVar = this.zzd.zza;
        if (zzbeyVar == null || zzcixVarZzh == null) {
            return;
        }
        zzcixVarZzh.zzc(zzbeyVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzfla zzd(zzete zzeteVar, zzess zzessVar, Object obj) throws Exception {
        View zzdnbVar;
        zzazx zzazxVarZzb = zzeto.zzb(this.zzb, zzessVar.zzt);
        final zzcib zzcibVarZza = this.zzc.zza(zzazxVarZzb, zzessVar, zzeteVar.zzb.zzb);
        zzcibVarZza.zzav(zzessVar.zzQ);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfg)).booleanValue() && zzessVar.zzab) {
            zzdnbVar = zzcsc.zza(this.zzb, (View) zzcibVarZza, zzessVar);
        } else {
            zzdnbVar = new zzdnb(this.zzb, (View) zzcibVarZza, this.zzf.apply(zzessVar));
        }
        final zzcqp zzcqpVarZzd = this.zza.zzd(new zzctc(zzeteVar, zzessVar, null), new zzcqv(zzdnbVar, zzcibVarZza, zzdyw.zzb(zzcibVarZza), zzeto.zzc(zzazxVarZzb)));
        zzcqpVarZzd.zzi().zzi(zzcibVarZza, false, null);
        zzcqpVarZzd.zzd().zzh(new zzcwz(zzcibVarZza) { // from class: com.google.android.gms.internal.ads.zzdyx
            private final zzcib zza;

            {
                this.zza = zzcibVarZza;
            }

            @Override // com.google.android.gms.internal.ads.zzcwz
            public final void zzbz() {
                zzcib zzcibVar = this.zza;
                if (zzcibVar.zzR() != null) {
                    zzcibVar.zzR().zzh();
                }
            }
        }, zzccz.zzf);
        zzcqpVarZzd.zzi();
        zzesx zzesxVar = zzessVar.zzr;
        zzfla<?> zzflaVarZzj = zzdmx.zzj(zzcibVarZza, zzesxVar.zzb, zzesxVar.zza);
        if (zzessVar.zzH) {
            zzflaVarZzj.zze(zzdyy.zza(zzcibVarZza), this.zze);
        }
        zzflaVarZzj.zze(new Runnable(this, zzcibVarZza) { // from class: com.google.android.gms.internal.ads.zzdyz
            private final zzdzb zza;
            private final zzcib zzb;

            {
                this.zza = this;
                this.zzb = zzcibVarZza;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc(this.zzb);
            }
        }, this.zze);
        return zzfks.zzj(zzflaVarZzj, new zzfei(zzcqpVarZzd) { // from class: com.google.android.gms.internal.ads.zzdza
            private final zzcqp zza;

            {
                this.zza = zzcqpVarZzd;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj2) {
                return this.zza.zzh();
            }
        }, zzccz.zzf);
    }
}
