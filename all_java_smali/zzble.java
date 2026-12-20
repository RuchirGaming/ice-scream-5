package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzble implements zzblp<zzcib> {
    zzble() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzcib zzcibVar, Map map) {
        JSONObject jSONObjectZzc;
        zzcib zzcibVar2 = zzcibVar;
        zzbhw zzbhwVarZzaq = zzcibVar2.zzaq();
        if (zzbhwVarZzaq == null || (jSONObjectZzc = zzbhwVarZzaq.zzc()) == null) {
            zzcibVar2.zzd("nativeAdViewSignalsReady", new JSONObject());
        } else {
            zzcibVar2.zzd("nativeAdViewSignalsReady", jSONObjectZzc);
        }
    }
}
