package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzebp {
    private final zzetx zza;
    private final zzdni zzb;
    private final zzdpn zzc;
    private final zzexv zzd;

    public zzebp(zzetx zzetxVar, zzdni zzdniVar, zzdpn zzdpnVar, zzexv zzexvVar) {
        this.zza = zzetxVar;
        this.zzb = zzdniVar;
        this.zzc = zzdpnVar;
        this.zzd = zzexvVar;
    }

    public final void zza(zzesv zzesvVar, zzess zzessVar, int i, @Nullable zzdye zzdyeVar, long j) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
            zzexu zzexuVarZza = zzexu.zza("adapter_status");
            zzexuVarZza.zzh(zzesvVar);
            zzexuVarZza.zzi(zzessVar);
            zzexuVarZza.zzc("adapter_l", String.valueOf(j));
            zzexuVarZza.zzc("sc", Integer.toString(i));
            if (zzdyeVar != null) {
                zzexuVarZza.zzc("arec", Integer.toString(zzdyeVar.zzb().zza));
                String strZza = this.zza.zza(zzdyeVar.getMessage());
                if (strZza != null) {
                    zzexuVarZza.zzc("areec", strZza);
                }
            }
            zzdnh zzdnhVarZzd = this.zzb.zzd(zzessVar.zzs);
            if (zzdnhVarZzd != null) {
                zzexuVarZza.zzc("ancn", zzdnhVarZzd.zza);
                zzbty zzbtyVar = zzdnhVarZzd.zzb;
                if (zzbtyVar != null) {
                    zzexuVarZza.zzc("adapter_v", zzbtyVar.toString());
                }
                zzbty zzbtyVar2 = zzdnhVarZzd.zzc;
                if (zzbtyVar2 != null) {
                    zzexuVarZza.zzc("adapter_sv", zzbtyVar2.toString());
                }
            }
            this.zzd.zza(zzexuVarZza);
            return;
        }
        zzdpm zzdpmVarZza = this.zzc.zza();
        zzdpmVarZza.zza(zzesvVar);
        zzdpmVarZza.zzb(zzessVar);
        zzdpmVarZza.zzc(Constants.ParametersKeys.ACTION, "adapter_status");
        zzdpmVarZza.zzc("adapter_l", String.valueOf(j));
        zzdpmVarZza.zzc("sc", Integer.toString(i));
        if (zzdyeVar != null) {
            zzdpmVarZza.zzc("arec", Integer.toString(zzdyeVar.zzb().zza));
            String strZza2 = this.zza.zza(zzdyeVar.getMessage());
            if (strZza2 != null) {
                zzdpmVarZza.zzc("areec", strZza2);
            }
        }
        zzdnh zzdnhVarZzd2 = this.zzb.zzd(zzessVar.zzs);
        if (zzdnhVarZzd2 != null) {
            zzdpmVarZza.zzc("ancn", zzdnhVarZzd2.zza);
            zzbty zzbtyVar3 = zzdnhVarZzd2.zzb;
            if (zzbtyVar3 != null) {
                zzdpmVarZza.zzc("adapter_v", zzbtyVar3.toString());
            }
            zzbty zzbtyVar4 = zzdnhVarZzd2.zzc;
            if (zzbtyVar4 != null) {
                zzdpmVarZza.zzc("adapter_sv", zzbtyVar4.toString());
            }
        }
        zzdpmVarZza.zzd();
    }
}
