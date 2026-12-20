package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeae implements zzdya<zzddu> {
    private final Context zza;
    private final zzdmy zzb;
    private final zzder zzc;
    private final zzetk zzd;
    private final Executor zze;
    private final zzcct zzf;
    private final zzbls zzg;
    private final boolean zzh = ((Boolean) zzbba.zzc().zzb(zzbfq.zzfT)).booleanValue();

    public zzeae(Context context, zzcct zzcctVar, zzetk zzetkVar, Executor executor, zzder zzderVar, zzdmy zzdmyVar, zzbls zzblsVar) {
        this.zza = context;
        this.zzd = zzetkVar;
        this.zzc = zzderVar;
        this.zze = executor;
        this.zzf = zzcctVar;
        this.zzb = zzdmyVar;
        this.zzg = zzblsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final boolean zza(zzete zzeteVar, zzess zzessVar) {
        zzesx zzesxVar = zzessVar.zzr;
        return (zzesxVar == null || zzesxVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzdya
    public final zzfla<zzddu> zzb(final zzete zzeteVar, final zzess zzessVar) {
        final zzdnc zzdncVar = new zzdnc();
        zzfla<zzddu> zzflaVarZzi = zzfks.zzi(zzfks.zza(null), new zzfjz(this, zzessVar, zzeteVar, zzdncVar) { // from class: com.google.android.gms.internal.ads.zzdzy
            private final zzeae zza;
            private final zzess zzb;
            private final zzete zzc;
            private final zzdnc zzd;

            {
                this.zza = this;
                this.zzb = zzessVar;
                this.zzc = zzeteVar;
                this.zzd = zzdncVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return this.zza.zzc(this.zzb, this.zzc, this.zzd, obj);
            }
        }, this.zze);
        zzflaVarZzi.zze(zzdzz.zza(zzdncVar), this.zze);
        return zzflaVarZzi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzfla zzc(final zzess zzessVar, zzete zzeteVar, zzdnc zzdncVar, Object obj) throws Exception {
        final zzcib zzcibVarZza = this.zzb.zza(this.zzd.zze, zzessVar, zzeteVar.zzb.zzb);
        zzcibVarZza.zzav(zzessVar.zzQ);
        zzdncVar.zza(this.zza, (View) zzcibVarZza);
        zzcde zzcdeVar = new zzcde();
        final zzddv zzddvVarZzc = this.zzc.zzc(new zzctc(zzeteVar, zzessVar, null), new zzddy(new zzead(this.zza, this.zzf, zzcdeVar, zzessVar, zzcibVarZza, this.zzd, this.zzh, this.zzg, null), zzcibVarZza));
        zzcdeVar.zzc(zzddvVarZzc);
        zzddvVarZzc.zzd().zzh(new zzcwz(zzcibVarZza) { // from class: com.google.android.gms.internal.ads.zzeaa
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
        zzddvVarZzc.zzk().zzi(zzcibVarZza, true, this.zzh ? this.zzg : null);
        zzddvVarZzc.zzk();
        zzesx zzesxVar = zzessVar.zzr;
        return zzfks.zzj(zzdmx.zzj(zzcibVarZza, zzesxVar.zzb, zzesxVar.zza), new zzfei(this, zzcibVarZza, zzessVar, zzddvVarZzc) { // from class: com.google.android.gms.internal.ads.zzeab
            private final zzeae zza;
            private final zzcib zzb;
            private final zzess zzc;
            private final zzddv zzd;

            {
                this.zza = this;
                this.zzb = zzcibVarZza;
                this.zzc = zzessVar;
                this.zzd = zzddvVarZzc;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj2) {
                zzcib zzcibVar = this.zzb;
                zzess zzessVar2 = this.zzc;
                zzddv zzddvVar = this.zzd;
                if (zzessVar2.zzH) {
                    zzcibVar.zzau();
                }
                zzcibVar.zzL();
                zzcibVar.onPause();
                return zzddvVar.zzh();
            }
        }, this.zze);
    }
}
