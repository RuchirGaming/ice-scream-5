package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfoi extends zzfmd<zzfrk, zzfrh> {
    final /* synthetic */ zzfoj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfoi(zzfoj zzfojVar, Class cls) {
        super(cls);
        this.zza = zzfojVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfrk zzfrkVar = (zzfrk) zzfzuVar;
        if (zzfrkVar.zza() == 64) {
            return;
        }
        int iZza = zzfrkVar.zza();
        StringBuilder sb = new StringBuilder(61);
        sb.append("invalid key size: ");
        sb.append(iZza);
        sb.append(". Valid keys must have 64 bytes.");
        throw new InvalidAlgorithmParameterException(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfrk.zzc(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfrh zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfrg zzfrgVarZze = zzfrh.zze();
        zzfrgVarZze.zzb(zzfxj.zzt(zzfwf.zza(((zzfrk) zzfzuVar).zza())));
        zzfrgVarZze.zza(0);
        return zzfrgVarZze.zzah();
    }
}
