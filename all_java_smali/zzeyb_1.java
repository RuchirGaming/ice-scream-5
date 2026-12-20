package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeyb implements zzexv {
    private final zzeyf zza;
    private final zzeyd zzb;
    private final zzexs zzc;

    public zzeyb(zzexs zzexsVar, zzeyf zzeyfVar, zzeyd zzeydVar, byte[] bArr) {
        this.zzc = zzexsVar;
        this.zza = zzeyfVar;
        this.zzb = zzeydVar;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final void zza(zzexu zzexuVar) {
        this.zzc.zza(zzb(zzexuVar));
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final String zzb(zzexu zzexuVar) {
        zzeyf zzeyfVar = this.zza;
        Map<String, String> mapZzj = zzexuVar.zzj();
        this.zzb.zza(mapZzj);
        return zzeyfVar.zza(mapZzj);
    }
}
