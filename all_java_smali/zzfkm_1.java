package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzfkm<V> extends zzfkn<V> {
    private final zzfla<V> zza;

    protected zzfkm(zzfla<V> zzflaVar) {
        if (zzflaVar == null) {
            throw null;
        }
        this.zza = zzflaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfkl, com.google.android.gms.internal.ads.zzfgq
    protected final /* bridge */ /* synthetic */ Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfkn, com.google.android.gms.internal.ads.zzfkl
    protected final /* bridge */ /* synthetic */ Future zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfkn
    protected final zzfla<V> zzc() {
        return this.zza;
    }
}
