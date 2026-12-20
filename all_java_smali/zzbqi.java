package com.google.android.gms.internal.ads;

import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzbqi<I, O> implements zzbpu<I, O> {
    private final zzbpw<O> zza;
    private final zzbpx<I> zzb;
    private final zzbpq zzc;
    private final String zzd;

    zzbqi(zzbpq zzbpqVar, String str, zzbpx<I> zzbpxVar, zzbpw<O> zzbpwVar) {
        this.zzc = zzbpqVar;
        this.zzd = str;
        this.zzb = zzbpxVar;
        this.zza = zzbpwVar;
    }

    static /* synthetic */ void zzc(zzbqi zzbqiVar, zzbpk zzbpkVar, zzbpr zzbprVar, Object obj, zzcde zzcdeVar) {
        try {
            com.google.android.gms.ads.internal.zzs.zzc();
            String string = UUID.randomUUID().toString();
            zzblo.zzp.zzb(string, new zzbqh(zzbqiVar, zzbpkVar, zzcdeVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", zzbqiVar.zzb.zzb(obj));
            zzbprVar.zzr(zzbqiVar.zzd, jSONObject);
        } catch (Exception e) {
            try {
                zzcdeVar.zzd(e);
                com.google.android.gms.ads.internal.util.zze.zzg("Unable to invokeJavascript", e);
            } finally {
                zzbpkVar.zza();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjz
    public final zzfla<O> zza(I i) throws Exception {
        return zzb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final zzfla<O> zzb(I i) {
        zzcde zzcdeVar = new zzcde();
        zzbpk zzbpkVarZzb = this.zzc.zzb(null);
        zzbpkVarZzb.zze(new zzbqf(this, zzbpkVarZzb, i, zzcdeVar), new zzbqg(this, zzcdeVar, zzbpkVarZzb));
        return zzcdeVar;
    }
}
