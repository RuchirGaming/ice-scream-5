package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfpe extends zzfme<zzfmj, zzfsr> {
    zzfpe(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.ads.zzfme
    public final /* bridge */ /* synthetic */ zzfmj zzb(zzfsr zzfsrVar) throws GeneralSecurityException {
        zzfsr zzfsrVar2 = zzfsrVar;
        zzfso zzfsoVarZza = zzfsrVar2.zzc().zza();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzfsrVar2.zzd().zzz(), "HMAC");
        int iZzc = zzfsrVar2.zzc().zzc();
        zzfso zzfsoVar = zzfso.UNKNOWN_HASH;
        int iOrdinal = zzfsoVarZza.ordinal();
        if (iOrdinal == 1) {
            return new zzfwd(new zzfwc("HMACSHA1", secretKeySpec), iZzc);
        }
        if (iOrdinal == 2) {
            return new zzfwd(new zzfwc("HMACSHA384", secretKeySpec), iZzc);
        }
        if (iOrdinal == 3) {
            return new zzfwd(new zzfwc("HMACSHA256", secretKeySpec), iZzc);
        }
        if (iOrdinal == 4) {
            return new zzfwd(new zzfwc("HMACSHA512", secretKeySpec), iZzc);
        }
        if (iOrdinal == 5) {
            return new zzfwd(new zzfwc("HMACSHA224", secretKeySpec), iZzc);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
