package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfnn extends zzfmd<zzfqy, zzfqv> {
    final /* synthetic */ zzfno zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfnn(zzfno zzfnoVar, Class cls) {
        super(cls);
        this.zza = zzfnoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfwh.zza(((zzfqy) zzfzuVar).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfqy.zzc(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfqv zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqu zzfquVarZze = zzfqv.zze();
        zzfquVarZze.zzb(zzfxj.zzt(zzfwf.zza(((zzfqy) zzfzuVar).zza())));
        zzfquVarZze.zza(0);
        return zzfquVarZze.zzah();
    }
}
