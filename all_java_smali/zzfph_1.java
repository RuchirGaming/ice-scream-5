package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfph {

    @Deprecated
    public static final zzful zza;

    @Deprecated
    public static final zzful zzb;

    @Deprecated
    public static final zzful zzc;

    static {
        new zzfpg();
        zzful zzfulVarZzc = zzful.zzc();
        zza = zzfulVarZzc;
        zzb = zzfulVarZzc;
        zzc = zzfulVarZzc;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzfmx.zze(new zzfpk());
        zzfmx.zzc(new zzfpg(), true);
        zzfmx.zzc(new zzfpd(), true);
    }
}
