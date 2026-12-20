package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfno extends zzfmf<zzfqv> {
    zzfno() {
        super(zzfqv.class, new zzfnm(zzflu.class));
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfqv.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqv zzfqvVar = (zzfqv) zzfzuVar;
        zzfwh.zzb(zzfqvVar.zza(), 0);
        zzfwh.zza(zzfqvVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfqy, zzfqv> zzi() {
        return new zzfnn(this, zzfqy.class);
    }
}
