package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfoy {
    public static void zza(zzfsb zzfsbVar) throws GeneralSecurityException {
        zzfvm.zzd(zzc(zzfsbVar.zza().zza()));
        zzb(zzfsbVar.zza().zzc());
        if (zzfsbVar.zzd() == zzfrs.UNKNOWN_FORMAT) {
            throw new GeneralSecurityException("unknown EC point format");
        }
        zzfmx.zzg(zzfsbVar.zzc().zza());
    }

    public static String zzb(zzfso zzfsoVar) throws NoSuchAlgorithmException {
        zzfrs zzfrsVar = zzfrs.UNKNOWN_FORMAT;
        zzfsm zzfsmVar = zzfsm.UNKNOWN_CURVE;
        zzfso zzfsoVar2 = zzfso.UNKNOWN_HASH;
        int iOrdinal = zzfsoVar.ordinal();
        if (iOrdinal == 1) {
            return "HmacSha1";
        }
        if (iOrdinal == 2) {
            return "HmacSha384";
        }
        if (iOrdinal == 3) {
            return "HmacSha256";
        }
        if (iOrdinal == 4) {
            return "HmacSha512";
        }
        if (iOrdinal == 5) {
            return "HmacSha224";
        }
        String strValueOf = String.valueOf(zzfsoVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("hash unsupported for HMAC: ");
        sb.append(strValueOf);
        throw new NoSuchAlgorithmException(sb.toString());
    }

    public static int zzc(zzfsm zzfsmVar) throws GeneralSecurityException {
        zzfrs zzfrsVar = zzfrs.UNKNOWN_FORMAT;
        zzfsm zzfsmVar2 = zzfsm.UNKNOWN_CURVE;
        zzfso zzfsoVar = zzfso.UNKNOWN_HASH;
        int iOrdinal = zzfsmVar.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(zzfsmVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
                sb.append("unknown curve type: ");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return i;
    }

    public static int zzd(zzfrs zzfrsVar) throws GeneralSecurityException {
        zzfrs zzfrsVar2 = zzfrs.UNKNOWN_FORMAT;
        zzfsm zzfsmVar = zzfsm.UNKNOWN_CURVE;
        zzfso zzfsoVar = zzfso.UNKNOWN_HASH;
        int iOrdinal = zzfrsVar.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(zzfrsVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
                sb.append("unknown point format: ");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return i;
    }
}
