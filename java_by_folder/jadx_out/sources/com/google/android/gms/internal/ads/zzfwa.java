package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfwa implements zzfpl {
    private final SecretKey zza;
    private final byte[] zzb;
    private final byte[] zzc;

    public zzfwa(byte[] bArr) throws GeneralSecurityException {
        zzfwh.zza(bArr.length);
        this.zza = new SecretKeySpec(bArr, "AES");
        Cipher cipherZzb = zzb();
        cipherZzb.init(1, this.zza);
        byte[] bArrZza = zzfva.zza(cipherZzb.doFinal(new byte[16]));
        this.zzb = bArrZza;
        this.zzc = zzfva.zza(bArrZza);
    }

    private static Cipher zzb() throws GeneralSecurityException {
        return zzfvo.zza.zza("AES/ECB/NoPadding");
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherZzb = zzb();
        cipherZzb.init(1, this.zza);
        int length = bArr.length;
        double d = length;
        Double.isNaN(d);
        int iMax = Math.max(1, (int) Math.ceil(d / 16.0d));
        byte[] bArrZzb = iMax * 16 == length ? zzfvb.zzb(bArr, (iMax - 1) * 16, this.zzb, 0, 16) : zzfvb.zzd(zzfva.zzb(Arrays.copyOfRange(bArr, (iMax - 1) * 16, length)), this.zzc);
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipherZzb.doFinal(zzfvb.zzb(bArrDoFinal, 0, bArr, i2 * 16, 16));
        }
        return Arrays.copyOf(cipherZzb.doFinal(zzfvb.zzd(bArrZzb, bArrDoFinal)), i);
    }
}
