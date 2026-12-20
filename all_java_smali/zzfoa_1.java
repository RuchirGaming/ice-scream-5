package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfoa extends zzfmd<zzfug, zzfud> {
    final /* synthetic */ zzfob zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfoa(zzfob zzfobVar, Class cls) {
        super(cls);
        this.zza = zzfobVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfug zzfugVar = (zzfug) zzfzuVar;
        if (zzfugVar.zza().isEmpty() || !zzfugVar.zzc()) {
            throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfug.zze(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfud zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfuc zzfucVarZze = zzfud.zze();
        zzfucVarZze.zzb((zzfug) zzfzuVar);
        zzfucVarZze.zza(0);
        return zzfucVarZze.zzah();
    }
}
