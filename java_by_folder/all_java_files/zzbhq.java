package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbhq {
    private static final AtomicReference<zzbhp> zzb = new AtomicReference<>();
    static final AtomicBoolean zza = new AtomicBoolean();

    static zzbhp zza() {
        return zzb.get();
    }

    public static void zzb(zzbhp zzbhpVar) {
        zzb.set(zzbhpVar);
    }
}
