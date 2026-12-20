package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfnl extends zzfmf<zzfqm> {
    zzfnl() {
        super(zzfqm.class, new zzfnj(zzflu.class));
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final String zzb() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzftb zzc() {
        return zzftb.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ zzfzu zzd(zzfxj zzfxjVar) throws zzfyy {
        return zzfqm.zze(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final /* bridge */ /* synthetic */ void zze(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqm zzfqmVar = (zzfqm) zzfzuVar;
        zzfwh.zzb(zzfqmVar.zza(), 0);
        zzfwh.zza(zzfqmVar.zzd().zzc());
        if (zzfqmVar.zzc().zza() != 12 && zzfqmVar.zzc().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmf
    public final zzfmd<zzfqp, zzfqm> zzi() {
        return new zzfnk(this, zzfqp.class);
    }
}
