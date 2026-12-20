package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfmy {
    public static final Charset zza = Charset.forName(C.UTF8_NAME);

    public static zzftu zza(zzftp zzftpVar) {
        zzftr zzftrVarZza = zzftu.zza();
        zzftrVarZza.zza(zzftpVar.zza());
        for (zzfto zzftoVar : zzftpVar.zzc()) {
            zzfts zzftsVarZza = zzftt.zza();
            zzftsVarZza.zza(zzftoVar.zzc().zza());
            zzftsVarZza.zzb(zzftoVar.zzd());
            zzftsVarZza.zzd(zzftoVar.zzf());
            zzftsVarZza.zzc(zzftoVar.zze());
            zzftrVarZza.zzb(zzftsVarZza.zzah());
        }
        return zzftrVarZza.zzah();
    }

    public static void zzb(zzftp zzftpVar) throws GeneralSecurityException {
        int iZza = zzftpVar.zza();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (zzfto zzftoVar : zzftpVar.zzc()) {
            if (zzftoVar.zzd() == zzfte.ENABLED) {
                if (!zzftoVar.zza()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzftoVar.zze())));
                }
                if (zzftoVar.zzf() == zzfui.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzftoVar.zze())));
                }
                if (zzftoVar.zzd() == zzfte.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzftoVar.zze())));
                }
                if (zzftoVar.zze() == iZza) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                z2 &= zzftoVar.zzc().zzd() == zzftb.ASYMMETRIC_PUBLIC;
                i++;
            }
        }
        if (i == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
