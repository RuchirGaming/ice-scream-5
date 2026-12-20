package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfnq extends zzfmd<zzfre, zzfrb> {
    final /* synthetic */ zzfnr zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfnq(zzfnr zzfnrVar, Class cls) {
        super(cls);
        this.zza = zzfnrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfwh.zza(((zzfre) zzfzuVar).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfre.zzc(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfrb zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfra zzfraVarZze = zzfrb.zze();
        zzfraVarZze.zzb(zzfxj.zzt(zzfwf.zza(((zzfre) zzfzuVar).zza())));
        zzfraVarZze.zza(0);
        return zzfraVarZze.zzah();
    }
}
