package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfnf extends zzfmf<zzfpx> {
    zzfnf() {
        super(zzfpx.class, new zzfnd(zzflu.class));
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfpx.zze(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfpx zzfpxVar = (zzfpx) zzfzuVar;
        zzfwh.zzb(zzfpxVar.zza(), 0);
        new zzfni();
        zzfni.zzk(zzfpxVar.zzc());
        new zzfpg();
        zzfpg.zzk(zzfpxVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfqa, zzfpx> zzi() {
        return new zzfne(this, zzfqa.class);
    }
}
