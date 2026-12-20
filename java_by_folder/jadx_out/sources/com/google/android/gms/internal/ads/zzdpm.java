package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpm {
    final /* synthetic */ zzdpn zza;
    private final Map<String, String> zzb = new ConcurrentHashMap();

    zzdpm(zzdpn zzdpnVar) {
        this.zza = zzdpnVar;
    }

    static /* synthetic */ zzdpm zzg(zzdpm zzdpmVar) {
        zzdpmVar.zzb.putAll(zzdpmVar.zza.zzc);
        return zzdpmVar;
    }

    public final zzdpm zza(zzesv zzesvVar) {
        this.zzb.put("gqi", zzesvVar.zzb);
        return this;
    }

    public final zzdpm zzb(zzess zzessVar) {
        this.zzb.put("aai", zzessVar.zzv);
        return this;
    }

    public final zzdpm zzc(String str, String str2) {
        this.zzb.put(str, str2);
        return this;
    }

    public final void zzd() {
        this.zza.zzb.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzdpl
            private final zzdpm zza;

            {
                this.zza = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzf();
            }
        });
    }

    public final String zze() {
        return this.zza.zza.zzc(this.zzb);
    }

    final /* synthetic */ void zzf() {
        this.zza.zza.zzb(this.zzb);
    }
}
