package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfnr extends zzfmf<zzfrb> {
    zzfnr() {
        super(zzfrb.class, new zzfnp(zzflu.class));
    }

    public static void zzj(boolean z) throws GeneralSecurityException {
        if (zzk()) {
            zzfmx.zzc(new zzfnr(), true);
        }
    }

    private static boolean zzk() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfrb.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfrb zzfrbVar = (zzfrb) zzfzuVar;
        zzfwh.zzb(zzfrbVar.zza(), 0);
        zzfwh.zza(zzfrbVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfre, zzfrb> zzi() {
        return new zzfnq(this, zzfre.class);
    }
}
