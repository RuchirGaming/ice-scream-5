package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdyt implements zzdya<zzcpx> {
    private final zzcpr zza;
    private final Context zzb;
    private final zzdmy zzc;
    private final Executor zzd;

    public zzdyt(zzcpr zzcprVar, Context context, Executor executor, zzdmy zzdmyVar) {
        this.zzb = context;
        this.zza = zzcprVar;
        this.zzd = executor;
        this.zzc = zzdmyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final boolean zza(zzete zzeteVar, zzess zzessVar) {
        zzesx zzesxVar = zzessVar.zzr;
        return (zzesxVar == null || zzesxVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final zzfla<zzcpx> zzb(final zzete zzeteVar, final zzess zzessVar) {
        return zzfks.zzi(zzfks.zza(null), new zzfjz(this, zzeteVar, zzessVar) { // from class: com.google.android.gms.internal.ads.zzdyq
            private final zzdyt zza;
            private final zzete zzb;
            private final zzess zzc;

            {
                this.zza = this;
                this.zzb = zzeteVar;
                this.zzc = zzessVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return this.zza.zzc(this.zzb, this.zzc, obj);
            }
        }, this.zzd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzfla zzc(zzete zzeteVar, zzess zzessVar, Object obj) throws Exception {
        zzazx zzazxVarZzb = zzeto.zzb(this.zzb, zzessVar.zzt);
        final zzcib zzcibVarZza = this.zzc.zza(zzazxVarZzb, zzessVar, zzeteVar.zzb.zzb);
        final zzcpk zzcpkVarZze = this.zza.zze(new zzctc(zzeteVar, zzessVar, null), new zzcpl((View) zzcibVarZza, zzcibVarZza, zzeto.zzc(zzazxVarZzb), zzessVar.zzU, zzessVar.zzY, zzessVar.zzJ));
        zzcpkVarZze.zzi().zzi(zzcibVarZza, false, null);
        zzcpkVarZze.zzd().zzh(new zzcwz(zzcibVarZza) { // from class: com.google.android.gms.internal.ads.zzdyr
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
        zzcpkVarZze.zzi();
        zzesx zzesxVar = zzessVar.zzr;
        return zzfks.zzj(zzdmx.zzj(zzcibVarZza, zzesxVar.zzb, zzesxVar.zza), new zzfei(zzcpkVarZze) { // from class: com.google.android.gms.internal.ads.zzdys
            private final zzcpk zza;

            {
                this.zza = zzcpkVarZze;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj2) {
                return this.zza.zzh();
            }
        }, zzccz.zzf);
    }
}
