package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class zzdwm implements Callable {
    private final zzdwk zza;

    private zzdwm(zzdwk zzdwkVar) {
        this.zza = zzdwkVar;
    }

    static Callable zza(zzdwk zzdwkVar) {
        return new zzdwm(zzdwkVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zza.getWritableDatabase();
    }
}
