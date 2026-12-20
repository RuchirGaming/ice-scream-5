package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfos {

    @Deprecated
    public static final zzful zza;

    @Deprecated
    public static final zzful zzb;

    @Deprecated
    public static final zzful zzc;

    static {
        new zzfor();
        new zzfop();
        zza = zzful.zzc();
        zzb = zzful.zzc();
        zzc = zzful.zzc();
        try {
            zzfmx.zze(new zzfou());
            zzfmx.zze(new zzfox());
            zzfmz.zza();
            zzfmx.zzd(new zzfop(), new zzfor(), true);
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
