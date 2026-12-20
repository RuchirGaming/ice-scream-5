package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfz {
    static zzflz zza;

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0035 A[EXC_TOP_SPLITTER, PHI: r0
      0x0035: PHI (r0v7 java.lang.String) = (r0v5 java.lang.String), (r0v3 java.lang.String) binds: [B:16:0x0033, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6 A[SYNTHETIC] */
    static boolean zza(zzfy zzfyVar) throws IllegalAccessException, GeneralSecurityException, InvocationTargetException {
        Method methodZzp;
        zzflz zzflzVarZza;
        if (zza != null) {
            return true;
        }
        String str = (String) zzbba.zzc().zzb(zzbfq.zzbJ);
        if (str == null || str.length() == 0) {
            str = null;
            if (zzfyVar != null && (methodZzp = zzfyVar.zzp("wCJZ843zNtSkKMoGSMKdcpsu6ggFXNA5rmM9kRCtd4jNPRIXc7Yg/+6vw3D1/ShN", "fqoL5OqbNwpX0+STfRhZkkeT0CV4fkIJkgX1nxTEgm8=")) != null) {
                str = (String) methodZzp.invoke(null, new Object[0]);
            }
            if (str != null) {
                try {
                    zzfmg zzfmgVarZza = zzfmk.zza(zzdx.zzb(str, true));
                    for (zzftk zzftkVar : zzfos.zza.zza()) {
                        if (!zzftkVar.zzc().isEmpty()) {
                            throw new GeneralSecurityException("Missing type_url.");
                        }
                        if (!zzftkVar.zza().isEmpty()) {
                            throw new GeneralSecurityException("Missing primitive_name.");
                        }
                        if (!zzftkVar.zzf().isEmpty()) {
                            throw new GeneralSecurityException("Missing catalogue_name.");
                        }
                        if (zzftkVar.zzf().equals("TinkAead") && !zzftkVar.zzf().equals("TinkMac") && !zzftkVar.zzf().equals("TinkHybridDecrypt") && !zzftkVar.zzf().equals("TinkHybridEncrypt") && !zzftkVar.zzf().equals("TinkPublicKeySign") && !zzftkVar.zzf().equals("TinkPublicKeyVerify") && !zzftkVar.zzf().equals("TinkStreamingAead") && !zzftkVar.zzf().equals("TinkDeterministicAead")) {
                            zzflv<?> zzflvVarZza = zzfmx.zza(zzftkVar.zzf());
                            zzfmx.zze(zzflvVarZza.zza());
                            zzftkVar.zzc();
                            zzftkVar.zza();
                            zzftkVar.zzd();
                            zzfmx.zzb(zzflvVarZza.zzb(), zzftkVar.zze());
                        }
                    }
                    zzflzVarZza = zzfov.zza(zzfmgVarZza);
                    zza = zzflzVarZza;
                    if (zzflzVarZza != null) {
                        return true;
                    }
                } catch (IllegalArgumentException | GeneralSecurityException unused) {
                }
            }
        } else {
            zzfmg zzfmgVarZza2 = zzfmk.zza(zzdx.zzb(str, true));
            while (r0.hasNext()) {
                if (!zzftkVar.zzc().isEmpty()) {
                    throw new GeneralSecurityException("Missing type_url.");
                }
                if (!zzftkVar.zza().isEmpty()) {
                    throw new GeneralSecurityException("Missing primitive_name.");
                }
                if (!zzftkVar.zzf().isEmpty()) {
                    throw new GeneralSecurityException("Missing catalogue_name.");
                }
                if (zzftkVar.zzf().equals("TinkAead")) {
                }
            }
            zzflzVarZza = zzfov.zza(zzfmgVarZza2);
            zza = zzflzVarZza;
            if (zzflzVarZza != null) {
                return true;
            }
        }
        return false;
    }
}
