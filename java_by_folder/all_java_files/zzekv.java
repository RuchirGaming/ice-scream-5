package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzekv implements zzelc {
    static final zzelc zza = new zzekv();

    private zzekv() {
    }

    @Override // com.google.android.gms.internal.ads.zzelc
    public final void zzd(Object obj) {
        ((Bundle) obj).putBoolean("sdk_prefetch", true);
    }
}
