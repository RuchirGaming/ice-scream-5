package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdum implements zzdun {
    private final Map<String, zzgeb<zzdun>> zza;
    private final zzflb zzb;
    private final zzcyx zzc;

    public zzdum(Map<String, zzgeb<zzdun>> map, zzflb zzflbVar, zzcyx zzcyxVar) {
        this.zza = map;
        this.zzb = zzflbVar;
        this.zzc = zzcyxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdun
    public final zzfla<zzete> zza(final zzbxf zzbxfVar) {
        this.zzc.zzj(zzbxfVar);
        zzfla<zzete> zzflaVarZzc = zzfks.zzc(new zzdsp(3));
        for (String str : ((String) zzbba.zzc().zzb(zzbfq.zzfw)).split(",")) {
            final zzgeb<zzdun> zzgebVar = this.zza.get(str.trim());
            if (zzgebVar != null) {
                zzflaVarZzc = zzfks.zzg(zzflaVarZzc, zzdsp.class, new zzfjz(zzgebVar, zzbxfVar) { // from class: com.google.android.gms.internal.ads.zzduk
                    private final zzgeb zza;
                    private final zzbxf zzb;

                    {
                        this.zza = zzgebVar;
                        this.zzb = zzbxfVar;
                    }

                    @Override // com.google.android.gms.internal.ads.zzfjz
                    public final zzfla zza(Object obj) {
                        zzgeb zzgebVar2 = this.zza;
                        return ((zzdun) zzgebVar2.zzb()).zza(this.zzb);
                    }
                }, this.zzb);
            }
        }
        zzfks.zzp(zzflaVarZzc, new zzdul(this), zzccz.zzf);
        return zzflaVarZzc;
    }
}
