package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfnc implements zzfmp<zzflu, zzflu> {
    private static final Logger zza = Logger.getLogger(zzfnc.class.getName());

    zzfnc() {
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final /* bridge */ /* synthetic */ zzflu zza(zzfmo<zzflu> zzfmoVar) throws GeneralSecurityException {
        return new zzfnb(zzfmoVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzflu> zzb() {
        return zzflu.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfmp
    public final Class<zzflu> zzc() {
        return zzflu.class;
    }
}
