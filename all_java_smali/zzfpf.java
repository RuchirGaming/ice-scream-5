package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfpf extends zzfmd<zzfsu, zzfsr> {
    final /* synthetic */ zzfpg zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfpf(zzfpg zzfpgVar, Class cls) {
        super(cls);
        this.zza = zzfpgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfsu zzfsuVar = (zzfsu) zzfzuVar;
        if (zzfsuVar.zzc() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        zzfpg.zzl(zzfsuVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfsu.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfsr zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfsu zzfsuVar = (zzfsu) zzfzuVar;
        zzfsq zzfsqVarZzf = zzfsr.zzf();
        zzfsqVarZzf.zza(0);
        zzfsqVarZzf.zzb(zzfsuVar.zza());
        zzfsqVarZzf.zzc(zzfxj.zzt(zzfwf.zza(zzfsuVar.zzc())));
        return zzfsqVarZzf.zzah();
    }
}
