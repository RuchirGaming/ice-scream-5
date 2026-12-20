package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzctc {
    private final zzete zza;
    private final zzess zzb;
    private final String zzc;

    public zzctc(zzete zzeteVar, zzess zzessVar, String str) {
        this.zza = zzeteVar;
        this.zzb = zzessVar;
        this.zzc = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public final zzete zza() {
        return this.zza;
    }

    public final zzess zzb() {
        return this.zzb;
    }

    public final zzesv zzc() {
        return this.zza.zzb.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }
}
