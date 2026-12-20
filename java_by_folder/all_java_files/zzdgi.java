package com.google.android.gms.internal.ads;

import com.tapjoy.TapjoyConstants;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdgi implements zzgdq<zzase> {
    private final zzgeb<zzcct> zza;
    private final zzgeb<String> zzb;

    public zzdgi(zzgeb<zzcct> zzgebVar, zzgeb<String> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcct zzcctVarZza = ((zzckn) this.zza).zza();
        com.google.android.gms.ads.internal.zzs.zzc();
        return new zzase(UUID.randomUUID().toString(), zzcctVarZza, TapjoyConstants.TJC_PLUGIN_NATIVE, new JSONObject(), false, true);
    }
}
