package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzegg implements zzeld<zzegh> {
    private final Clock zza;
    private final zzetk zzb;

    zzegg(Clock clock, zzetk zzetkVar) {
        this.zza = clock;
        this.zzb = zzetkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzegh> zza() {
        return zzfks.zza(new zzegh(this.zzb, this.zza.currentTimeMillis()));
    }
}
