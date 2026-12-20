package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfnx extends zzfmf<zzftx> {
    zzfnx() {
        super(zzftx.class, new zzfnv(zzflu.class));
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.REMOTE;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzftx.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfwh.zzb(((zzftx) zzfzuVar).zza(), 0);
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfua, zzftx> zzi() {
        return new zzfnw(this, zzfua.class);
    }
}
