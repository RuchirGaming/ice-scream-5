package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzahl implements zzaft {
    protected zzahl() {
    }

    @Override // com.google.android.gms.internal.ads.zzaft
    public final zzagf zza(Looper looper, Handler.Callback callback) {
        return new zzaho(new Handler(looper, callback));
    }
}
