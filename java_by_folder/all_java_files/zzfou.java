package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfou implements zzfmp<zzfly, zzfly> {
    private static final Logger zza = Logger.getLogger(zzfou.class.getName());

    zzfou() {
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final /* bridge */ /* synthetic */ zzfly zza(zzfmo<zzfly> zzfmoVar) throws GeneralSecurityException {
        return new zzfot(zzfmoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzfly> zzb() {
        return zzfly.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzfly> zzc() {
        return zzfly.class;
    }
}
