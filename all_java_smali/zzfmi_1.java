package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfmi {
    private static final CopyOnWriteArrayList<zzfmh> zza = new CopyOnWriteArrayList<>();

    public static zzfmh zza(String str) throws GeneralSecurityException {
        for (zzfmh zzfmhVar : zza) {
            if (zzfmhVar.zza()) {
                return zzfmhVar;
            }
        }
        String strValueOf = String.valueOf(str);
        throw new GeneralSecurityException(strValueOf.length() != 0 ? "No KMS client does support: ".concat(strValueOf) : new String("No KMS client does support: "));
    }
}
