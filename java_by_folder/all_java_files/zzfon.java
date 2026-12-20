package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfon extends zzfme<zzfly, zzfse> {
    zzfon(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.ads.zzfme
    public final /* bridge */ /* synthetic */ zzfly zzb(zzfse zzfseVar) throws GeneralSecurityException {
        zzfse zzfseVar2 = zzfseVar;
        zzfsb zzfsbVarZzc = zzfseVar2.zzc().zzc();
        zzfsk zzfskVarZza = zzfsbVarZzc.zza();
        int iZzc = zzfoy.zzc(zzfskVarZza.zza());
        byte[] bArrZzz = zzfseVar2.zzd().zzz();
        return new zzfvh((ECPrivateKey) zzfvo.zzg.zza("EC").generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArrZzz), zzfvm.zzd(iZzc))), zzfskVarZza.zzd().zzz(), zzfoy.zzb(zzfskVarZza.zzc()), zzfoy.zzd(zzfsbVarZzc.zzd()), new zzfoz(zzfsbVarZzc.zzc().zza()));
    }
}
