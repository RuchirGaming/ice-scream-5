package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfpd extends zzfmf<zzfpo> {
    zzfpd() {
        super(zzfpo.class, new zzfpb(zzfmj.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzl(zzfpu zzfpuVar) throws GeneralSecurityException {
        if (zzfpuVar.zza() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (zzfpuVar.zza() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzm(int i) throws GeneralSecurityException {
        if (i != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfpo.zze(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfpo zzfpoVar = (zzfpo) zzfzuVar;
        zzfwh.zzb(zzfpoVar.zza(), 0);
        zzm(zzfpoVar.zzc().zzc());
        zzl(zzfpoVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfpr, zzfpo> zzi() {
        return new zzfpc(this, zzfpr.class);
    }
}
