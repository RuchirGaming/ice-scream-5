package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzekw implements zzeld<zzelc<Bundle>> {
    private final boolean zza;

    zzekw(zzeqp zzeqpVar) {
        this.zza = zzeqpVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzelc<Bundle>> zza() {
        return zzfks.zza(this.zza ? zzekv.zza : null);
    }
}
