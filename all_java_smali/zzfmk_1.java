package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
@Deprecated
public final class zzfmk {
    @Deprecated
    public static final zzfmg zza(byte[] bArr) throws GeneralSecurityException {
        try {
            zzftp zzftpVarZze = zzftp.zze(bArr, zzfxy.zza());
            for (zzfto zzftoVar : zzftpVarZze.zzc()) {
                if (zzftoVar.zzc().zzd() == zzftb.UNKNOWN_KEYMATERIAL || zzftoVar.zzc().zzd() == zzftb.SYMMETRIC || zzftoVar.zzc().zzd() == zzftb.ASYMMETRIC_PRIVATE) {
                    throw new GeneralSecurityException("keyset contains secret key material");
                }
            }
            return zzfmg.zza(zzftpVarZze);
        } catch (zzfyy unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }
}
