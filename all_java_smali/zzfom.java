package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfom implements zzfmp<zzflx, zzflx> {
    private static final Logger zza = Logger.getLogger(zzfom.class.getName());

    zzfom() {
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final /* bridge */ /* synthetic */ zzflx zza(zzfmo<zzflx> zzfmoVar) throws GeneralSecurityException {
        return new zzfol(zzfmoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzflx> zzb() {
        return zzflx.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzflx> zzc() {
        return zzflx.class;
    }
}
