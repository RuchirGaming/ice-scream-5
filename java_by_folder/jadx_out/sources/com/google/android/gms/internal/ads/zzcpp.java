package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcpp {
    private final zzexv zza;
    private final zzdpn zzb;
    private final zzete zzc;

    public zzcpp(zzdpn zzdpnVar, zzete zzeteVar, zzexv zzexvVar) {
        this.zza = zzexvVar;
        this.zzb = zzdpnVar;
        this.zzc = zzeteVar;
    }

    private static String zzb(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return "h";
        }
        if (i2 == 1) {
            return "bb";
        }
        if (i2 == 2) {
            return "cc";
        }
        if (i2 != 3) {
            return i2 != 4 ? "u" : "ac";
        }
        return "cb";
    }

    public final void zza(long j, int i) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
            zzexv zzexvVar = this.zza;
            zzexu zzexuVarZza = zzexu.zza("ad_closed");
            zzexuVarZza.zzh(this.zzc.zzb.zzb);
            zzexuVarZza.zzc("show_time", String.valueOf(j));
            zzexuVarZza.zzc("ad_format", "app_open_ad");
            zzexuVarZza.zzc("acr", zzb(i));
            zzexvVar.zza(zzexuVarZza);
            return;
        }
        zzdpm zzdpmVarZza = this.zzb.zza();
        zzdpmVarZza.zza(this.zzc.zzb.zzb);
        zzdpmVarZza.zzc(Constants.ParametersKeys.ACTION, "ad_closed");
        zzdpmVarZza.zzc("show_time", String.valueOf(j));
        zzdpmVarZza.zzc("ad_format", "app_open_ad");
        zzdpmVarZza.zzc("acr", zzb(i));
        zzdpmVarZza.zzd();
    }
}
