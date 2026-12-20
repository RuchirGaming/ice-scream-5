package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfgc extends zzfgf<Map.Entry> {
    final /* synthetic */ zzfgj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfgc(zzfgj zzfgjVar) {
        super(zzfgjVar, null);
        this.zza = zzfgjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfgf
    final /* bridge */ /* synthetic */ Map.Entry zza(int i) {
        return new zzfgh(this.zza, i);
    }
}
